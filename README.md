# 📚 Kütüphane Otomasyon Sistemi

Modern mikroservis mimarisi ile geliştirilmiş kapsamlı kütüphane yönetim sistemi.

## 🚀 Özellikler

- **Kullanıcı Yönetimi**: Kayıt, giriş, profil yönetimi
- **Kitap Yönetimi**: Kitap ekleme, düzenleme, silme, arama
- **Ödünç Verme Sistemi**: Kitap ödünç alma, iade etme, takip
- **Bildirim Sistemi**: E-posta bildirimleri ve sistem uyarıları
- **Admin Paneli**: Sistem yönetimi ve raporlama
- **Responsive Tasarım**: Mobil ve masaüstü uyumlu arayüz

## 🏗️ Mimari

Bu proje mikroservis mimarisi kullanılarak geliştirilmiştir:

```
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   Frontend      │    │   API Gateway   │    │   User Service  │
│   (Port: 3000)  │◄──►│   (Port: 8080)  │◄──►│   (Port: 8081)  │
└─────────────────┘    └─────────────────┘    └─────────────────┘
                                │
                                ├─────────────────┐
                                │                 │
                       ┌─────────────────┐    ┌─────────────────┐
                       │  Book Service   │    │  Loan Service   │
                       │  (Port: 8082)   │    │  (Port: 8083)   │
                       └─────────────────┘    └─────────────────┘
                                │
                                └─────────────────┐
                                                  │
                                         ┌─────────────────┐
                                         │Notification Svc │
                                         │  (Port: 8084)   │
                                         └─────────────────┘
```

## 🛠️ Teknolojiler

### Backend
- **Java 17** - Programlama dili
- **Spring Boot 3.2.3** - Framework
- **Spring Cloud 2023.0.0** - Mikroservis yönetimi
- **Spring Security** - Güvenlik
- **Spring Data JPA** - Veritabanı işlemleri
- **PostgreSQL** - Veritabanı
- **JWT** - Kimlik doğrulama
- **Maven** - Bağımlılık yönetimi

### Frontend
- **HTML5** - Markup
- **CSS3** - Styling
- **JavaScript** - İnteraktif özellikler

### DevOps
- **Docker** - Konteynerizasyon
- **Docker Compose** - Çoklu servis yönetimi

## 📋 Gereksinimler

- Docker Desktop
- Git
- En az 4GB RAM
- Port 3000, 8080-8084 arası portların boş olması

## 🚀 Kurulum ve Çalıştırma

### 1. Projeyi Klonlayın
```bash
git clone <repository-url>
cd kutuphane_otomasyon
```

### 2. Docker ile Çalıştırma
```bash
# Servisleri build edin
docker-compose build

# Servisleri başlatın
docker-compose up -d

# Logları takip edin
docker-compose logs -f
```

### 3. Erişim URL'leri

| Servis | URL | Açıklama |
|--------|-----|----------|
| Frontend | http://localhost:3000 | Ana uygulama arayüzü |
| API Gateway | http://localhost:8080 | Mikroservis erişim noktası |
| User Service | http://localhost:8081 | Kullanıcı yönetimi |
| Book Service | http://localhost:8082 | Kitap yönetimi |
| Loan Service | http://localhost:8083 | Ödünç verme sistemi |
| Notification Service | http://localhost:8084 | Bildirim sistemi |

### 4. Örnek API Endpoints

```bash
# Kullanıcı kaydı
POST http://localhost:8080/api/users/register

# Kitap listesi
GET http://localhost:8080/api/books

# Ödünç alma
POST http://localhost:8080/api/loans

# Bildirimler
GET http://localhost:8080/api/notifications/user/{userId}
```

## 📁 Proje Yapısı

```
kutuphane_otomasyon/
├── api-gateway/          # API Gateway servisi
├── book-service/         # Kitap yönetim servisi
├── frontend/             # Web arayüzü
├── loan-service/         # Ödünç verme servisi
├── notification-service/ # Bildirim servisi
├── user-service/         # Kullanıcı yönetim servisi
├── docker-compose.yml    # Docker konfigürasyonu
└── README.md            # Bu dosya
```

## 🔧 Geliştirme

### Yerel Geliştirme
```bash
# Her servisi ayrı ayrı çalıştırmak için
cd user-service
mvn spring-boot:run

cd ../book-service
mvn spring-boot:run
# ... diğer servisler için aynı işlem
```

### Veritabanı
PostgreSQL veritabanı Docker container'ında otomatik olarak oluşturulur. Gerekli tablolar uygulama başlatıldığında otomatik olarak oluşturulur.

## 🐛 Sorun Giderme

### Servisler Başlamıyor
```bash
# Container durumunu kontrol edin
docker-compose ps

# Logları inceleyin
docker-compose logs [service-name]
```

### Port Çakışması
Eğer portlar kullanımda ise, `docker-compose.yml` dosyasındaki port numaralarını değiştirin.

## 📝 Lisans

Bu proje eğitim amaçlı geliştirilmiştir.

## 👥 Katkıda Bulunma

1. Fork yapın
2. Feature branch oluşturun (`git checkout -b feature/amazing-feature`)
3. Commit yapın (`git commit -m 'Add some amazing feature'`)
4. Push yapın (`git push origin feature/amazing-feature`)
5. Pull Request oluşturun