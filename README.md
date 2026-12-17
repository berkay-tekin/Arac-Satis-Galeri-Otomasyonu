# Araç Satış Galeri Otomasyonu

Java (Swing) ve PostgreSQL ile geliştirilmiş, bir oto galerinin araç, müşteri ve satış işlemlerini yöneten masaüstü uygulaması.

## Özellikler

- **Personel girişi:** Kullanıcı adı ve şifreyle giriş; personelin yetkisi (Yönetici, Satış Temsilcisi) giriş sonrasında gösterilir.
- **Araç yönetimi:** Araç ekleme, güncelleme, silme ve listeleme. Yeni bir marka veya model girildiğinde ilgili tablolara otomatik eklenir.
- **Müşteri yönetimi:** Müşteri ekleme, güncelleme, silme ve listeleme.
- **Satış:** Satılık araç ve müşteri seçilerek satış kaydı oluşturulur. Satış kaydedildiğinde bir **trigger**, aracın durumunu otomatik olarak "Satıldı" yapar.
- **Ciro raporu:** Seçilen tarih aralığındaki toplam ciro, veritabanındaki **`ciro_hesapla` fonksiyonu** çağrılarak hesaplanır.

## Kullanılan teknolojiler

- Java 23, Swing
- PostgreSQL, JDBC (PreparedStatement, CallableStatement)
- PL/pgSQL (trigger ve fonksiyon)
- Maven

## Veritabanı yapısı

| Tablo | İçerik |
|---|---|
| `tbl_markalar` | Araç markaları |
| `tbl_modeller` | Markaya bağlı modeller |
| `tbl_araclar` | Araçlar (model, yıl, kilometre, fiyat, plaka, renk, durum) |
| `tbl_musteriler` | Müşteriler |
| `tbl_personel` | Personel ve yetkileri |
| `tbl_satislar` | Satış kayıtları (araç, müşteri, personel, tarih, fiyat) |

- **Trigger:** `trg_satis_sonrasi_stok`, `tbl_satislar` tablosuna kayıt eklendiğinde `arac_durumunu_guncelle()` fonksiyonunu çalıştırır.
- **Fonksiyon:** `ciro_hesapla(baslangic, bitis)`, iki tarih arasındaki satışların toplamını döndürür.

## Kurulum ve çalıştırma

1. PostgreSQL'de `AracSatisDb` adında bir veritabanı oluşturun.
2. Şemayı ve örnek verileri yükleyin:
   ```
   psql -U postgres -d AracSatisDb -f proje_veritabani.sql
   ```
3. Bağlantı bilgilerini ortam değişkenleriyle verin (tanımlanmazsa yerel varsayılanlar kullanılır):
   - `DB_URL` (varsayılan: `jdbc:postgresql://localhost:5432/AracSatisDb`)
   - `DB_USER` (varsayılan: `postgres`)
   - `DB_PASSWORD`
4. `db_project/AracSatisSistemi` klasörünü IntelliJ IDEA ile açın ve `org.example.Main` sınıfını çalıştırın.

Örnek veritabanındaki deneme hesapları: `admin` / `123` (Yönetici), `satis` / `123` (Satış Temsilcisi). Örnek verilerdeki tüm kişi bilgileri hayalidir.

## Bilinen eksikler ve geliştirme fikirleri

- Personel şifreleri veritabanında düz metin olarak tutuluyor; gerçek bir sistemde hash'lenerek (ör. bcrypt) saklanmalı.
- Satış ekranında satışı yapan personel sabit (`PersonelID = 1`); giriş yapan personelin kimliği kullanılmalı.
- Veritabanı işlemleri arayüz sınıflarının içinde; ayrı bir veri erişim katmanına (DAO) taşınabilir.
