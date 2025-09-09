# 📱 RetrofitDemo

A simple **Android app** built with **Kotlin + Jetpack Compose + Retrofit** to demonstrate how to call REST APIs in a clean and structured way.  
This demo implements a **Contacts app** with CRUD operations (Create, Read, Update, Delete).

---

## 🚀 What is Retrofit?

[Retrofit](https://square.github.io/retrofit/) is a **type-safe HTTP client** for Android and Java.  
It allows you to define your API as an **interface** (using annotations like `@GET`, `@POST`, `@PUT`, `@DELETE`) and then automatically generates the network code for you.

✨ Instead of writing boilerplate `HttpURLConnection` code, Retrofit + Gson will:
- Convert JSON responses into **Kotlin data classes**.
- Convert Kotlin objects into JSON when sending requests.
- Handle errors and network calls with Coroutines (suspend functions).

---

## 🌐 API Server

For this demo, I used [Beeceptor](https://beeceptor.com/) — a **free mock API service** where you can create your own endpoints.  
Example base URL used in this app:


You can change this in:  
MainActivity.kt
---

## 📬 Postman Collection

To test your API outside the app, you can use **Postman**.  
I created a collection with all endpoints (`GET /contacts`, `POST /contacts`, etc.).

👉 Import this file into Postman:  
[`contact_app_api.json`](./contact_app_api.json)

Or use my shared Postman link:  
[Open Postman Collection](https://web.postman.co/workspace/My-Workspace~86cd3951-7e82-4a64-8aa0-d9a19036a713/collection/32691556-41baf79d-d54a-4860-9e89-611a4b1e1b49?action=share&source=copy-link&creator=32691556)

---

## 📂 Project Structure

data/
└── remote/ # Retrofit & API models
├── api/ApiService.kt
├── model/
└── RetrofitProvider.kt

domain/
├── model/ # Contact domain model
├── mapper/ # Mapping from API -> Domain
└── impl/ContactRepositoryImpl.kt

ui/
└── main/ # MVI UI (ViewModel + Screen)


---

## 📜 API Service Example

[`ApiService.kt`](app/src/main/java/uz/m1nex/retrofitdemo/data/remote/api/ApiService.kt)

```kotlin
interface ApiService {
    @GET("api/contact/")
    suspend fun getContacts(): List<ContactResponse>

    @POST("api/contact/")
    suspend fun addContact(@Body request: ContactRequest): ContactResponse

    @PUT("api/contact/{id}")
    suspend fun updateContact(
        @Path("id") id: String,
        @Body request: ContactRequest
    ): ContactResponse

    @DELETE("api/contact/{id}")
    suspend fun deleteContact(
        @Path("id") id: String,
    ): SuccessResponse
}
```

Here, Retrofit takes care of:

Building the HTTP request (GET, POST, etc.)

Serializing ContactRequest → JSON

Deserializing JSON → ContactResponse

---

## 🎥 Demo Video

You can see the app in action in this short video:

<td>
    <img src="/video/demo.gif" width="256" alt="demo"/>
</td>
---

## ✅ Features

List all contacts

Add a new contact (with validation: name/surname must be 2–30 chars)

Edit an existing contact

Delete a contact (with confirmation)

Error handling with safeApiCall

---

🚦 Getting Started

Open in Android Studio.

Update MainActivity (if mine not works) with your own Beeceptor (or real) base URL if needed.

Run the app 🚀