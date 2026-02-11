package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class EditContactActivity extends AppCompatActivity {

    private EditText editName, editPhone;
    private Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_contact);

        editName = findViewById(R.id.editName);
        editPhone = findViewById(R.id.editPhone);
        btnSave = findViewById(R.id.btnSave);

        // استلام البيانات من الـ Intent
        Intent intent = getIntent();
        String name = intent.getStringExtra("name");
        String phone = intent.getStringExtra("phone");
        int position = intent.getIntExtra("position", -1);

        // عرض البيانات القديمة في الحقول
        editName.setText(name);
        editPhone.setText(phone);

        // زر الحفظ
        btnSave.setOnClickListener(v -> {
            String newName = editName.getText().toString();
            String newPhone = editPhone.getText().toString();

            // تجهيز النتيجة للعودة إلى MainActivity
            Intent resultIntent = new Intent();
            resultIntent.putExtra("newName", newName);
            resultIntent.putExtra("newPhone", newPhone);
            resultIntent.putExtra("position", position);

            setResult(RESULT_OK, resultIntent);
            finish(); // يرجعك على MainActivity
        });
    }
}
