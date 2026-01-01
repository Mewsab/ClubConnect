package com.example.clubconnect;

import android.os.Bundle;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;

public class MyRegistrationsActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    MyRegistrationAdapter adapter;
    ArrayList<EventModel> list;
    FirebaseFirestore db;
    FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_registrations_activity);

        recyclerView = findViewById(R.id.recyclerMyEvents);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        list = new ArrayList<>();
        adapter = new MyRegistrationAdapter(list);
        recyclerView.setAdapter(adapter);

        db = FirebaseFirestore.getInstance();
        auth = FirebaseAuth.getInstance();

        loadMyRegistrations();
    }
    private void loadMyRegistrations() {
        String userId = auth.getCurrentUser().getUid();

        db.collection("registrations")
                .whereEqualTo("userId", userId)
                .get()
                .addOnSuccessListener(query -> {
                    list.clear();
                    for (QueryDocumentSnapshot doc : query) {

                        EventModel event = new EventModel(
                                doc.getString("eventId"),
                                doc.getString("eventTitle"),
                                doc.getString("date"),
                                doc.getString("sport"),
                                doc.getString("location")
                        );

                        list.add(event);
                    }
                    adapter.notifyDataSetChanged();
                });}}
