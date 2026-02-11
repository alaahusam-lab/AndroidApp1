package com.example.myapplication;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class DetailsActivity extends AppCompatActivity {

    private ImageView imgContact;
    private TextView txtName, txtPhone;
    private Button btnCall, btnEdit;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        imgContact = findViewById(R.id.imgContact);
        txtName = findViewById(R.id.txtName);
        txtPhone = findViewById(R.id.txtPhone);
        btnCall = findViewById(R.id.btnCall);
        btnEdit = findViewById(R.id.btnEdit);

        // استلام البيانات من الـ Intent
        Intent intent = getIntent();
        String name = intent.getStringExtra("name");
        String phone = intent.getStringExtra("phone");
        String imageUriString = intent.getStringExtra("imageUri");
        int imageResId = intent.getIntExtra("imageResId", 0);

        txtName.setText(name);
        txtPhone.setText(phone);

        if (imageUriString != null) {
            imgContact.setImageURI(Uri.parse(imageUriString));
        } else if (imageResId != 0) {
            imgContact.setImageResource(imageResId);
        }

        // زر الاتصال
        btnCall.setOnClickListener(v -> {
            Intent dialIntent = new Intent(Intent.ACTION_DIAL);
            dialIntent.setData(Uri.parse("tel:" + phone));
            startActivity(dialIntent);
        });
        // زر التعديل
        btnEdit.setOnClickListener(v -> {
            Intent editIntent = new Intent(DetailsActivity.this, EditContactActivity.class);
            editIntent.putExtra("name", name);
            editIntent.putExtra("phone", phone);
            editIntent.putExtra("position", getIntent().getIntExtra("position", -1));
            startActivity(editIntent);
            finish(); // يغلق DetailsActivity عشان ما يرجع لها بعد الحفظ
        });





    }
}




