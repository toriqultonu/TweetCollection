package com.example.tweetcollection.api

import com.example.tweetcollection.models.TweetList
import com.example.tweetcollection.models.TweetListItem
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Headers

interface TweetsyAPI {

    @GET("v3/b/68d3c77dd0ea881f40890305?meta=false")
    suspend fun getTweets(@Header("X-JSON-Path") category: String): Response<List<TweetListItem>>

    @GET("v3/b/68d3c77dd0ea881f40890305?meta=false")
    @Headers("X-JSON-Path:tweets..category")
    suspend fun getCategories(): Response<List<String>>
}