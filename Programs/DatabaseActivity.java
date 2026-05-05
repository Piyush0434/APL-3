package com.androidlab;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DatabaseActivity extends AppCompatActivity {

    EditText etName;
    Button btnSave, btnView;
    TextView tvResult;

    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_database);

        etName = findViewById(R.id.etName);
        btnSave = findViewById(R.id.btnSave);
        btnView = findViewById(R.id.btnView);
        tvResult = findViewById(R.id.tvResult);

        dbHelper = new DatabaseHelper(this);

        // INSERT DATA
        btnSave.setOnClickListener(v -> {
            SQLiteDatabase db = dbHelper.getWritableDatabase();

            ContentValues values = new ContentValues();
            values.put("name", etName.getText().toString());

            db.insert("users", null, values);
            tvResult.setText("Data Inserted");
        });

        // FETCH DATA
        btnView.setOnClickListener(v -> {
            SQLiteDatabase db = dbHelper.getReadableDatabase();

            Cursor cursor = db.rawQuery("SELECT * FROM users", null);

            StringBuilder data = new StringBuilder();

            while (cursor.moveToNext()) {
                int id = cursor.getInt(0);
                String name = cursor.getString(1);

                data.append("ID: ").append(id)
                        .append(" Name: ").append(name).append("\n");
            }

            tvResult.setText(data.toString());
        });
    }
}