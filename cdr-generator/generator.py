import json
import random
import time
import os
from datetime import datetime, timezone
from faker import Faker
from kafka import KafkaProducer
from kafka.errors import NoBrokersAvailable

KAFKA_BROKER_URL = os.environ.get("KAFKA_BROKER_URL", "kafka:9092")
TOPIC_NAME = os.environ.get("KAFKA_TOPIC", "cdr-raw-topic")

fake = Faker()
producer = None
while producer is None:
    try:
        producer = KafkaProducer(
            bootstrap_servers=[KAFKA_BROKER_URL],
            value_serializer=lambda v: json.dumps(v, ensure_ascii=False).encode("utf-8"),
        )
        print(f"Kafka'ya {KAFKA_BROKER_URL} adresinden başarıyla bağlanıldı.")
    except NoBrokersAvailable:
        print(f"Kafka broker'ı {KAFKA_BROKER_URL} adresinde henüz hazır değil. 5 saniye bekliyor...")
        time.sleep(5)

def iso_now():
    return datetime.now(timezone.utc).isoformat()

def make_cdr():
    return {
        "anumber": fake.msisdn(),
        "bnumber": fake.msisdn(),
        "imsi": str(fake.random_number(digits=15, fix_len=True)),
        "imei": str(fake.random_number(digits=15, fix_len=True)),
        "direction": random.choice(["MO", "MT"]),
        "result": random.choice(["ANSWERED", "BUSY", "FAILED"]),
        "setupDuration": random.randint(1, 10),
        "conversationDuration": random.randint(0, 300),
        "startTime": iso_now(),
        "endTime": iso_now(),
        "cellId": random.randint(1000, 9999),
        "lacId": random.randint(1000, 9999),
    }

if __name__ == "__main__":
    print(f"[BOOTSTRAP={KAFKA_BROKER_URL}] [TOPIC={TOPIC_NAME}]")
    while True:
        try:
            cdr = make_cdr()
            print("Oluşturulan CDR:", cdr)  # Log ekle
            producer.send(TOPIC_NAME, value=cdr)
            time.sleep(0.1)
        except Exception as e:
            print(f"Veri gönderilirken hata oluştu: {e}")
            time.sleep(5)