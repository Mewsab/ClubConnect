package com.example.clubconnect;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public class CourtBookingActivity extends AppCompatActivity {
    FirebaseFirestore db;
    FirebaseAuth auth;
    RecyclerView recyclerBookings;
    List<CourtBookingModel> bookingList;
    CourtBookingAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_court_booking);

        db = FirebaseFirestore.getInstance();
        auth = FirebaseAuth.getInstance();
        Button btnBook = findViewById(R.id.btnBookCourt);

        EditText edtDate = findViewById(R.id.edtDate);
        EditText edtSportType = findViewById(R.id.edtSportType);
        EditText edtCourtNumber = findViewById(R.id.edtCourtNumber);
        EditText edtTimeSlot = findViewById(R.id.edtTimeSlot);

        recyclerBookings = findViewById(R.id.recyclerMyCourtBookings);
        recyclerBookings.setLayoutManager(new LinearLayoutManager(this));
        bookingList = new ArrayList<>();
        adapter = new CourtBookingAdapter(bookingList);
        recyclerBookings.setAdapter(adapter);

        loadMyBookings();

        btnBook.setOnClickListener(v -> {

            if (auth.getCurrentUser() == null) {
                Toast.makeText(this, "User not logged in", Toast.LENGTH_SHORT).show();
                return;
            }

            String date = edtDate.getText().toString().trim();
            String sportType = edtSportType.getText().toString().trim();
            String courtNumber = edtCourtNumber.getText().toString().trim();
            String timeSlot = edtTimeSlot.getText().toString().trim();

            if (date.isEmpty() || sportType.isEmpty() ||
                    courtNumber.isEmpty() || timeSlot.isEmpty()) {

                Toast.makeText(this, "Please fill all booking details", Toast.LENGTH_SHORT).show();
                return;
            }
            String userId = auth.getCurrentUser().getUid();

            Map<String, Object> booking = new HashMap<>();
            booking.put("userId", userId);
            booking.put("date", date);
            booking.put("sportType", sportType);
            booking.put("courtNumber", courtNumber);
            booking.put("timeSlot", timeSlot);

            db.collection("court_bookings")
                    .add(booking)
                    .addOnSuccessListener(doc -> {
                        Toast.makeText(this, "Court booked successfully!", Toast.LENGTH_SHORT).show();

                        edtDate.setText("");
                        edtSportType.setText("");
                        edtCourtNumber.setText("");
                        edtTimeSlot.setText("");

                        loadMyBookings();
                    })
                    .addOnFailureListener(e ->
                            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show()
                    );
        });}
    private void loadMyBookings() {
        if (auth.getCurrentUser() == null) return;
        String userId = auth.getCurrentUser().getUid();

        db.collection("court_bookings")
                .whereEqualTo("userId", userId)
                .get()
                .addOnSuccessListener(query -> {
                    bookingList.clear();
                    for (QueryDocumentSnapshot doc : query) {
                        CourtBookingModel booking = doc.toObject(CourtBookingModel.class);
                        bookingList.add(booking);
                    }
                    adapter.notifyDataSetChanged();
                });}}
