package com.example.appdoctruyen.Controller;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.appdoctruyen.Model.Story;
import com.example.appdoctruyen.R;
import com.google.gson.Gson;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.List;

public class StoryAdapter extends RecyclerView.Adapter<StoryAdapter.ViewHolder> {
    private Context context;
    private List<Story> stories;
    private List<Story> favoriteStories;
    private OnItemClickListener listener;
    private OnItemLongClickListener longClickListener;

    public interface OnItemClickListener {
        void onItemClick(Story story);
    }

    public interface OnItemLongClickListener {
        void onItemLongClick(Story story);
    }

    public StoryAdapter(Context context, List<Story> stories, OnItemClickListener listener, OnItemLongClickListener longClickListener) {
        this.context = context;
        this.stories = stories;
        this.listener = listener;
        this.longClickListener = longClickListener;
        this.favoriteStories = new ArrayList<>();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.list_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Story story = stories.get(position);
        holder.textViewName.setText(story.getName());
        holder.textViewStatus.setText(story.getStatus());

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
            holder.textViewCategory.setText(categories);
        } else {
            holder.textViewCategory.setText("");
        }

        // Set latest chapters
        if (story.getChaptersLatest() != null && !story.getChaptersLatest().isEmpty()) {
            StringBuilder chaptersBuilder = new StringBuilder();
            for (Story.Chapter chapter : story.getChaptersLatest()) {
                chaptersBuilder.append(chapter.getChapterName()).append(", ");
            }
            String chapters = chaptersBuilder.toString();
            if (chapters.endsWith(", ")) {
                chapters = chapters.substring(0, chapters.length() - 2);
            }
            holder.textViewChaptersLatest.setText(chapters);
        } else {
            holder.textViewChaptersLatest.setText("");
        }

        String fullImageUrl = "https://otruyenapi.com/uploads/comics/" + story.getThumbUrl();
        Picasso.get().load(fullImageUrl).into(holder.imageView);

        // Set heart icon based on favorite status
        if (favoriteStories.contains(story)) {
            holder.heartIcon.setImageResource(R.drawable.heart_fill);
        } else {
            holder.heartIcon.setImageResource(R.drawable.baseline_heart_icon);
        }

        // Handle heart icon click
        holder.heartIcon.setOnClickListener(v -> {
            if (!favoriteStories.contains(story)) {
                favoriteStories.add(story);
                holder.heartIcon.setImageResource(R.drawable.heart_fill);
                saveFavoriteStories();
                Toast.makeText(context, "Added to favorites", Toast.LENGTH_SHORT).show();
            } else {
                favoriteStories.remove(story);
                holder.heartIcon.setImageResource(R.drawable.baseline_heart_icon);
                saveFavoriteStories();
                Toast.makeText(context, "Removed from favorites", Toast.LENGTH_SHORT).show();
            }
        });


    }

    @Override
    public int getItemCount() {
        return stories.size();
    }

    private void saveFavoriteStories() {
        SharedPreferences sharedPreferences = context.getSharedPreferences("UserProfile", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        String favoriteStoriesJson = new Gson().toJson(favoriteStories);
        editor.putString("favorite_stories", favoriteStoriesJson);
        editor.apply();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        TextView textViewName;
        TextView textViewStatus;
        TextView textViewCategory;
        TextView textViewChaptersLatest;
        ImageView heartIcon;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.imageView);
            textViewName = itemView.findViewById(R.id.textViewName);
            textViewStatus = itemView.findViewById(R.id.textViewStatus);
            textViewCategory = itemView.findViewById(R.id.textViewCategory);
            textViewChaptersLatest = itemView.findViewById(R.id.textViewChaptersLatest);
            heartIcon = itemView.findViewById(R.id.heartIcon);
        }
    }
}
