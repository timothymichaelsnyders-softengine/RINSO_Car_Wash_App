package com.example.rinso;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.journeyapps.barcodescanner.BarcodeEncoder;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class BookingQrScaning extends AppCompatActivity {
    private static final String TAG = "Booking QR Scanning Activity";

    ImageView image;
    EditText editText;
    Button btnCancel;
    TextView service_name, service_date;
    private String strQRCode = "";

    private ConnectionClass connectionClass;
    private Connection con;
    private String str;
    private PreparedStatement pst;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking_qr_scaning);

        // Connect to the DB
        connectionClass = new ConnectionClass();
        connect(); // get the context from the View.

        image = findViewById(R.id.image);
        editText = findViewById(R.id.editText);
        editText.setVisibility(View.GONE);
        btnCancel = findViewById(R.id.btnCancel);
        service_name = findViewById(R.id.service_name);

        strQRCode = getIntent().getIntExtra("id", 0) + "_"
                + getIntent().getStringExtra("service_name") + "_"
                + getIntent().getStringExtra("date");

        generateQRCode(strQRCode);

        btnCancel.setOnClickListener(v -> {
            if(String.valueOf(getIntent().getIntExtra("id", 0)).isEmpty()) {
                Toast.makeText(this, "No Booking ID found!", Toast.LENGTH_SHORT).show();
            } else {
                if( updateBookingStatus(getIntent().getIntExtra("id", 0)) ) {
                    Toast.makeText(this, "Booking cancelled.", Toast.LENGTH_SHORT).show();
                    // force press the android BACK button to return to booking screen.
                    finish();
                } else {
                    Toast.makeText(this, "Oops something went wrong. Please try again later.", Toast.LENGTH_SHORT).show();
                }
           }
        });

    }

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
        });
    }

    /**
     * Updates the status of the booking to CANCELLED.
     * Does not delete the record because it is historical data!
     * @param bookingID
     * @return
     */
    private boolean updateBookingStatus(int bookingID) {
        try {
            con = connectionClass.CONN();
            pst = con.prepareStatement("UPDATE bookings SET status != ? WHERE id = " + bookingID);
            pst.setString(1, "ACTIVE");

            int rowAffected = pst.executeUpdate();
            // check if query was successfully executed!
            if( rowAffected > 0 ) {
                System.out.println("Booking cancelled successfully.");
                Log.i(TAG, "Booking cancelled successfully.");
                return true;
            } else {
                System.err.println("Error in syntax.");
                Log.e(TAG, "Error in syntax.");
                return false;
            }
        } catch(Exception e) {
            e.printStackTrace();
            Log.e(TAG, "handleProfile: Error updating booking status.");
        }
        return false;
    }

    /**
     * Simple function to generate a QR code using the ZXing library.
     * uses booking_id, client_name & status to generate a generic QR code for each booking.
     * @param string
     */
    private void generateQRCode(String string) {
        BarcodeEncoder barcodeEncoder = new BarcodeEncoder();
        try {
            Bitmap bitmap = barcodeEncoder.encodeBitmap(string, BarcodeFormat.QR_CODE, 400, 400);
            image.setImageBitmap(bitmap);
        } catch(WriterException e) {
            e.printStackTrace();
        }
    }
}