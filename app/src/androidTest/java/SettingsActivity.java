package com.example.myapp;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class SettingsActivity extends AppCompatActivity {

    private EditText editTextUsername, editTextEmail;
    private Button buttonSave;
    private SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        editTextUsername = findViewById(R.id.editTextUsername);
        editTextEmail = findViewById(R.id.editTextEmail);
        buttonSave = findViewById(R.id.buttonSave);

        prefs = getSharedPreferences("MyPrefs", MODE_PRIVATE);

        // Load saved values
        editTextUsername.setText(prefs.getString("username_key", ""));
        editTextEmail.setText(prefs.getString("email_key", ""));

        buttonSave.setOnClickListener(v -> {
            SharedPreferences.Editor editor = prefs.edit();
            editor.putString("username_key", editTextUsername.getText().toString());
            editor.putString("email_key", editTextEmail.getText().toString());
            editor.apply();

            Toast.makeText(this, "Settings saved!", Toast.LENGTH_SHORT).show();
        });
    }
}
