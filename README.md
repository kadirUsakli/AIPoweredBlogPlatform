#  Yapay Zeka Destekli Blog Platformu

[![Java Spring Boot CI/CD Pipeline](https://github.com/HamitK58/Yapay_Zeka_Destekli_Blog_Platformu/actions/workflows/ci.yml/badge.svg)](https://github.com/HamitK58/Yapay_Zeka_Destekli_Blog_Platformu/actions/workflows/ci.yml)

Bu proje, popüler "Sözlük" formatını temel alan, kullanıcıların başlıklar (topic) açıp bu başlıklara metin tabanlı içerikler (entry) girebildiği, **Yapay Zeka (Gemini API)** destekli bir backend uygulamasıdır.

##  Projenin Amacı ve Öne Çıkan Özellikler

Klasik sözlük formatından farklı olarak bu platformda bir **AI Asistanı (Agent)** bulunmaktadır. Kullanıcılar entry girerken veya yeni bir başlık açarken Gemini AI entegrasyonu sayesinde sistemden fikir, özet veya içerik tavsiyesi alabilirler.

* **JWT Tabanlı Kimlik Doğrulama:** Güvenli kullanıcı kayıt ve giriş işlemleri.
* **Katmanlı Mimari (Layered Architecture):** Controller, Service, Repository ve Model katmanlarıyla sürdürülebilir kod yapısı.
* **Gemini AI Entegrasyonu:** Dış API iletişimi ile akıllı içerik desteği.
* **Global Hata Yönetimi:** Standart ve anlaşılır API hata yanıtları.
* **Agile Proje Yönetimi:** Geliştirme süreci Jira (Scrum) ve GitHub (Branchler) üzerinden profesyonelce yönetilmektedir.

## 🛠️ Kullanılan Teknolojiler

* **Backend:** Java, Spring Boot (Web, Data JPA, Security)
* **Veritabanı:**  MySQL 
* **Yapay Zeka:** Google Gemini API
* **Güvenlik:** JSON Web Token (JWT)
* **Proje ve Versiyon Yönetimi:** Maven, Git, GitHub, Jira

##  Proje Klasör Yapısı

Proje, kurumsal Spring Boot standartlarına uygun olarak inşa edilmiştir:
```text
src/main/java/com/proje/blog/
├── config/       # Security, CORS ve AI konfigürasyonları
├── controller/   # REST API uç noktaları
├── dto/          # İstemci ile iletişimde kullanılan veri transfer objeleri
├── exception/    # Global hata yönetimi sınıfları
├── model/        # Veritabanı varlıkları (User, Topic, Entry vb.)
├── repository/   # Veritabanı erişim katmanı
└── service/      # Ana iş mantığı (Business Logic) ve Gemini API servisleri

