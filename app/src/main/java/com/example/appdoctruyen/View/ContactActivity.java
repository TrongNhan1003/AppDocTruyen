package com.example.appdoctruyen.View;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.appdoctruyen.R;

public class ContactActivity extends AppCompatActivity {
    EditText editTextMessage;
    Button buttonSend;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact);

        editTextMessage = findViewById(R.id.editTextMessage);
        buttonSend = findViewById(R.id.buttonSend);

        buttonSend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String message = editTextMessage.getText().toString().trim();
                if (!message.isEmpty()) {
                    sendMessageToSupport(message);
                } else {
                    Toast.makeText(ContactActivity.this, "Please enter a message", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
    private void sendMessageToSupport(String message) {
        Toast.makeText(this, "Message sent: " + message, Toast.LENGTH_LONG).show();
        finish();
    }
}