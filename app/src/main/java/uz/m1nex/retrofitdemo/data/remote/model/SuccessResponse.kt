package uz.m1nex.retrofitdemo.data.remote.model

/**
 * Response returned by the server for operations that do not
 * return a resource, but only indicate success or failure.
 *
 * Commonly used in [ApiService.deleteContact].
 *
 * Example JSON:
 *  {
 *    "success": true
 *  }
 *
 * @property success Boolean flag that indicates whether the operation was successful.
 */
data class SuccessResponse(
    val success: Boolean
)
