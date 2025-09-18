package com.example.newsroom.model

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory



object RetrofitClient{
    private const val BASE_URL = "https://jsonplaceholder.typicode.com/" // change to your API

    private val retrofit: Retrofit by lazy {
         Retrofit
            .Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
    val postapiserviecs: PostApiServices by lazy {
        retrofit.create(PostApiServices::class.java)

    }
}


//object RetrofitClint{
//    private const val BASE_URL = "https://jsonplaceholder.typicode.com/"
//
//    private val retrofit : Retrofit by lazy {
//        Retrofit.Builder()
//            .baseUrl(BASE_URL)
//            .addConverterFactory(GsonConverterFactory.create())
//            .build()
//    }
//    val postapiservices : PostApiServiecs by lazy {
//        retrofit.create(PostApiServiecs::class.java)
//    }
//
//}