package com.example.appdoctruyen.View.Fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.appdoctruyen.ApiService;
import com.example.appdoctruyen.Controller.StoryAdapter;
import com.example.appdoctruyen.Model.ApiResponse;
import com.example.appdoctruyen.Model.Story;
import com.example.appdoctruyen.R;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class DiscoveryFragment extends Fragment {
    private Spinner spinnerType;
    private RecyclerView recyclerView;
    private StoryAdapter adapter;
    private List<Story> stories;

    // Map ánh xạ từ lựa chọn Spinner sang giá trị cần thiết cho API
    private Map<String, String> typeMap = new HashMap<>();

    private ApiService apiService;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.fragment_discovery, container, false);

        // Initialize views
        spinnerType = rootView.findViewById(R.id.spinnerType);
        recyclerView = rootView.findViewById(R.id.recyclerView);

        // Set up RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));

        // Set up Spinner options
        setupSpinner();

        // Set up Retrofit
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://otruyenapi.com/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        apiService = retrofit.create(ApiService.class);

        // Load initial data
        loadStoriesByType("truyen-moi"); // Load initial type, you can change this as needed

        return rootView;
    }

    private void setupSpinner() {
        // Chuẩn bị danh sách lựa chọn cho Spinner
        List<String> spinnerOptions = Arrays.asList("Truyện mới", "Sắp ra mắt", "Đang phát hành", "Hoàn thành");

        // Ánh xạ các lựa chọn từ Spinner sang giá trị cần thiết cho API
        typeMap.put("Truyện mới", "truyen-moi");
        typeMap.put("Sắp ra mắt", "sap-ra-mat");
        typeMap.put("Đang phát hành", "dang-phat-hanh");
        typeMap.put("Hoàn thành", "hoan-thanh");

        // Set up ArrayAdapter for Spinner
        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(requireContext(),
                android.R.layout.simple_spinner_item, spinnerOptions);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerType.setAdapter(spinnerAdapter);

        // Handle spinner item selection
        spinnerType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedType = (String) parent.getItemAtPosition(position);
                String apiType = typeMap.get(selectedType); // Lấy giá trị tương ứng trong Map

                // Call API to get stories by selected type
                loadStoriesByType(apiType);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Do nothing
            }
        });
    }

    private void loadStoriesByType(String type) {
        apiService.getStoriesByType(type).enqueue(new Callback<ApiResponse>() {
            @Override
            public void onResponse(Call<ApiResponse> call, Response<ApiResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    stories = response.body().getData().getItems();
                    adapter = new StoryAdapter(requireContext(), stories, story -> {
                        // Handle item click
                        StoryDetailFragment detailFragment = new StoryDetailFragment();
                        Bundle bundle = new Bundle();
                        bundle.putParcelable("story", story);
                        detailFragment.setArguments(bundle);

                        requireActivity().getSupportFragmentManager().beginTransaction()
                                .replace(R.id.fragmentContainer, detailFragment)
                                .addToBackStack(null)
                                .commit();
                    }, story -> {
                        // Handle item long click
                        // (implement if needed)
                    });

                    recyclerView.setAdapter(adapter);
                } else {
                    Toast.makeText(requireContext(), "Failed to retrieve data", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ApiResponse> call, Throwable t) {
                Toast.makeText(requireContext(), "An error occurred", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
