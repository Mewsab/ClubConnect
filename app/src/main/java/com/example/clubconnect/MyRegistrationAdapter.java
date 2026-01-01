package com.example.clubconnect;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MyRegistrationAdapter extends RecyclerView.Adapter<MyRegistrationAdapter.ViewHolder> {

    ArrayList<EventModel> list;
    public MyRegistrationAdapter(ArrayList<EventModel> list) {
        this.list = list;
    }
    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView title, date, sport, location;

        ViewHolder(View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.txtEventTitle);
            date = itemView.findViewById(R.id.txtEventDate);
            sport = itemView.findViewById(R.id.txtEventSport);
            location = itemView.findViewById(R.id.txtEventLocation);
        }
    }
    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.my_registration, parent, false);
        return new ViewHolder(v);
    }
    @Override
    public void onBindViewHolder(ViewHolder h, int pos) {
        EventModel e = list.get(pos);
        h.title.setText(e.getTitle());
        h.date.setText("📅 " + e.getDate());
        h.sport.setText("🏀 " + e.getSportType());
        h.location.setText("📍 " + e.getLocation());
    }
    @Override
    public int getItemCount() {
        return list.size();
    }}

