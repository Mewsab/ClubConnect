package com.example.clubconnect;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import com.google.firebase.firestore.FirebaseFirestore;

public class AddEventActivity extends AppCompatActivity {

    private FirebaseFirestore firestore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_event);

        firestore = FirebaseFirestore.getInstance();

        findViewById(R.id.btnSaveEvent).setOnClickListener(v -> saveEvent());
    }

    private void saveEvent() {

        String title = ((EditText)findViewById(R.id.edtTitle)).getText().toString().trim();
        String sport = ((EditText)findViewById(R.id.edtSport)).getText().toString().trim();
        String date = ((EditText)findViewById(R.id.edtDate)).getText().toString().trim();
        String location = ((EditText)findViewById(R.id.edtLocation)).getText().toString().trim();

        if (title.isEmpty() || sport.isEmpty() || date.isEmpty() || location.isEmpty()) {
            Toast.makeText(this, "All field should be filled", Toast.LENGTH_SHORT).show();
            return;
        }

        EventModel event = new EventModel(
                null,
                title,
                date,
                sport,
                location
        );

        firestore.collection("events")
                .add(event)
                .addOnSuccessListener(doc -> {
                    Toast.makeText(this, "Event added", Toast.LENGTH_SHORT).show();
                    finish();
                });
    }
}
