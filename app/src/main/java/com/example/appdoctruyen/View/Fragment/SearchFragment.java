package com.example.appdoctruyen.View.Fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.appdoctruyen.ApiClient;
import com.example.appdoctruyen.ApiService;
import com.example.appdoctruyen.Controller.SearchResultsAdapter;
import com.example.appdoctruyen.Model.SearchApiResponse;
import com.example.appdoctruyen.Model.Story;
import com.example.appdoctruyen.R;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SearchFragment extends Fragment {

    private EditText editTextSearch;
    private Button buttonSearch;
    private ListView listViewSearchResults;
    private SearchResultsAdapter adapter;

    private ApiService apiService;

    public SearchFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_search, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        editTextSearch = view.findViewById(R.id.editTextSearch);
        buttonSearch = view.findViewById(R.id.buttonSearch);
        listViewSearchResults = view.findViewById(R.id.listViewSearchResults);

        apiService = ApiClient.getClient().create(ApiService.class);

        buttonSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String query = editTextSearch.getText().toString().trim();
                if (!query.isEmpty()) {
                    performSearch(query);
                }
            }
        });

        adapter = new SearchResultsAdapter(requireContext(), new ArrayList<>());
        listViewSearchResults.setAdapter(adapter);

        listViewSearchResults.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Story selectedStory = adapter.getItem(position);
                if (selectedStory != null) {
                    // Tạo instance của StoryDetailFragment
                    StoryDetailFragment detailFragment = new StoryDetailFragment();

                    // Truyền dữ liệu story đến StoryDetailFragment
                    Bundle bundle = new Bundle();
                    bundle.putParcelable("story", selectedStory);
                    detailFragment.setArguments(bundle);

                    // Thay thế fragment hiện tại bằng StoryDetailFragment
                    requireActivity().getSupportFragmentManager().beginTransaction()
                            .replace(R.id.fragmentContainer, detailFragment)
                            .addToBackStack(null) // Thêm vào back stack để có thể quay lại
                            .commit();
                }
            }
        });
    }

    private void performSearch(String query) {
        Call<SearchApiResponse> call = apiService.searchStories(query);
        call.enqueue(new Callback<SearchApiResponse>() {
            @Override
            public void onResponse(Call<SearchApiResponse> call, Response<SearchApiResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Story> searchResults = response.body().getData().getStories();
                    adapter.updateStories(searchResults);
                } else {
                    Toast.makeText(requireContext(), "Failed to get search results", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<SearchApiResponse> call, Throwable t) {
                Toast.makeText(requireContext(), "Network error! Please try again later.", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
