package com.example.appdoctruyen.View;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.appdoctruyen.R;

public class EditProfileActivity extends AppCompatActivity {
    EditText edtTen, edtNguoiDung;
    Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_setting);

        edtTen = findViewById(R.id.edtTen);
        edtNguoiDung = findViewById(R.id.edtNguoiDung);
        btnSave = findViewById(R.id.btnSave);

        btnSave.setOnClickListener(v -> saveSettings());
    }

    private void saveSettings() {
        String ten = edtTen.getText().toString();
        String nguoidung = edtNguoiDung.getText().toString();

        SharedPreferences sharedPreferences = getSharedPreferences("UserProfile", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("name", ten);
        editor.putString("username", nguoidung);
        editor.apply();

        Toast.makeText(this, "Saved: \nTên: " + ten + "\nTên người dùng: " + nguoidung, Toast.LENGTH_LONG).show();

        finish();
    }
}
