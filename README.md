# Create Database and Table
	CREATE DATABASE IF NOT EXISTS db_teller;
	USE db_teller;
	
	CREATE TABLE teller_nasabah (
	    id CHAR(36) PRIMARY KEY,
	    no_nik VARCHAR(255) NOT NULL UNIQUE,
	    nama_nasabah VARCHAR(255) NOT NULL,
	    alamat_nasabah VARCHAR(255),
	    nik_upload_path VARCHAR(255)
	);
	
	CREATE TABLE teller_nasabah_audit (
	    id CHAR(36) PRIMARY KEY,
	    no_nik VARCHAR(255) NOT NULL,
	    action VARCHAR(255) NOT NULL,
	    old_data TEXT,
	    new_data TEXT,
	    performed_by VARCHAR(255) NOT NULL,
	    performed_at DATETIME NOT NULL
	);
    
# Nasabah API Documentation

Base URL:

```
http://localhost:8082
```

---

## 1️ Create Nasabah

**POST** `/api/teller/nasabah`  
Content-Type: `multipart/form-data`

##### Request

Form Data:

- **nasabah** (String, required)  
  JSON string berisi data nasabah.

- **file** (File, required)  
  File KTP yang akan diupload.

##### nasabah JSON Format

```json
{
  "namaNasabah": "Ridho",
  "noNik": "1234567890",
  "alamatNasabah": "Jakarta"
}
```

---

##### Success Response

```json
{
  "data": {
    "noNik": "1234567890",
    "namaNasabah": "Ridho",
    "alamatNasabah": "Jakarta",
    "nikUploadPath": "/uploads/ktp123.jpg"
  },
  "errors": null
}
```

---

##### Error Response (Duplicate NIK)

```json
{
  "data": null,
  "errors": [
    {
      "field": null,
      "message": "NIK has been registered",
      "errorCode": "400"
    }
  ]
}
```

---

##### Error Response (NIK is empty)

```json
{
  "data": null,
  "errors": [
    {
      "field": "noNik",
      "message": "NIK is required",
      "errorCode": "400"
    }
  ]
}
```

---


## 2️ Get Nasabah By NIK

**GET** `/api/teller/nasabah/{noNik}`

##### Example

```
GET /api/teller/nasabah/1234567890
```

##### Success Response

```json
{
  "data": {
    "noNik": "001",
    "namaNasabah": "Ridho 1",
    "alamatNasabah": "Jakarta 1",
    "nikUploadPath": "uploads/386cc070-aac5-4734-acf2-9b07d20645a8_photo_2.jpeg"
  },
  "errors": null
}
```

---
##### Error Response (NIK not found)

```json
{
  "data": null,
  "errors": [
    {
      "field": null,
      "message": "NIK not found",
      "errorCode": "400"
    }
  ]
}
```

---

## 3️ Get All Nasabah

**GET** `/api/teller/nasabah`

##### Success Response

```json
{
  "data": [
    {
      "noNik": "001",
      "namaNasabah": "Ridho 1",
      "alamatNasabah": "Jakarta 1",
      "nikUploadPath": "uploads/386cc070-aac5-4734-acf2-9b07d20645a8_photo_2.jpeg"
    }
  ],
  "errors": null
}
```

---


## 4️ Update Nasabah

**PUT** `/api/teller/nasabah/{noNik}`  
Content-Type: `multipart/form-data`

##### Request

Form Data:

- **nasabah** (String, required)  
  JSON string berisi data nasabah yang akan diupdate.

- **file** (File, optional)  
  File baru jika ingin mengganti KTP.

##### Example nasabah JSON

```json
{
  "namaNasabah": "Ridho Updated",
  "noNik": "1234567890",
  "alamatNasabah": "Bandung"
}
```

##### Success Response

```json
{
  "data": {
    "noNik": "1234567890",
    "namaNasabah": "Ridho Updated",
    "alamatNasabah": "Bandung",
    "nikUploadPath": "uploads/ktp123_new.jpg"
  },
  "errors": null
}
```

---

## 5️ Delete Nasabah

**DELETE** `/api/teller/nasabah/{noNik}`

##### Example

```
DELETE /api/teller/nasabah/1234567890
```

##### Success Response

HTTP Status: `200 OK`  
(No response body)

---

## Standard Response Format

Semua endpoint (kecuali DELETE) menggunakan format response berikut:

```json
{
  "data": {},
  "errors": []
}
```

Jika terjadi error:

```json
{
  "data": null,
  "errors": [
    {
      "field": "fieldName",
      "message": "error message",
      "errorCode": "HTTP_STATUS_CODE"
    }
  ]
}
```

## Another documentation compiled by Spring

http://localhost:8082/swagger-ui/index.html

---