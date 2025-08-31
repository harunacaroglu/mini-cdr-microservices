FROM python:3.9-slim

# Çalışma dizinini ayarla
WORKDIR /app

# Gerekli Python kütüphanelerini yüklemek için requirements.txt dosyasını kopyala
COPY requirements.txt .

# requirements.txt'deki tüm kütüphaneleri kur
RUN pip install --no-cache-dir -r requirements.txt

# Uygulama dosyasını kopyala
COPY generator.py .

# Uygulamayı başlatma komutu
CMD ["python", "generator.py"]

