package com.androidlab;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import java.io.OutputStream;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class FileControlActivity extends AppCompatActivity {

    private TextView tvSelectedFile;
    private EditText etFileName;
    private EditText etFileContent;

    private Uri savedUri;

    // Pick existing file
    private final ActivityResultLauncher<String[]> pickFileLauncher =
            registerForActivityResult(new ActivityResultContracts.OpenDocument(), uri -> {

                if (uri != null) {

                    getContentResolver().takePersistableUriPermission(
                            uri,
                            Intent.FLAG_GRANT_READ_URI_PERMISSION
                    );

                    tvSelectedFile.setText("Selected: " + uri.getLastPathSegment());

                    Toast.makeText(this,"File picked successfully",Toast.LENGTH_SHORT).show();

                } else {
                    Toast.makeText(this,"No file selected",Toast.LENGTH_SHORT).show();
                }

            });


    // Create new file
    private final ActivityResultLauncher<String> saveFileLauncher =
            registerForActivityResult(new ActivityResultContracts.CreateDocument("text/plain"), uri -> {

                if (uri != null) {

                    savedUri = uri;

                    try {

                        String content = etFileContent.getText().toString();

                        OutputStream outputStream =
                                getContentResolver().openOutputStream(uri);

                        outputStream.write(content.getBytes());
                        outputStream.close();

                        tvSelectedFile.setText("Saved: " + uri.getLastPathSegment());

                        Toast.makeText(this,"File saved successfully",Toast.LENGTH_SHORT).show();

                    } catch (Exception e) {
                        e.printStackTrace();
                        Toast.makeText(this,"Error saving file",Toast.LENGTH_SHORT).show();
                    }

                } else {

                    Toast.makeText(this,"Save cancelled",Toast.LENGTH_SHORT).show();

                }

            });


    // Open directory
    private final ActivityResultLauncher<Uri> openFileManagerLauncher =
            registerForActivityResult(new ActivityResultContracts.OpenDocumentTree(), uri -> {

                if (uri != null) {

                    getContentResolver().takePersistableUriPermission(
                            uri,
                            Intent.FLAG_GRANT_READ_URI_PERMISSION |
                                    Intent.FLAG_GRANT_WRITE_URI_PERMISSION
                    );

                    tvSelectedFile.setText("Directory: " + uri.getLastPathSegment());

                    Toast.makeText(this,"Directory opened successfully",Toast.LENGTH_SHORT).show();

                }

            });


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_file_control);

        tvSelectedFile = findViewById(R.id.tvSelectedFile);
        etFileName = findViewById(R.id.etFileName);
        etFileContent = findViewById(R.id.etFileContent);

        Button btnFileControl = findViewById(R.id.btnFileControl);
        Button btnPickFile = findViewById(R.id.btnPickFile);
        Button btnSaveFile = findViewById(R.id.btnSaveFile);


        // Open folder
        btnFileControl.setOnClickListener(v ->
                openFileManagerLauncher.launch(null)
        );


        // Pick existing file
        btnPickFile.setOnClickListener(v ->
                pickFileLauncher.launch(new String[]{"*/*"})
        );


        // Save file
        btnSaveFile.setOnClickListener(v -> {

            String fileName = etFileName.getText().toString().trim();

            if(fileName.isEmpty()){

                Toast.makeText(this,"Enter file name",Toast.LENGTH_SHORT).show();
                return;

            }

            if(!fileName.endsWith(".txt")){
                fileName = fileName + ".txt";
            }

            saveFileLauncher.launch(fileName);

        });

    }

}