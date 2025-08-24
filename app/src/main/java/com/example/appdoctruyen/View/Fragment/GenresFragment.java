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

public class GenresFragment extends Fragment {
    private Spinner spinnerGenres;
    private RecyclerView recyclerViewGenres;
    private StoryAdapter adapter;
    private List<Story> stories;

    private Retrofit retrofit;
    private ApiService apiService;

    // Map ánh xạ từ lựa chọn Spinner sang giá trị cần thiết cho API
    private Map<String, String> genreMap = new HashMap<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.fragment_genres, container, false);

        // Initialize views
        spinnerGenres = rootView.findViewById(R.id.spinnerGenres);
        recyclerViewGenres = rootView.findViewById(R.id.recyclerViewGenres);

        // Set up RecyclerView
        recyclerViewGenres.setLayoutManager(new LinearLayoutManager(requireContext()));

        // Set up Spinner options
        setupSpinner();

        // Set up Retrofit
        retrofit = new Retrofit.Builder()
                .baseUrl("https://otruyenapi.com/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        apiService = retrofit.create(ApiService.class);

        // Handle spinner item selection
        spinnerGenres.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedGenre = (String) parent.getItemAtPosition(position);
                String apiGenre = genreMap.get(selectedGenre); // Lấy giá trị tương ứng trong Map

                // Call API to get stories by selected genre
                apiService.getStoriesByGenre(apiGenre).enqueue(new Callback<ApiResponse>() {
                    @Override
                    public void onResponse(Call<ApiResponse> call, Response<ApiResponse> response) {
                        if (response.isSuccessful() && response.body() != null) {
                            stories = response.body().getData().getItems();
                            adapter = new StoryAdapter(requireContext(), stories, story -> {
                                // Handle item click
                                navigateToStoryDetail(story);
                            }, story -> {
                                // Handle item long click
                                // (implement if needed)
                            });

                            recyclerViewGenres.setAdapter(adapter);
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

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Do nothing
            }
        });

        return rootView;
    }

    private void setupSpinner() {
        // Chuẩn bị danh sách lựa chọn cho Spinner
        List<String> spinnerGenresOptions = Arrays.asList(
                "Action", "Adventure", "Anime", "Comedy", "Comic", "Drama", "Fantasy",
                "Horror", "Romance", "Sci-fi", "Supernatural", "Mystery", "School Life",
                "Tragedy", "Martial Arts", "Historical", "Gender Bender", "Slice of Life",
                "Adult", "Chuyển Sinh", "Cooking", "Cổ Đại", "Doujinshi", "Đam Mỹ", "Ecchi",
                "Harem", "Josei", "Live action", "Manga", "Manhua", "Manhwa", "Mature", "Mecha",
                "Ngôn Tình", "One shot", "Psychological", "Shoujo", "Shoujo Ai", "Shounen",
                "Shounen Ai", "Smut", "Soft Yaoi", "Soft Yuri", "Sports", "Tạp chí truyện tranh",
                "Thiếu Nhi", "Truyện scan", "Truyện Màu", "Việt Nam", "Webtoon", "Xuyên Không", "16+");

        // Ánh xạ các lựa chọn từ Spinner sang giá trị cần thiết cho API
        genreMap.put("Action", "action");
        genreMap.put("Adventure", "adventure");
        genreMap.put("Anime", "anime");
        genreMap.put("Comedy", "comedy");
        genreMap.put("Comic", "comic");
        genreMap.put("Drama", "drama");
        genreMap.put("Fantasy", "fantasy");
        genreMap.put("Horror", "horror");
        genreMap.put("Romance", "romance");
        genreMap.put("Sci-fi", "sci-fi");
        genreMap.put("Supernatural", "supernatural");
        genreMap.put("Mystery", "mystery");
        genreMap.put("School Life", "school-life");
        genreMap.put("Tragedy", "tragedy");
        genreMap.put("Martial Arts", "martial-arts");
        genreMap.put("Historical", "historical");
        genreMap.put("Gender Bender", "gender-bender");
        genreMap.put("Slice of Life", "slice-of-life");
        genreMap.put("Adult", "adult");
        genreMap.put("Chuyển Sinh", "chuyen-sinh");
        genreMap.put("Cooking", "cooking");
        genreMap.put("Cổ Đại", "co-dai");
        genreMap.put("Doujinshi", "doujinshi");
        genreMap.put("Đam Mỹ", "dam-my");
        genreMap.put("Ecchi", "ecchi");
        genreMap.put("Harem", "harem");
        genreMap.put("Josei", "josei");
        genreMap.put("Live action", "live-action");
        genreMap.put("Manga", "manga");
        genreMap.put("Manhua", "manhua");
        genreMap.put("Manhwa", "manhwa");
        genreMap.put("Mature", "mature");
        genreMap.put("Mecha", "mecha");
        genreMap.put("Ngôn Tình", "ngon-tinh");
        genreMap.put("One shot", "one-shot");
        genreMap.put("Psychological", "psychological");
        genreMap.put("Shoujo", "shoujo");
        genreMap.put("Shoujo Ai", "shoujo-ai");
        genreMap.put("Shounen", "shounen");
        genreMap.put("Shounen Ai", "shounen-ai");
        genreMap.put("Smut", "smut");
        genreMap.put("Soft Yaoi", "soft-yaoi");
        genreMap.put("Soft Yuri", "soft-yuri");
        genreMap.put("Sports", "sports");
        genreMap.put("Tạp chí truyện tranh", "tap-chi-truyen-tranh");
        genreMap.put("Thiếu Nhi", "thieu-nhi");
        genreMap.put("Truyện scan", "truyen-scan");
        genreMap.put("Truyện Màu", "truyen-mau");
        genreMap.put("Việt Nam", "viet-nam");
        genreMap.put("Webtoon", "webtoon");
        genreMap.put("Xuyên Không", "xuyen-khong");
        genreMap.put("16+", "16");

        // Set up ArrayAdapter for Spinner
        ArrayAdapter<String> spinnerGenresAdapter = new ArrayAdapter<>(requireContext(),
                android.R.layout.simple_spinner_item, spinnerGenresOptions);
        spinnerGenresAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerGenres.setAdapter(spinnerGenresAdapter);
    }

    private void navigateToStoryDetail(Story selectedStory) {
        // Create new Bundle to pass data to StoryDetailFragment
        Bundle bundle = new Bundle();
        bundle.putParcelable("story", selectedStory);

        // Create new instance of StoryDetailFragment
        StoryDetailFragment storyDetailFragment = new StoryDetailFragment();
        storyDetailFragment.setArguments(bundle);

        // Navigate to StoryDetailFragment
        requireActivity().getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainer, storyDetailFragment) // Replace with your container id
                .addToBackStack(null)
                .commit();
    }
}
