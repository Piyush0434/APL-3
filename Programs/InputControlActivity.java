package com.androidlab;

import android.os.Bundle;
import android.view.View;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

public class InputControlActivity extends AppCompatActivity {

    EditText editText;
    CheckBox checkBox;
    RadioGroup radioGroup;
    Spinner spinner;
    RatingBar ratingBar;
    Button button;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_input_control);

        editText = findViewById(R.id.editText);
        checkBox = findViewById(R.id.checkBox);
        radioGroup = findViewById(R.id.radioGroup);
        spinner = findViewById(R.id.spinner);
        ratingBar = findViewById(R.id.ratingBar);
        button = findViewById(R.id.button);

        // Spinner Data
        String[] courses = {"JAVA", "PHP", "HTML"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                courses
        );

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String name = editText.getText().toString();
                boolean accepted = checkBox.isChecked();

                int selectedId = radioGroup.getCheckedRadioButtonId();
                RadioButton rb = findViewById(selectedId);
                String gender = (rb != null) ? rb.getText().toString() : "Not Selected";

                String course = spinner.getSelectedItem().toString();
                float rating = ratingBar.getRating();

                Toast.makeText(InputControlActivity.this,
                        "Name: " + name +
                                "\nAccepted: " + accepted +
                                "\nGender: " + gender +
                                "\nCourse: " + course +
                                "\nRating: " + rating,
                        Toast.LENGTH_LONG).show();
            }
        });
    }
}