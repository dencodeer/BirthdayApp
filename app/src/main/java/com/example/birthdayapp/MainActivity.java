package com.example.birthdayapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.DatePicker;
import androidx.appcompat.app.AppCompatActivity;
import com.example.birthdayapp.databinding.ActivityMainBinding;
import com.google.android.material.textfield.TextInputEditText;
import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private TextInputEditText etName;
    private DatePicker datePicker;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        initializeViews();
        setupButtonListener();
    }

    private void initializeViews() {
        etName = binding.etName;
        datePicker = binding.datePicker;
        Calendar calendar = Calendar.getInstance();
        datePicker.setMaxDate(calendar.getTimeInMillis());
    }

    private void setupButtonListener() {
        binding.btnCreateCard.setOnClickListener(v -> {
            if (validateInput()) {
                openBirthdayCard();
            }
        });
    }

    private boolean validateInput() {
        String name = etName.getText().toString().trim();

        if (name.isEmpty()) {
            etName.setError(getString(R.string.name_required));
            return false;
        }

        return true;
    }

    private void openBirthdayCard() {
        String name = etName.getText().toString().trim();

        int age = calculateAge();

        Intent intent = new Intent(this, BirthdayActivity.class);
        intent.putExtra("NAME", name);
        intent.putExtra("AGE", age);

        startActivity(intent);
    }

    private int calculateAge() {
        Calendar today = Calendar.getInstance();
        Calendar birthDate = Calendar.getInstance();

        birthDate.set(datePicker.getYear(), datePicker.getMonth(), datePicker.getDayOfMonth());

        int age = today.get(Calendar.YEAR) - birthDate.get(Calendar.YEAR);

        if (today.get(Calendar.DAY_OF_YEAR) < birthDate.get(Calendar.DAY_OF_YEAR)) {
            age--;
        }

        return age;
    }
}