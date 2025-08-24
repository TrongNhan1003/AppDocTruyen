package com.example.appdoctruyen.View.Fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class NewComicFragment extends Fragment {
    private RecyclerView recyclerView;
    private StoryAdapter adapter;
    private List<Story> stories;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.fragment_new_comic, container, false);

        // Initialize RecyclerView
        recyclerView = rootView.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));

        // Set up Retrofit
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://otruyenapi.com")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiService apiService = retrofit.create(ApiService.class);

        // Call API to get stories
        apiService.getStories().enqueue(new Callback<ApiResponse>() {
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

        return rootView;
    }
}
