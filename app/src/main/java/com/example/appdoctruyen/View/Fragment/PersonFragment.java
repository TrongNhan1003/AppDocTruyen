package com.example.appdoctruyen.View.Fragment;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.appdoctruyen.Controller.StoryAdapter;
import com.example.appdoctruyen.DataBaseHelper;
import com.example.appdoctruyen.Model.Story;
import com.example.appdoctruyen.R;
import com.example.appdoctruyen.View.ChangePasswordActivity;
import com.example.appdoctruyen.View.ContactActivity;
import com.example.appdoctruyen.View.EditProfileActivity;
import com.example.appdoctruyen.View.LoginActivity;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.util.ArrayList;
import java.util.List;

public class PersonFragment extends Fragment {

    private TextView profile_name, profile_username;
    private String displayedUsername; // Store displayed username
    private DataBaseHelper databaseHelper; // Declare database helper as a member variable
    private SharedPreferences sharedPreferences;
    private RecyclerView favoriteRecyclerView;
    private StoryAdapter favoriteAdapter;
    private List<Story> favoriteStories;
    public PersonFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_person, container, false);

        profile_name = view.findViewById(R.id.profile_name);
        profile_username = view.findViewById(R.id.profile_username);
        favoriteRecyclerView = view.findViewById(R.id.favorite_recycler_view);
        favoriteRecyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        sharedPreferences = getActivity().getSharedPreferences("UserProfile", Context.MODE_PRIVATE);

        favoriteStories = loadFavoriteStories();

        favoriteAdapter = new StoryAdapter(getActivity(), favoriteStories,
                story -> {
                    // Xử lý nhấp vào item
                },
                story -> {
                    // Xử lý nhấp dài vào item
                    showDeleteConfirmationDialog(story);
                }
        );

        favoriteRecyclerView.setAdapter(favoriteAdapter);


        // Get username from arguments
        String username = getArguments().getString("username");

        // Initialize databaseHelper
        databaseHelper = new DataBaseHelper(getActivity());

        // Get displayed username from arguments
        Bundle args = getArguments();
        if (args != null) {
            displayedUsername = args.getString("username");
            if (displayedUsername != null) {
                profile_name.setText(displayedUsername);
                profile_username.setText("#" + displayedUsername + "1234"); // Example: Add fixed digits
            }
        }

        LinearLayout Setting = view.findViewById(R.id.Setting);
        LinearLayout Contact = view.findViewById(R.id.Contact);
        LinearLayout Delete = view.findViewById(R.id.Delete);
        LinearLayout changePassword = view.findViewById(R.id.changePass);
        LinearLayout logOut = view.findViewById(R.id.logOut);

        // Setup click listeners for other actions
        Setting.setOnClickListener(view1 -> {
            Intent intent = new Intent(getActivity(), EditProfileActivity.class);
            startActivity(intent);
        });

        Contact.setOnClickListener(view12 -> {
            Intent intent = new Intent(getActivity(), ContactActivity.class);
            startActivity(intent);
        });

        Delete.setOnClickListener(view13 -> showDeleteAccountDialog());

        changePassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getActivity(), ChangePasswordActivity.class);
                intent.putExtra("username", username);
                startActivity(intent);
            }
        });

        logOut.setOnClickListener(view15 -> logout());

        return view;
    }


    private void showDeleteAccountDialog() {
        new AlertDialog.Builder(getActivity())
                .setTitle("Confirm Delete Account")
                .setMessage("Are you sure you want to delete your account?")
                .setPositiveButton("Yes", (dialog, which) -> deleteAccount())
                .setNegativeButton("No", null)
                .show();
    }

    private void deleteAccount() {
        new AlertDialog.Builder(getActivity())
                .setTitle("Delete Account")
                .setMessage("This action cannot be undone. Are you sure you want to delete your account?")
                .setPositiveButton("Delete", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        boolean deleted = databaseHelper.deleteUser(displayedUsername);
                        if (deleted) {
                            // Xóa thành công, hiển thị thông báo và chuyển về màn hình đăng nhập
                            Toast.makeText(getActivity(), "Account deleted successfully", Toast.LENGTH_SHORT).show();
                            Intent intent = new Intent(getActivity(), LoginActivity.class);
                            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                            startActivity(intent);
                            if (getActivity() != null) {
                                getActivity().finish(); // Đóng PersonFragment nếu có
                            }
                        } else {
                            // Xử lý khi không thể xóa tài khoản
                            Toast.makeText(getActivity(), "Failed to delete account", Toast.LENGTH_SHORT).show();
                        }
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
    private void showDeleteConfirmationDialog(final Story story) {
        new androidx.appcompat.app.AlertDialog.Builder(getActivity())
                .setTitle("Xác nhận xóa")
                .setMessage("Bạn có chắc chắn muốn xóa câu chuyện này khỏi danh sách yêu thích?")
                .setPositiveButton("Xóa", (dialog, which) -> {
                    favoriteStories.remove(story);
                    favoriteAdapter.notifyDataSetChanged();
                    saveFavoriteStories();
                    Toast.makeText(getActivity(), "Câu chuyện đã bị xóa.", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Hủy", (dialog, which) -> dialog.dismiss())
                .create()
                .show();
    }

    private List<Story> loadFavoriteStories() {
        String favoriteStoriesJson = sharedPreferences.getString("favorite_stories", "[]");
        return new Gson().fromJson(favoriteStoriesJson, new TypeToken<ArrayList<Story>>() {}.getType());
    }

    private void saveFavoriteStories() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        String favoriteStoriesJson = new Gson().toJson(favoriteStories);
        editor.putString("favorite_stories", favoriteStoriesJson);
        editor.apply();
    }
    private void logout() {
        Intent intent = new Intent(getActivity(), LoginActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        getActivity().finish();
    }

}
