package com.example.clubconnect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
public class CourtBookingAdapter extends RecyclerView.Adapter<CourtBookingAdapter.ViewHolder> {
    List<CourtBookingModel> list;
    public CourtBookingAdapter(List<CourtBookingModel> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.court_booking_item, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CourtBookingModel b = list.get(position);
        holder.txtInfo.setText(
                b.getSportType() + " - " +
                        b.getCourtNumber() + "\n" +
                        b.getDate() + " | " + b.getTimeSlot()
        );
    }
    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtInfo;
        ViewHolder(View itemView) {
            super(itemView);
            txtInfo = itemView.findViewById(R.id.txtBookingInfo);
        }
    }}
