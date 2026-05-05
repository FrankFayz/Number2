package com.example.number2;

import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    // UI Components
    private TextInputEditText etPatientName, etPatientAge;
    private CheckBox cbFever, cbCough, cbHeadache, cbStomachPain;
    private RadioGroup rgSeverity;
    private RadioButton rbMild, rbModerate, rbSevere;
    private MaterialButton btnSubmit, btnClear;
    private CardView cvSummary;
    private TextView tvSummaryName, tvSummaryAge, tvSummarySymptoms, tvSummarySeverity, tvSubmissionTime;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initializeViews();
        setupListeners();
    }


    private void initializeViews() {

        etPatientName = findViewById(R.id.etPatientName);
        etPatientAge = findViewById(R.id.etPatientAge);


        cbFever = findViewById(R.id.cbFever);
        cbCough = findViewById(R.id.cbCough);
        cbHeadache = findViewById(R.id.cbHeadache);
        cbStomachPain = findViewById(R.id.cbStomachPain);


        rgSeverity = findViewById(R.id.rgSeverity);
        rbMild = findViewById(R.id.rbMild);
        rbModerate = findViewById(R.id.rbModerate);
        rbSevere = findViewById(R.id.rbSevere);


        btnSubmit = findViewById(R.id.btnSubmit);
        btnClear = findViewById(R.id.btnClear);


        cvSummary = findViewById(R.id.cvSummary);
        tvSummaryName = findViewById(R.id.tvSummaryName);
        tvSummaryAge = findViewById(R.id.tvSummaryAge);
        tvSummarySymptoms = findViewById(R.id.tvSummarySymptoms);
        tvSummarySeverity = findViewById(R.id.tvSummarySeverity);
        tvSubmissionTime = findViewById(R.id.tvSubmissionTime);
    }


    private void setupListeners() {
        btnSubmit.setOnClickListener(v -> handleSubmit());
        btnClear.setOnClickListener(v -> clearForm());
    }


    private void handleSubmit() {

        if (!validateInputs()) {
            return;
        }


        String patientName = etPatientName.getText().toString().trim();
        String patientAge = etPatientAge.getText().toString().trim();
        ArrayList<String> selectedSymptoms = getSelectedSymptoms();
        String severity = getSelectedSeverity();


        displaySummary(patientName, patientAge, selectedSymptoms, severity);


        Toast.makeText(this, "Report submitted successfully!", Toast.LENGTH_SHORT).show();
    }


    private boolean validateInputs() {

        if (etPatientName.getText().toString().trim().isEmpty()) {
            showError("Please enter patient name");
            return false;
        }


        String ageText = etPatientAge.getText().toString().trim();
        if (ageText.isEmpty()) {
            showError("Please enter patient age");
            return false;
        }

        try {
            int age = Integer.parseInt(ageText);
            if (age <= 0 || age > 150) {
                showError("Please enter a valid age (1-150)");
                return false;
            }
        } catch (NumberFormatException e) {
            showError("Age must be a valid number");
            return false;
        }


        if (!isAnySymptomSelected()) {
            showError("Please select at least one symptom");
            return false;
        }


        if (rgSeverity.getCheckedRadioButtonId() == -1) {
            showError("Please select severity level");
            return false;
        }

        return true;
    }


    private boolean isAnySymptomSelected() {
        return cbFever.isChecked() || cbCough.isChecked() || 
               cbHeadache.isChecked() || cbStomachPain.isChecked();
    }

    private ArrayList<String> getSelectedSymptoms() {
        ArrayList<String> symptoms = new ArrayList<>();

        if (cbFever.isChecked()) {
            symptoms.add("Fever");
        }
        if (cbCough.isChecked()) {
            symptoms.add("Cough");
        }
        if (cbHeadache.isChecked()) {
            symptoms.add("Headache");
        }
        if (cbStomachPain.isChecked()) {
            symptoms.add("Stomach Pain");
        }

        return symptoms;
    }


    private String getSelectedSeverity() {
        int selectedId = rgSeverity.getCheckedRadioButtonId();

        if (selectedId == rbMild.getId()) {
            return "Mild";
        } else if (selectedId == rbModerate.getId()) {
            return "Moderate";
        } else if (selectedId == rbSevere.getId()) {
            return "Severe";
        }

        return "Not Selected";
    }


    private void displaySummary(String name, String age, ArrayList<String> symptoms, String severity) {

        tvSummaryName.setText(name);
        tvSummaryAge.setText(age + " years");


        StringBuilder symptomsText = new StringBuilder();
        for (int i = 0; i < symptoms.size(); i++) {
            symptomsText.append(symptoms.get(i));
            if (i < symptoms.size() - 1) {
                symptomsText.append(", ");
            }
        }
        tvSummarySymptoms.setText(symptomsText.toString());


        tvSummarySeverity.setText(severity);


        String currentTime = new SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault()).format(new Date());
        tvSubmissionTime.setText(currentTime);


        cvSummary.setVisibility(android.view.View.VISIBLE);
        btnClear.setVisibility(android.view.View.VISIBLE);
    }


    private void clearForm() {

        etPatientName.setText("");
        etPatientAge.setText("");

        cbFever.setChecked(false);
        cbCough.setChecked(false);
        cbHeadache.setChecked(false);
        cbStomachPain.setChecked(false);

        rgSeverity.clearCheck();


        cvSummary.setVisibility(android.view.View.GONE);
        btnClear.setVisibility(android.view.View.GONE);


        Toast.makeText(this, "Form cleared", Toast.LENGTH_SHORT).show();
        etPatientName.requestFocus();
    }


    private void showError(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}