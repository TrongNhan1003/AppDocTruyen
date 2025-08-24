package com.example.appdoctruyen.Controller;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.appdoctruyen.Model.Story;
import com.example.appdoctruyen.R;
import com.google.gson.Gson;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.List;

public class SearchResultsAdapter extends BaseAdapter {

    private Context context;
    private List<Story> stories;
    private List<Story> favoriteStories;

    public SearchResultsAdapter(Context context, List<Story> stories) {
        this.context = context;
        this.stories = stories;
        this.favoriteStories = new ArrayList<>();
    }

    public void updateStories(List<Story> stories) {
        this.stories = stories;
        notifyDataSetChanged();
    }

    @Override
    public int getCount() {
        return stories.size();
    }

    @Override
    public Story getItem(int position) {
        return stories.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_story, parent, false);
            holder = new ViewHolder();
            holder.textViewName = convertView.findViewById(R.id.textViewName);
            holder.textViewStatus = convertView.findViewById(R.id.textViewStatus);
            holder.imageView = convertView.findViewById(R.id.imageView);
            holder.heartIcon = convertView.findViewById(R.id.heartIcon);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        Story story = getItem(position);
        holder.textViewName.setText(story.getName());
        holder.textViewStatus.setText(story.getStatus());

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

        return convertView;
    }

    private void saveFavoriteStories() {

        SharedPreferences sharedPreferences = context.getSharedPreferences("UserProfile", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        String favoriteStoriesJson = new Gson().toJson(favoriteStories);
        editor.putString("favorite_stories", favoriteStoriesJson);
        editor.apply();

    }

    static class ViewHolder {
        TextView textViewName;
        TextView textViewStatus;
        ImageView imageView;
        ImageView heartIcon;
    }
}
