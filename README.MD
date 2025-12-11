Disini Ada 2 bagian:

1.  **`README.md`**: Untuk dokumentasi di GitHub/GitLab.
2.  **Postman Collection**: Panduan struktur dan JSON yang bisa kamu import langsung ke Postman.

-----

### 1\. File `README.md`

Simpan ini dengan nama file `README.md` di root folder project kamu.

````markdown
# 📚 Bookstore API (Spring Boot + JWT)

Backend REST API untuk aplikasi Toko Buku online. Dibangun menggunakan Spring Boot 3, Spring Security, dan PostgreSQL. Sistem ini menggunakan arsitektur **All-POST** (semua endpoint menggunakan method POST) untuk keamanan dan privasi data, serta menerapkan Role-Based Access Control (RBAC).

## 🚀 Tech Stack
* **Java**: 17 (LTS)
* **Framework**: Spring Boot 3.2.5
* **Database**: PostgreSQL
* **Security**: Spring Security + JWT (Stateless)
* **Documentation**: SpringDoc OpenAPI (Swagger UI)
* **Logging**: Custom JSON Logging format

## 🛠️ Installation & Setup

### 1. Prasyarat
* Java JDK 17+
* Maven
* PostgreSQL sudah terinstall dan berjalan.

### 2. Konfigurasi Database
Buat database kosong di PostgreSQL bernama `bookstore_db` (atau sesuaikan di `application.properties`).

### 3. Konfigurasi Environment
Edit file `src/main/resources/application.properties`:

```properties
# Database Configuration
spring.datasource.url=jdbc:postgresql://localhost:5432/bookstore_db -> sesuaikan dengan host postgre nantinya
spring.datasource.username=your_username
spring.datasource.password=your_password

# JPA / Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

# Security & JWT
# Sesuaikan dengan kebutuhan nantinya
application.security.jwt.secret-key=404E635266556A586E3272357538782F413F4428472B4B6250645367566B5970
application.security.jwt.expiration=86400000

# Logging
logging.level.org.springframework.security=DEBUG
````

### 4\. Menjalankan Aplikasi

```bash
mvn spring-boot:run
```

Aplikasi akan berjalan di `http://localhost:8080`.

-----

## 🔐 Hak Akses (Roles)

Terdapat 2 Role utama dalam sistem ini:

1.  **ADMIN**: Full akses (CRUD Buku, Kategori, Manage User).
2.  **USER**: Terbatas (Melihat buku, Belanja/Order, Cek profil sendiri).

> **Catatan:** Pastikan saat register atau insert manual di database, kolom role berisi `"ADMIN"` atau `"USER"` (bukan "ROLE\_ADMIN").

-----

## 📡 API Endpoints Documentation

Semua endpoint (kecuali Swagger) menggunakan method **POST**.
**Response Format Standard:**

```json
{
    "status": true,
    "statusCode": "200",
    "responseCode": "00", // 00 = Sukses, 99 = Gagal
    "responseMessage": "Success message",
    "result": { ...data... }
}
```

### 1️⃣ Authentication (Public)

| Endpoint | Description | Body Request |
| :--- | :--- | :--- |
| `/api/auth/register` | Mendaftar user baru | `{ "name": "...", "email": "...", "password": "...", "role": "USER" }` |
| `/api/auth/login` | Login & dapatkan Token | `{ "email": "...", "password": "..." }` |

### 2️⃣ Users

| Endpoint | Access | Description | Body Request |
| :--- | :--- | :--- | :--- |
| `/api/users/me` | **User/Admin** | Cek profil sendiri | `{}` (Empty) |
| `/api/users/list` | **Admin** | Lihat semua user | `{}` (Empty) |
| `/api/users/fetch` | **Admin** | Cari user by Email | `{ "email": "target@mail.com" }` |
| `/api/users/update/{id}` | **Admin** | Update data user | `{ "name": "...", "email": "...", "role": "..." }` |
| `/api/users/delete/{id}` | **Admin** | Hapus user | - |

### 3️⃣ Books

| Endpoint | Access | Description | Body Request |
| :--- | :--- | :--- | :--- |
| `/api/books/list` | **Public** | Lihat katalog buku | `{}` |
| `/api/books/fetch` | **Public** | Lihat detail buku | `{ "id": 1 }` |
| `/api/books/create` | **Admin** | Tambah buku baru | `{ "title": "...", "author": "...", "price": 10000, "stock": 10 }` |
| `/api/books/update/{id}` | **Admin** | Edit buku | (Sama seperti create) |
| `/api/books/delete/{id}` | **Admin** | Hapus buku | - |

### 4️⃣ Categories

| Endpoint | Access | Description | Body Request |
| :--- | :--- | :--- | :--- |
| `/api/categories/list` | **Public** | Lihat semua kategori | `{}` |
| `/api/categories/fetch` | **Public** | Detail kategori | `{ "id": 1 }` |
| `/api/categories/create` | **Admin** | Buat kategori | `{ "name": "...", "description": "..." }` |
| `/api/categories/update/{id}` | **Admin** | Edit kategori | `{ "name": "...", "description": "..." }` |
| `/api/categories/delete/{id}` | **Admin** | Hapus kategori | - |

### 5️⃣ Orders

| Endpoint | Access | Description | Body Request |
| :--- | :--- | :--- | :--- |
| `/api/orders/create` | **User** | Buat pesanan baru | `{ "items": [ { "bookId": 1, "quantity": 2 } ] }` |
| `/api/orders/list` | **User** | History belanja saya | `{}` |
| `/api/orders/fetch` | **User** | Detail pesanan | `{ "orderId": 5 }` |
| `/api/orders/pay/{id}` | **User** | Bayar pesanan | - |

-----

## 🧪 Testing

### Menggunakan Swagger UI

Akses: `http://localhost:8080/swagger-ui/index.html`
Klik tombol **Authorize** dan masukkan: `Bearer <token_jwt_kamu>`

### Menggunakan Postman

1.  Import Collection yang disediakan.
2.  Login endpoint `/auth/login`.
3.  Copy token dari response.
4.  Set token di Authorization tab (Type: Bearer Token).

<!-- end list -->

````

---

### 2. Postman Collection (JSON Import)

Ini adalah file JSON yang bisa kamu copy, simpan sebagai file `Bookstore_Collection.json`, lalu **Import** di Postman.

Fitur JSON ini:
1.  Sudah ada **Script Otomatis**: Setelah kamu hit Login, token otomatis tersimpan. Kamu tidak perlu copy-paste token manual!
2.  Struktur folder sudah rapi sesuai Controller.

**Copy text di bawah ini dan simpan sebagai json untuk collection postman:**

```json
{
	"info": {
		"_postman_id": "bookstore-api-interview",
		"name": "Bookstore API (Interview)",
		"description": "Collection for Bookstore API Interview Project.\nArchitecture: All-POST Method.",
		"schema": "https://schema.getpostman.com/json/collection/v2.1.0/collection.json"
	},
	"item": [
		{
			"name": "1. Auth (Public)",
			"item": [
				{
					"name": "Register",
					"request": {
						"method": "POST",
						"header": [],
						"body": {
							"mode": "raw",
							"raw": "{\n    \"name\": \"Naufal Admin\",\n    \"email\": \"admin@gmail.com\",\n    \"password\": \"password123\",\n    \"role\": \"ADMIN\"\n}",
							"options": {
								"raw": {
									"language": "json"
								}
							}
						},
						"url": {
							"raw": "{{base_url}}/auth/register",
							"host": [
								"{{base_url}}"
							],
							"path": [
								"auth",
								"register"
							]
						}
					}
				},
				{
					"name": "Login (Auto Token Save)",
					"event": [
						{
							"listen": "test",
							"script": {
								"exec": [
									"var jsonData = pm.response.json();",
									"if (jsonData.responseCode === \"00\") {",
									"    pm.collectionVariables.set(\"token\", jsonData.result.token);",
									"    console.log(\"Token updated successfully\");",
									"}"
								],
								"type": "text/javascript"
							}
						}
					],
					"request": {
						"method": "POST",
						"header": [],
						"body": {
							"mode": "raw",
							"raw": "{\n    \"email\": \"admin@gmail.com\",\n    \"password\": \"password123\"\n}",
							"options": {
								"raw": {
									"language": "json"
								}
							}
						},
						"url": {
							"raw": "{{base_url}}/auth/login",
							"host": [
								"{{base_url}}"
							],
							"path": [
								"auth",
								"login"
							]
						}
					}
				}
			]
		},
		{
			"name": "2. Users",
			"item": [
				{
					"name": "Get My Profile",
					"request": {
						"method": "POST",
						"header": [],
						"body": {
							"mode": "raw",
							"raw": "{}",
							"options": {
								"raw": {
									"language": "json"
								}
							}
						},
						"url": {
							"raw": "{{base_url}}/users/me",
							"host": [
								"{{base_url}}"
							],
							"path": [
								"users",
								"me"
							]
						}
					}
				},
				{
					"name": "List All Users (Admin)",
					"request": {
						"method": "POST",
						"header": [],
						"body": {
							"mode": "raw",
							"raw": "{}",
							"options": {
								"raw": {
									"language": "json"
								}
							}
						},
						"url": {
							"raw": "{{base_url}}/users/list",
							"host": [
								"{{base_url}}"
							],
							"path": [
								"users",
								"list"
							]
						}
					}
				},
				{
					"name": "Fetch User By Email (Admin)",
					"request": {
						"method": "POST",
						"header": [],
						"body": {
							"mode": "raw",
							"raw": "{\n    \"email\": \"target@gmail.com\"\n}",
							"options": {
								"raw": {
									"language": "json"
								}
							}
						},
						"url": {
							"raw": "{{base_url}}/users/fetch",
							"host": [
								"{{base_url}}"
							],
							"path": [
								"users",
								"fetch"
							]
						}
					}
				}
			]
		},
		{
			"name": "3. Books",
			"item": [
				{
					"name": "Create Book (Admin)",
					"request": {
						"method": "POST",
						"header": [],
						"body": {
							"mode": "raw",
							"raw": "{\n    \"title\": \"Spring Boot Mastery\",\n    \"author\": \"Naufal\",\n    \"price\": 150000,\n    \"stock\": 20\n}",
							"options": {
								"raw": {
									"language": "json"
								}
							}
						},
						"url": {
							"raw": "{{base_url}}/books/create",
							"host": [
								"{{base_url}}"
							],
							"path": [
								"books",
								"create"
							]
						}
					}
				},
				{
					"name": "List Books (Public)",
					"request": {
						"method": "POST",
						"header": [],
						"body": {
							"mode": "raw",
							"raw": "{}",
							"options": {
								"raw": {
									"language": "json"
								}
							}
						},
						"url": {
							"raw": "{{base_url}}/books/list",
							"host": [
								"{{base_url}}"
							],
							"path": [
								"books",
								"list"
							]
						}
					}
				},
				{
					"name": "Fetch Book Detail",
					"request": {
						"method": "POST",
						"header": [],
						"body": {
							"mode": "raw",
							"raw": "{\n    \"id\": 1\n}",
							"options": {
								"raw": {
									"language": "json"
								}
							}
						},
						"url": {
							"raw": "{{base_url}}/books/fetch",
							"host": [
								"{{base_url}}"
							],
							"path": [
								"books",
								"fetch"
							]
						}
					}
				}
			]
		},
		{
			"name": "4. Orders",
			"item": [
				{
					"name": "Create Order",
					"request": {
						"method": "POST",
						"header": [],
						"body": {
							"mode": "raw",
							"raw": "{\n    \"items\": [\n        {\n            \"bookId\": 1,\n            \"quantity\": 1\n        }\n    ]\n}",
							"options": {
								"raw": {
									"language": "json"
								}
							}
						},
						"url": {
							"raw": "{{base_url}}/orders/create",
							"host": [
								"{{base_url}}"
							],
							"path": [
								"orders",
								"create"
							]
						}
					}
				},
				{
					"name": "My Order History",
					"request": {
						"method": "POST",
						"header": [],
						"body": {
							"mode": "raw",
							"raw": "{}",
							"options": {
								"raw": {
									"language": "json"
								}
							}
						},
						"url": {
							"raw": "{{base_url}}/orders/list",
							"host": [
								"{{base_url}}"
							],
							"path": [
								"orders",
								"list"
							]
						}
					}
				},
				{
					"name": "Pay Order",
					"request": {
						"method": "POST",
						"header": [],
						"body": {
							"mode": "raw",
							"raw": "",
							"options": {
								"raw": {
									"language": "json"
								}
							}
						},
						"url": {
							"raw": "{{base_url}}/orders/pay/1",
							"host": [
								"{{base_url}}"
							],
							"path": [
								"orders",
								"pay",
								"1"
							]
						}
					}
				}
			]
		}
	],
	"auth": {
		"type": "bearer",
		"bearer": [
			{
				"key": "token",
				"value": "{{token}}",
				"type": "string"
			}
		]
	},
	"event": [
		{
			"listen": "prerequest",
			"script": {
				"type": "text/javascript",
				"exec": [
					""
				]
			}
		},
		{
			"listen": "test",
			"script": {
				"type": "text/javascript",
				"exec": [
					""
				]
			}
		}
	],
	"variable": [
		{
			"key": "base_url",
			"value": "http://localhost:8080/api",
			"type": "string"
		},
		{
			"key": "token",
			"value": "",
			"type": "string"
		}
	]
}
````

### Cara Pakai Script Otomatisnya:

1.  Import JSON di atas ke Postman.
2.  Buka folder **1. Auth (Public)** -\> Klik **Login**.
3.  Pastikan email/password di Body sesuai dengan data di databasemu.
4.  Klik **Send**.
5.  **Ajaib\!** Tokennya otomatis masuk ke variabel Postman.
6.  Kamu bisa langsung klik request lain (misal: "Create Book" atau "My Order History") dan tokennya sudah otomatis terpasang. Tidak perlu copy-paste lagi.