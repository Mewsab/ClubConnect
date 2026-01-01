package com.example.clubconnect;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserEventAdapter extends RecyclerView.Adapter<UserEventAdapter.EventViewHolder> {

    Context context;
    List<EventModel> eventList;
    FirebaseFirestore db;
    FirebaseAuth auth;

    public UserEventAdapter(Context context, List<EventModel> eventList) {
        this.context = context;
        this.eventList = eventList;
        db = FirebaseFirestore.getInstance();
        auth = FirebaseAuth.getInstance();
    }

    @NonNull
    @Override
    public EventViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_event_user, parent, false);
        return new EventViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EventViewHolder holder, int position) {
        EventModel event = eventList.get(position);

        holder.txtTitle.setText(event.getTitle());
        holder.txtDate.setText("📅 " + event.getDate());
        holder.txtSportType.setText("🏀 " + event.getSportType());
        holder.txtLocation.setText("📍 " + event.getLocation());

        String userId = auth.getCurrentUser().getUid();
        String docId = userId + "_" + event.getEventId();
        Log.d("EVENT_DEBUG", "Event ID = " + event.getEventId());

        db.collection("registrations")
                .document(docId)
                .get()
                .addOnSuccessListener(doc -> {
                    if (doc.exists()) {
                        holder.btnRegister.setText("Registered");
                        holder.btnRegister.setEnabled(false);
                    } else {
                        holder.btnRegister.setText("Register");
                        holder.btnRegister.setEnabled(true);

                        holder.btnRegister.setOnClickListener(v ->
                                registerForEvent(event, holder));
                    }
                });
    }

    private void registerForEvent(EventModel event, EventViewHolder holder) {

        FirebaseUser user = auth.getCurrentUser();
        if (user == null) {
            Toast.makeText(context, "User not logged in", Toast.LENGTH_SHORT).show();
            return;
        }

        String userId = user.getUid();

        if (event.getEventId() == null) {
            Toast.makeText(context, "Event ID is missing", Toast.LENGTH_LONG).show();
            return;
        }

        String docId = userId + "_" + event.getEventId();

        Map<String, Object> data = new HashMap<>();
        data.put("userId", userId);
        data.put("eventId", event.getEventId());
        data.put("eventTitle", event.getTitle());
        data.put("date", event.getDate());
        data.put("sport", event.getSportType());
        data.put("location", event.getLocation());

        db.collection("registrations")
                .document(docId)
                .set(data)
                .addOnSuccessListener(aVoid -> {
                    Toast.makeText(context, "Successfully registered!", Toast.LENGTH_SHORT).show();
                    holder.btnRegister.setText("Registered");
                    holder.btnRegister.setEnabled(false);
                })
                .addOnFailureListener(e ->
                        Toast.makeText(context, "FAILED: " + e.getMessage(), Toast.LENGTH_LONG).show()
                );
    }

    @Override
    public int getItemCount() {
        return eventList.size();
    }

    static class EventViewHolder extends RecyclerView.ViewHolder {

        TextView txtTitle, txtDate, txtSportType, txtLocation;
        Button btnRegister;

        public EventViewHolder(@NonNull View itemView) {
            super(itemView);
            txtTitle = itemView.findViewById(R.id.txtEventTitle);
            txtDate = itemView.findViewById(R.id.txtEventDate);
            txtSportType = itemView.findViewById(R.id.txtEventSport);
            txtLocation = itemView.findViewById(R.id.txtEventLocation);
            btnRegister = itemView.findViewById(R.id.btnRegister);
        }}}
