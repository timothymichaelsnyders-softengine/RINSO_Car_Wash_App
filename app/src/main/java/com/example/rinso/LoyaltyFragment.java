package com.example.rinso;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

// TODO: Connect this fragment to the backend to fetch and display user loyalty points.
public class LoyaltyFragment extends Fragment {

    private TextView loyaltyPointsText;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_loyalty, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        loyaltyPointsText = view.findViewById(R.id.loyalty_points_text);
        // The text will be set here once the backend logic for loyalty points is available.
        loyaltyPointsText.setText("Avail Points: --");
    }
}
