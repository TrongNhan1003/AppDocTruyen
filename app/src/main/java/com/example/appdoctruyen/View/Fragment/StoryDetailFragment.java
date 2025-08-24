package com.example.appdoctruyen.View.Fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.appdoctruyen.Model.Story;
import com.example.appdoctruyen.R;
import com.example.appdoctruyen.View.ChapterImagesActivity;
import com.squareup.picasso.Picasso;
import java.util.ArrayList;
import java.util.List;

public class StoryDetailFragment extends Fragment {

    private TextView textViewName, textViewStatus, textViewCategory, textViewChaptersLatest;
    private ImageView imageView;
    private ListView listViewChapters;
    private ArrayAdapter<String> chapterAdapter;
    private List<String> chapterNames; // List to hold chapter names
    private Story story;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.fragment_story_detail, container, false);

        // Initialize views
        textViewName = rootView.findViewById(R.id.textViewName);
        textViewStatus = rootView.findViewById(R.id.textViewStatus);
        textViewCategory = rootView.findViewById(R.id.textViewCategory);
        textViewChaptersLatest = rootView.findViewById(R.id.textViewChaptersLatest);
        imageView = rootView.findViewById(R.id.imageView);
        listViewChapters = rootView.findViewById(R.id.listViewChapters);

        // Initialize chapter list and adapter
        chapterNames = new ArrayList<>();
        chapterNames.add("Chapter 1");
        chapterNames.add("Chapter 2");
        chapterNames.add("Chapter 3");
        chapterNames.add("Chapter 4");
        chapterNames.add("Chapter 5");
        chapterNames.add("Chapter 6");
        chapterNames.add("Chapter 7");
        chapterNames.add("Chapter 8");
        chapterNames.add("Chapter 9");
        chapterNames.add("Chapter 10");
        chapterNames.add("Chapter 11");
        chapterNames.add("Chapter 12");
        chapterNames.add("Chapter 13");
        chapterNames.add("Chapter 14");

        // Add more chapters as needed

        chapterAdapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_list_item_1, chapterNames);
        listViewChapters.setAdapter(chapterAdapter);

        // Set item click listener for chapters
        listViewChapters.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                // Launch activity to display chapter images
                launchChapterImagesActivity(position);
            }
        });

        // Retrieve data passed from arguments
        Bundle arguments = getArguments();
        if (arguments != null) {
            story = arguments.getParcelable("story");
            if (story != null) {
                displayStoryDetails();
            }
        }

        // Setup "Xem từ đầu" button click listener
        Button buttonStartFromBeginning = rootView.findViewById(R.id.buttonStartFromBeginning);
        buttonStartFromBeginning.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Handle "Xem từ đầu" button click
                startFromBeginning();
            }
        });

        // Setup "Xem mới nhất" button click listener
        Button buttonLatestChapter = rootView.findViewById(R.id.buttonLatestChapter);
        buttonLatestChapter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Handle "Xem mới nhất" button click
                viewLatestChapter();
            }
        });

        return rootView;
    }

    private void displayStoryDetails() {
        textViewName.setText(story.getName());
        textViewStatus.setText(story.getStatus());

        // Set categories
        if (story.getCategory() != null && !story.getCategory().isEmpty()) {
            StringBuilder categoryBuilder = new StringBuilder();
            for (Story.Category category : story.getCategory()) {
                categoryBuilder.append(category.getName()).append(", ");
            }
            String categories = categoryBuilder.toString();
            if (categories.endsWith(", ")) {
                categories = categories.substring(0, categories.length() - 2);
            }
            textViewCategory.setText(categories);
        } else {
            textViewCategory.setText("");
        }

        // Load cover image
        String fullImageUrl = "https://otruyenapi.com/uploads/comics/" + story.getThumbUrl();
        Picasso.get().load(fullImageUrl).into(imageView);
    }

    private void launchChapterImagesActivity(int position) {
        Intent intent = new Intent(getContext(), ChapterImagesActivity.class);
        intent.putExtra("chapter_index", position);
        startActivity(intent);
    }

    private void startFromBeginning() {
        // Implement logic for "Xem từ đầu"
        // Example: Navigate to the first chapter
        if (chapterNames.size() > 0) {
            launchChapterImagesActivity(0); // Launch the first chapter
        }
    }

    private void viewLatestChapter() {
        // Implement logic for "Xem mới nhất"
        // Example: Navigate to the latest chapter
        int latestChapterIndex = chapterNames.size() - 1;
        if (latestChapterIndex >= 0) {
            launchChapterImagesActivity(latestChapterIndex); // Launch the latest chapter
        }
    }
}
