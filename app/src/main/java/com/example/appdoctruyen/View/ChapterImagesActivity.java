// ChapterImagesActivity.java
package com.example.appdoctruyen.View;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.appdoctruyen.Controller.ChapterImageAdapter;
import com.example.appdoctruyen.R;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.util.List;

public class ChapterImagesActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ChapterImageAdapter adapter;
    private List<String> chapterImageUrls;
    private TextView textViewCurrentChapter;
    private ImageButton buttonPreviousChapter, buttonNextChapter;
    private int chapterIndex;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chapter_images);

        recyclerView = findViewById(R.id.recyclerViewChapterImages);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        textViewCurrentChapter = findViewById(R.id.textViewCurrentChapter);
        buttonPreviousChapter = findViewById(R.id.buttonPreviousChapter);
        buttonNextChapter = findViewById(R.id.buttonNextChapter);

        // Get chapter index from intent
        chapterIndex = getIntent().getIntExtra("chapter_index", -1);
        if (chapterIndex != -1) {
            // Load chapter images from JSON file corresponding to the chapter index
            loadChapterImages();
            updateUI();
        } else {
            Log.e("ChapterImagesActivity", "Invalid chapter index");
        }

        // Setup button click listeners
        buttonPreviousChapter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (chapterIndex > 0) {
                    chapterIndex--;
                    loadChapterImages();
                    updateUI();
                }
            }
        });

        buttonNextChapter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                chapterIndex++;
                loadChapterImages();
                updateUI();
            }
        });
    }

    private void loadChapterImages() {
        String jsonFileName = "chapter" + (chapterIndex + 1) + "_images.json";
        chapterImageUrls = loadChapterImagesFromJson(jsonFileName);
        adapter = new ChapterImageAdapter(chapterImageUrls);
        recyclerView.setAdapter(adapter);
    }

    private List<String> loadChapterImagesFromJson(String filename) {
        String jsonString = loadJSONFromAsset(filename);
        if (jsonString != null) {
            Gson gson = new Gson();
            Type listType = new TypeToken<List<String>>() {}.getType();
            return gson.fromJson(jsonString, listType);
        } else {
            Log.e("ChapterImagesActivity", "Error loading JSON file: " + filename);
            return null;
        }
    }

    private String loadJSONFromAsset(String filename) {
        String json = null;
        try {
            InputStream is = getAssets().open(filename);
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            json = new String(buffer, "UTF-8");
        } catch (IOException ex) {
            ex.printStackTrace();
            return null;
        }
        return json;
    }

    private void updateUI() {
        textViewCurrentChapter.setText("Chương " + (chapterIndex + 1));
        buttonPreviousChapter.setVisibility(chapterIndex > 0 ? View.VISIBLE : View.GONE);
    }
}
