package com.example.appdoctruyen.Model;

import android.os.Parcel;
import android.os.Parcelable;

import java.util.List;

public class Story implements Parcelable {
    private String name;
    private String thumb_url;
    private String status;
    private String slug;
    private List<Category> category;
    private List<Chapter> chaptersLatest;

    public Story(String name, String thumb_url, String status, String slug, List<Category> category, List<Chapter> chaptersLatest) {
        this.name = name;
        this.thumb_url = thumb_url;
        this.status = status;
        this.slug = slug;
        this.category = category;
        this.chaptersLatest = chaptersLatest;
    }

    protected Story(Parcel in) {
        name = in.readString();
        thumb_url = in.readString();
        status = in.readString();
        slug = in.readString();
        category = in.createTypedArrayList(Category.CREATOR);
        chaptersLatest = in.createTypedArrayList(Chapter.CREATOR);
    }

    public static final Creator<Story> CREATOR = new Creator<Story>() {
        @Override
        public Story createFromParcel(Parcel in) {
            return new Story(in);
        }

        @Override
        public Story[] newArray(int size) {
            return new Story[size];
        }
    };

    public String getName() {
        return name;
    }

    public String getThumbUrl() {
        return thumb_url;
    }

    public String getStatus() {
        return status;
    }

    public String getSlug() {
        return slug;
    }

    public List<Category> getCategory() {
        return category;
    }

    public List<Chapter> getChaptersLatest() {
        return chaptersLatest;
    }

    public static class Category implements Parcelable {
        private String name;

        public Category(String name) {
            this.name = name;
        }

        protected Category(Parcel in) {
            name = in.readString();
        }

        public static final Creator<Category> CREATOR = new Creator<Category>() {
            @Override
            public Category createFromParcel(Parcel in) {
                return new Category(in);
            }

            @Override
            public Category[] newArray(int size) {
                return new Category[size];
            }
        };

        public String getName() {
            return name;
        }

        @Override
        public int describeContents() {
            return 0;
        }

        @Override
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(name);
        }
    }

    public static class Chapter implements Parcelable {
        private String chapter_name;

        public Chapter(String chapter_name) {
            this.chapter_name = chapter_name;
        }

        protected Chapter(Parcel in) {
            chapter_name = in.readString();
        }

        public static final Creator<Chapter> CREATOR = new Creator<Chapter>() {
            @Override
            public Chapter createFromParcel(Parcel in) {
                return new Chapter(in);
            }

            @Override
            public Chapter[] newArray(int size) {
                return new Chapter[size];
            }
        };

        public String getChapterName() {
            return chapter_name;
        }

        @Override
        public int describeContents() {
            return 0;
        }

        @Override
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(chapter_name);
        }
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(name);
        dest.writeString(thumb_url);
        dest.writeString(status);
        dest.writeString(slug);
        dest.writeTypedList(category);
        dest.writeTypedList(chaptersLatest);
    }
}
