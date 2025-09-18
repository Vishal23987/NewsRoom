package com.example.newsroom.model

import retrofit2.http.GET
import retrofit2.http.Body
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface PostApiServices {

    @GET("posts")
    suspend fun getpost():List<Post>

    @POST("posts")
    suspend fun post(@Body post : Post): Post

    @PUT("posts/{userId}") // BASE Url + user id
    suspend fun put(@Body post: Post,
                    @Path("userId") userId:Int): Post

    @PATCH("posts/{userId}") // BASE Url + user id
    suspend fun patch(@Body post: Map<String,String>,
                      @Path("userId") userId:Int): Post

}

//interface PostApiServiecs{
//    @GET("posts")
//    suspend fun getpost():List<Post>
//
//}













