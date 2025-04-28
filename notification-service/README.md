# Notification Service

Kütüphane otomasyon sistemi için bildirim servisi. Bu servis, kullanıcılara bildirimler göndermek ve bu bildirimleri yönetmek için kullanılır.

## Özellikler

- Kullanıcı bildirimleri oluşturma ve yönetme
- E-posta bildirimleri gönderme
- Okunmamış bildirimleri takip etme
- Bildirimleri okundu olarak işaretleme

## Teknolojiler

- Java 17
- Spring Boot 3.2.0
- Spring Data JPA
- PostgreSQL
- Spring Mail
- Lombok
- JUnit 5
- Mockito

## Başlangıç

### Gereksinimler

- Java 17
- Maven
- PostgreSQL
- Docker (opsiyonel)

### Yapılandırma

1. `application.properties` dosyasını düzenleyin:
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/library_db
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   
   spring.mail.host=your_smtp_host
   spring.mail.port=your_smtp_port
   spring.mail.username=your_email
   spring.mail.password=your_email_password
   ```

2. Veritabanını oluşturun:
   ```sql
   CREATE DATABASE library_db;
   ```

### Çalıştırma

#### Yerel Ortamda

```bash
mvn spring-boot:run
```

#### Docker ile

```bash
docker build -t notification-service .
docker run -p 8084:8084 notification-service
```

## API Endpoints

### Bildirim Oluşturma
```
POST /api/notifications
Parametreler:
- userId: Kullanıcı ID
- type: Bildirim türü
- message: Bildirim mesajı
- userEmail: Kullanıcı e-postası (opsiyonel)
```

### Kullanıcı Bildirimlerini Getirme
```
GET /api/notifications/user/{userId}
```

### Okunmamış Bildirimleri Getirme
```
GET /api/notifications/user/{userId}/unread
```

### Okunmamış Bildirim Sayısını Getirme
```
GET /api/notifications/user/{userId}/unread/count
```

### Bildirimi Okundu Olarak İşaretleme
```
PUT /api/notifications/{notificationId}/read
```

### Tüm Bildirimleri Okundu Olarak İşaretleme
```
PUT /api/notifications/user/{userId}/read-all
```

## Test

Testleri çalıştırmak için:

```bash
mvn test
```

## Lisans

Bu proje MIT lisansı altında lisanslanmıştır. 