package com.coptic.type.keyboard.free;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;

public class MainActivity extends AppCompatActivity {

    private EditText editTextDistance, editTextMileage;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textFuelUseResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextDistance = findViewById(R.id.editTextDistance);
        editTextMileage = findViewById(R.id.editTextMileage);
        btnCalculate = findViewById(R.id.btnCalculateFuelNeed);
        btnCopy = findViewById(R.id.btnCopyFuelUse);
        btnShare = findViewById(R.id.btnShareFuelUse);
        btnReset = findViewById(R.id.btnResetFuelUse);
        resultCard = findViewById(R.id.resultCardFuelUse);
        textFuelUseResult = findViewById(R.id.textFuelUseResult);

        resultCard.setVisibility(View.VISIBLE);
        textFuelUseResult.setText("Fuel needed will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateFuelNeed();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateFuelNeed() {
        String distanceStr = editTextDistance.getText().toString().trim();
        String mileageStr = editTextMileage.getText().toString().trim();

        if (distanceStr.isEmpty() || mileageStr.isEmpty()) {
            Toast.makeText(this, "Enter both distance and mileage.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double distance = Double.parseDouble(distanceStr);
            double mileage = Double.parseDouble(mileageStr);

            if (distance < 0 || mileage <= 0) {
                resultText = "Distance must be non-negative, mileage must be positive.";
            } else {
                double fuel = distance / mileage;
                resultText = "Fuel needed: " + String.format("%.2f", fuel) +
                        "\nDistance: " + String.format("%.2f", distance) +
                        "\nMileage: " + String.format("%.2f", mileage);
            }
            textFuelUseResult.setText(resultText);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("FuelUse Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextDistance.setText("");
        editTextMileage.setText("");
        resultText = "";
        textFuelUseResult.setText("Fuel needed will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}