package com.androidlab;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.FirebaseApp;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class MainActivity extends AppCompatActivity {

    EditText editText;
    Button btnSave;
    DatabaseReference databaseReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // ✅ Initialize Firebase
        FirebaseApp.initializeApp(this);

        setContentView(R.layout.activity_main);

        editText = findViewById(R.id.editText);
        btnSave = findViewById(R.id.btnSave);

        // ✅ Database URL
        FirebaseDatabase database = FirebaseDatabase.getInstance(
                "https://android-lab-9c2fc-default-rtdb.asia-southeast1.firebasedatabase.app"
        );;

        databaseReference = database.getReference("Users");

        btnSave.setOnClickListener(v -> {

            Toast.makeText(this, "CLICKED", Toast.LENGTH_SHORT).show();

            String name = editText.getText().toString().trim();

            if (!name.isEmpty()) {

                String id = databaseReference.push().getKey();

                if (id == null) {
                    Toast.makeText(this, "Error generating ID", Toast.LENGTH_SHORT).show();
                    return;
                }

                databaseReference.child(id).setValue(name)
                        .addOnCompleteListener(task -> {
                            if (task.isSuccessful()) {
                                Toast.makeText(this, "Saved Successfully!", Toast.LENGTH_SHORT).show();
                            } else {
                                Toast.makeText(this,
                                        "Error: " + task.getException(),
                                        Toast.LENGTH_LONG).show();
                            }
                        });

            } else {
                Toast.makeText(this, "Enter name", Toast.LENGTH_SHORT).show();
            }
        });
    }
}