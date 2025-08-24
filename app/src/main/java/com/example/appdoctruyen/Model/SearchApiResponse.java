package com.example.appdoctruyen.Model;

import com.example.appdoctruyen.Model.Story;
import com.google.gson.annotations.SerializedName;
import java.util.List;

public class SearchApiResponse {

    @SerializedName("status")
    private String status;

    @SerializedName("message")
    private String message;

    @SerializedName("data")
    private Data data;

    public static class Data {
        @SerializedName("items")
        private List<Story> stories;

        public List<Story> getStories() {
            return stories;
        }
    }

    public Data getData() {
        return data;
    }
}
