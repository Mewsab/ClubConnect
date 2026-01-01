package com.example.clubconnect;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.FirebaseFirestore;

import java.util.List;

public class EventAdapter extends RecyclerView.Adapter<EventAdapter.ViewHolder> {

    private List<Events> eventList;
    private FirebaseFirestore firestore = FirebaseFirestore.getInstance();

    public EventAdapter(List<Events> eventList) {
        this.eventList = eventList;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView name, date, sport, location;
        Button delete;

        public ViewHolder(View v) {
            super(v);
            name = v.findViewById(R.id.txtEventName);
            date = v.findViewById(R.id.txtEventDate);
            sport = v.findViewById(R.id.txtEventSport);
            location = v.findViewById(R.id.txtEventLocation);
            delete = v.findViewById(R.id.btnRegister);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_event, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int pos) {
        Events e = eventList.get(pos);
        holder.name.setText(e.getTitle());
        holder.date.setText("📅 " + e.getDate());
        holder.sport.setText("🏀 " + e.getSportType());
        holder.location.setText("📍 " + e.getLocation());

        holder.delete.setText("Delete Event");
        holder.delete.setOnClickListener(v ->
                firestore.collection("events").document(e.getId()).delete()
        );
    }

    @Override
    public int getItemCount() {
        return eventList.size();
    }
}
