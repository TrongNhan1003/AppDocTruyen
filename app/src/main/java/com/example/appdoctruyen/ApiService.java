package com.example.appdoctruyen;

import com.example.appdoctruyen.Model.ApiResponse;
import com.example.appdoctruyen.Model.SearchApiResponse;
import com.example.appdoctruyen.Model.StoryDetailApiResponse;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface ApiService {
    @GET("/v1/api/home")
    Call<ApiResponse> getStories();

    @GET("v1/api/danh-sach/{type}")
    Call<ApiResponse> getStoriesByType(@Path("type") String type);

    @GET("v1/api/the-loai/{slug}")
    Call<ApiResponse> getStoriesByGenre(@Path("slug") String slug);

    @GET("/v1/api/truyen-tranh/{slug}")
    Call<StoryDetailApiResponse> getStoryDetail(@Path("slug") String slug);

    @GET("tim-kiem")
    Call<SearchApiResponse> searchStories(@Query("keyword") String keyword);
}
