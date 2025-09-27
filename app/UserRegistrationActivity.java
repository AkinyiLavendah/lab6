package com.example.myapp;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class UserRegistrationActivity extends AppCompatActivity {

    private EditText editTextName, editTextEmail;
    private Button buttonRegister, buttonView;
    private DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_registration);

        editTextName = findViewById(R.id.editTextName);
        editTextEmail = findViewById(R.id.editTextEmail);
        buttonRegister = findViewById(R.id.buttonRegister);
        buttonView = findViewById(R.id.buttonView);

        dbHelper = new DBHelper(this);

        buttonRegister.setOnClickListener(v -> registerUser());
        buttonView.setOnClickListener(v -> viewUsers());
    }

    private void registerUser() {
        String name = editTextName.getText().toString();
        String email = editTextEmail.getText().toString();

        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("email", email);

        long result = db.insert("users", null, values);
        db.close();

        if (result != -1) {
            Toast.makeText(this, "User registered!", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Error registering user.", Toast.LENGTH_SHORT).show();
        }
    }

    private void viewUsers() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query("users", null, null, null, null, null, null);

        while (cursor.moveToNext()) {
            String name = cursor.getString(cursor.getColumnIndexOrThrow("name"));
            String email = cursor.getString(cursor.getColumnIndexOrThrow("email"));

            Log.d("User Data", "Name: " + name + ", Email: " + email);
        }

        cursor.close();
        db.close();
    }
}
