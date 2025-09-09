package uz.m1nex.retrofitdemo.data.remote.api

import retrofit2.http.*
import uz.m1nex.retrofitdemo.data.remote.model.ContactRequest
import uz.m1nex.retrofitdemo.data.remote.model.ContactResponse
import uz.m1nex.retrofitdemo.data.remote.model.SuccessResponse

/**
 * ApiService defines all the endpoints (HTTP requests) for the Contacts API.
 * Retrofit will generate the implementation of this interface at runtime.
 *
 * Each function here represents one HTTP request.
 * The annotations (@GET, @POST, etc.) tell Retrofit which type of request to make
 * and how to construct the URL.
 */
interface ApiService {
    /**
     * GET request → Fetch all contacts.
     *
     * Retrieves a list of all contacts stored on the server.
     *
     * @return A list of [ContactResponse] objects.
     *
     * Example request:
     *  GET https://baseurl/api/contact/
     *
     * Example response:
     *  [
     *    { "id": "1", "name": "Muhammad", "surname": "Ali" },
     *    { "id": "2", "name": "James", "surname": "Smith" }
     *  ]
     */
    @GET("api/contact/")
    suspend fun getContacts(): List<ContactResponse>

    /**
     * POST request -> Add a new contact.
     *
     * Sends a JSON object in the request body to create a new contact.
     *
     * @param request [ContactRequest] object that will be serialized into JSON.
     * Example: { "name": "Muhammad", "surname": "Ali" }
     *
     * @return [ContactResponse] The newly created contact returned by the server.
     *
     * Example request:
     *  POST https://baseurl/api/contact/
     *
     * Example response:
     *  {
     *    "id": "123",
     *    "name": "Muhammad",
     *    "surname": "Ali"
     *  }
     */
    @POST("api/contact/")
    suspend fun addContact(@Body request: ContactRequest): ContactResponse

    /**
     * PUT request → Update an existing contact.
     *
     * Updates the details of a specific contact by its ID.
     *
     * @param id The unique identifier of the contact to update.
     * @param request [ContactRequest] object containing new contact details.
     * Example: { "name": "James", "surname": "Smith" }
     *
     * @return [ContactResponse] The updated contact returned by the server.
     *
     * Example request:
     *  PUT https://baseurl/api/contact/123
     *
     * Example response:
     *  { "id": "123", "name": "James", "surname": "Smith" }
     */
    @PUT("api/contact/{id}")
    suspend fun updateContact(
        @Path("id") id: String,
        @Body request: ContactRequest
    ): ContactResponse

    /**
     * DELETE request → Remove a contact.
     *
     * Deletes a specific contact from the server by its ID.
     *
     * @param id The unique identifier of the contact to delete.
     *
     * @return [SuccessResponse] indicating whether the operation was successful.
     *
     * Example request:
     *  DELETE https://baseurl/api/contact/123
     *
     * Example response:
     *  { "success": true }
     */
    @DELETE("api/contact/{id}")
    suspend fun deleteContact(
        @Path("id") id: String,
    ): SuccessResponse
}
