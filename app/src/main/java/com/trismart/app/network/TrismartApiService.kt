package com.trismart.app.network

import com.trismart.app.data.models.*
import retrofit2.Response
import retrofit2.http.*

interface TrismartApiService {

    // Auth
    @POST("auth/send-otp")
    suspend fun sendOtp(@Body request: SendOtpRequest): Response<BaseResponse>

    @POST("auth/verify-otp")
    suspend fun verifyOtp(@Body request: VerifyOtpRequest): Response<AuthResponse>

    @POST("auth/refresh-token")
    suspend fun refreshToken(@Body request: RefreshTokenRequest): Response<AuthResponse>

    // Users
    @GET("users/{userId}")
    suspend fun getUser(@Path("userId") userId: String): Response<User>

    @PUT("users/{userId}")
    suspend fun updateUser(@Path("userId") userId: String, @Body user: User): Response<User>

    @GET("users/search")
    suspend fun searchUsers(@Query("q") query: String): Response<List<User>>

    // Messages
    @GET("chats")
    suspend fun getChats(): Response<List<Chat>>

    @GET("chats/{chatId}/messages")
    suspend fun getMessages(
        @Path("chatId") chatId: String,
        @Query("page") page: Int = 0,
        @Query("size") size: Int = 30
    ): Response<List<Message>>

    @POST("messages")
    suspend fun sendMessage(@Body message: Message): Response<Message>

    // Friends
    @GET("friends")
    suspend fun getFriends(): Response<List<User>>

    @POST("friends/request")
    suspend fun sendFriendRequest(@Body request: FriendRequestDto): Response<FriendRequest>

    @PUT("friends/request/{requestId}")
    suspend fun respondToFriendRequest(
        @Path("requestId") requestId: String,
        @Body response: FriendRequestResponseDto
    ): Response<FriendRequest>

    // Community
    @GET("community/posts")
    suspend fun getCommunityPosts(
        @Query("barangay") barangay: String? = null,
        @Query("page") page: Int = 0
    ): Response<List<CommunityPost>>

    @POST("community/posts")
    suspend fun createPost(@Body post: CommunityPost): Response<CommunityPost>

    @POST("community/posts/{postId}/like")
    suspend fun likePost(@Path("postId") postId: String): Response<BaseResponse>
}

// DTOs
data class SendOtpRequest(val phoneNumber: String)
data class VerifyOtpRequest(val phoneNumber: String, val otp: String)
data class RefreshTokenRequest(val refreshToken: String)
data class AuthResponse(val accessToken: String, val refreshToken: String, val userId: String)
data class BaseResponse(val success: Boolean, val message: String)
data class FriendRequestDto(val toUserId: String)
data class FriendRequestResponseDto(val accept: Boolean)
