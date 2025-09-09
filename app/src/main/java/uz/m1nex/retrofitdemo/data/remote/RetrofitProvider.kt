package uz.m1nex.retrofitdemo.data.remote

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import uz.m1nex.retrofitdemo.data.remote.api.ApiService

/**
 * A helper class responsible for creating and configuring a Retrofit instance.
 *
 * Retrofit works **on top of OkHttp**:
 * - **OkHttpClient**: The low-level HTTP client that handles connections,
 *   retries, caching, and interceptors.
 * - **Retrofit**: A wrapper around OkHttp that converts REST APIs into Kotlin
 *   interfaces using annotations (@GET, @POST, etc.).
 *
 * Why we use both:
 * - OkHttpClient gives you control over the network layer (timeouts, headers, logging).
 * - Retrofit makes calling APIs much simpler by generating the implementation
 *   for your [ApiService].
 *
 * Logging:
 * - [HttpLoggingInterceptor] is attached to OkHttp.
 * - It logs requests and responses (method, URL, headers, body).
 * - This is extremely useful during development and debugging.
 *
 * Example log output:
 * ```
 * --> POST https://example.com/api/contact/
 * Content-Type: application/json
 * Body: {"name":"Muhammad","surname":"Ali"}
 *
 * <-- 200 OK https://example.com/api/contact/ (300ms)
 * Response: {"id":"1","name":"Muhammad","surname":"Ali"}
 * ```
 *
 * @property baseUrl The root URL of your API, e.g. "https://example.com/"
 */
class RetrofitProvider(
    private val baseUrl: String
) {
    /**
     * Creates an implementation of the [ApiService] interface using Retrofit.
     *
     * The setup includes:
     * - [OkHttpClient] with logging enabled
     * - [GsonConverterFactory] for JSON <-> Kotlin object conversion
     * - Base URL for all API calls
     *
     * Example usage:
     * ```
     * val api = RetrofitProvider("https://example.com/").createApiService()
     * val newContact = api.addContact(ContactRequest("Muhammad", "Ali"))
     * ```
     */
    fun createApiService(): ApiService {
        // Logging interceptor (set to BODY for full request/response logs)
        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

        // OkHttpClient manages the actual network requests
        val client = OkHttpClient.Builder()
            .addInterceptor(logging) // Attach logging
            .build()

        // Retrofit builds on top of OkHttp to generate API implementations
        val retrofit = Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(client) // Attach custom OkHttpClient
            .addConverterFactory(GsonConverterFactory.create()) // JSON → Kotlin objects
            .build()

        // Retrofit generates the actual implementation of ApiService here
        return retrofit.create(ApiService::class.java)
    }
}
