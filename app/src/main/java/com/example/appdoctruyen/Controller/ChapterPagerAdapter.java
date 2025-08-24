package com.example.appdoctruyen.Controller;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;

import com.example.appdoctruyen.R;

import java.util.List;

public class ChapterPagerAdapter extends PagerAdapter {

    private List<Integer> chapterImages; // List to hold resource IDs of chapter images

    public ChapterPagerAdapter(List<Integer> chapterImages) {
        this.chapterImages = chapterImages;
    }

    @Override
    public int getCount() {
        return chapterImages.size();
    }

    @Override
    public boolean isViewFromObject(@NonNull View view, @NonNull Object object) {
        return view == object;
    }

    @NonNull
    @Override
    public Object instantiateItem(@NonNull ViewGroup container, int position) {
        // Inflate layout for each image
        View itemView = LayoutInflater.from(container.getContext()).inflate(R.layout.item_chapter_image, container, false);

        // Get ImageView from layout
        ImageView imageView = itemView.findViewById(R.id.imageViewChapterImage);

        // Set image resource based on position
        imageView.setImageResource(chapterImages.get(position));

        // Add itemView to ViewPager
        container.addView(itemView);

        return itemView;
    }

    @Override
    public void destroyItem(@NonNull ViewGroup container, int position, @NonNull Object object) {
        container.removeView((View) object);
    }
}
