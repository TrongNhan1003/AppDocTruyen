package com.example.appdoctruyen.Controller;


import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.appdoctruyen.R;
import com.squareup.picasso.Picasso;
import java.util.List;

public class ChapterImageAdapter extends RecyclerView.Adapter<ChapterImageAdapter.ChapterImageViewHolder> {

    private List<String> chapterImageUrls;

    public ChapterImageAdapter(List<String> chapterImageUrls) {
        this.chapterImageUrls = chapterImageUrls;
    }

    @NonNull
    @Override
    public ChapterImageViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_chapter_image, parent, false);
        return new ChapterImageViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ChapterImageViewHolder holder, int position) {
        String imageUrl = chapterImageUrls.get(position);
        Picasso.get().load(imageUrl).into(holder.imageView);
    }

    @Override
    public int getItemCount() {
        return chapterImageUrls.size();
    }

    static class ChapterImageViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;

        public ChapterImageViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.imageViewChapterImage);
        }
    }
}
