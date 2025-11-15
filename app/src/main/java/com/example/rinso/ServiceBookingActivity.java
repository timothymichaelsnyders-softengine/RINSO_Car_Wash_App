package com.example.rinso;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ServiceBookingActivity extends AppCompatActivity {

    private static final String TAG = "ServiceBookingActivity"; // Tag for logging

    TextView tvServiceName, tvServicePrice, tvLoyaltyPoints, tvServiceDescription;
    Button btnBookService;

    Session session;

    // Declare some variables:
    private ConnectionClass connectionClass;
    private Connection con;
    private String str;
    private PreparedStatement pst;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_service_booking);

        session = new Session(this);

        connectionClass = new ConnectionClass();
        connect();

        tvServiceName = findViewById(R.id.tvServiceName);
        tvServicePrice = findViewById(R.id.tvServicePrice);
        tvLoyaltyPoints = findViewById(R.id.tvLoyaltyPoints);
        tvServiceDescription = findViewById(R.id.tvServiceDescription);
        btnBookService = findViewById(R.id.btnBookService);

        // set the extra information of the service
        tvServiceName.setText(getIntent().getStringExtra("service_name"));
        tvServicePrice.setText(getIntent().getStringExtra("service_price"));
        tvLoyaltyPoints.setText("Earn " + getIntent().getIntExtra("service_loyalty_points", 25) + " loyalty points.");
        tvServiceDescription.setText(getIntent().getStringExtra("service_description"));

        btnBookService.setOnClickListener(v -> {
            boolean booked = bookService(session.getUserId(), getIntent().getIntExtra("id", 0), getIntent());
            if( booked ) {
                // testing sending whatsapp message with confirmation of booking!
//                String p = Utilities.editMobileNumber(session.getPhoneNumber());
                //Toast.makeText(this, "User ID: " + session.getUserId() + "\nService ID: " + getIntent().getIntExtra("id", 0), Toast.LENGTH_SHORT).show();
                Toast.makeText(this, "Booking successful. Check Bookings tab.", Toast.LENGTH_SHORT).show();
//                Intent i = new Intent(Intent.ACTION_VIEW);
//                i.setData(Uri.parse("http://api.whatsapp.com/send?phone=" + p + "&text=Welcome to Rinso on Whatsapp. Your account has been successfully registered."));
//                startActivity(i);
            } else {
                Toast.makeText(this, "Oops something went wrong. Please try booking again later.", Toast.LENGTH_LONG).show();
            }
        });

    }

    private boolean bookService(int userId, int serviceId, Intent intent) {
        try {
            con = connectionClass.CONN();
            pst = con.prepareStatement("INSERT INTO bookings values(?,?,?,?,?,?)");
            pst.setInt(1, connectionClass.autoIncID("bookings"));
            pst.setString(2, intent.getStringExtra("service_name"));
            pst.setString(3, "ACTIVE");
            pst.setString(4, new SimpleDateFormat("yyyy/MM/dd HH:mm:ss").format(Calendar.getInstance().getTime()));
            pst.setInt(5, userId);
            pst.setString(6, session.getUserName());

            boolean result = pst.execute();
            // check if query was successfully executed!
            if( !result ) {
                System.out.println("Booking inserted successfully.");
                Log.i(TAG, "Booking inserted successfully.");
                return true;
            } else {
                System.err.println("Error in syntax.");
                Log.e(TAG, "Error in syntax.");
                return false;
            }
        } catch(Exception e) {
            e.printStackTrace();
            Log.e(TAG, "handleBooking: Error inserting into bookings table.");
        }
        return false;
    }

    /**
     * Initial connection when screen loads
     */
    @SuppressLint("NewApi")
    public void connect() {
        ExecutorService executorService = Executors.newSingleThreadExecutor();
        executorService.execute(() -> {
            try {
                con = connectionClass.CONN();
                if( con == null ) {
                    str = "Error in connection with MySQL Server!";
                } else {
                    str = "Connected with MySQL Server!";
                }
            } catch(Exception e) {
                throw new RuntimeException();
            }

            runOnUiThread(() -> {
                try{
                    Thread.sleep(1000);
                } catch(InterruptedException e) {
                    e.printStackTrace();
                }
                Toast.makeText(this, str, Toast.LENGTH_SHORT).show();

            });
        });
    }

}