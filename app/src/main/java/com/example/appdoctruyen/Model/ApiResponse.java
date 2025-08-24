package com.example.appdoctruyen.Model;

import com.example.appdoctruyen.Model.Story;

import java.util.List;

public class ApiResponse {
    private String status;
    private String message;
    private Data data;

    public String getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public Data getData() {
        return data;
    }

    public static class Data {
        private List<Story> items;

        public List<Story> getItems() {
            return items;
        }
    }
}
