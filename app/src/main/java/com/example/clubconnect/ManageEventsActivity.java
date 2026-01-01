package com.example.clubconnect;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.widget.ImageButton;

import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.List;

public class ManageEventsActivity extends AppCompatActivity {

    private List<Events> events = new ArrayList<>();
    private EventAdapter adapter;
    private FirebaseFirestore firestore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_events);

        firestore = FirebaseFirestore.getInstance();
        ImageButton btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());

        RecyclerView rv = findViewById(R.id.recyclerEvents);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new EventAdapter(events);
        rv.setAdapter(adapter);

        loadEvents();
    }
    private void loadEvents() {
        firestore.collection("events")
                .get()
                .addOnSuccessListener(query -> {
                    events.clear();
                    for (DocumentSnapshot doc : query) {
                        Events e = doc.toObject(Events.class);
                        e.setId(doc.getId());
                        events.add(e);
                    }
                    adapter.notifyDataSetChanged();
                });
    }}
