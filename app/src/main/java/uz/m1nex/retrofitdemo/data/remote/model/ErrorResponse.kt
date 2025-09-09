package uz.m1nex.retrofitdemo.data.remote.model

/**
 * General error response returned by the server when a request fails.
 *
 * Example JSON:
 *  {
 *    "error": {
 *      "code": "not_found",
 *      "message": "Requested resource with identifier '123' is not found."
 *    }
 *  }
 *
 * @property error Detailed error object with code and message.
 */
data class ErrorResponse(
    val error: Error
)

/**
 * Represents details of an error returned from the API.
 *
 * @property code Machine-readable error code (e.g., "not_found", "bad_request").
 * @property message Human-readable description of the error.
 */
data class Error(
    val code: String,
    val message: String
)
