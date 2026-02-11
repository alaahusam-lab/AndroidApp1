package com.example.myapplication;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class MainActivity extends AppCompatActivity {
    private RecyclerView recyclerViewContacts;
    private ContactsAdapter contactsAdapter;
    private ArrayList<Contact> contactsList;
    private FloatingActionButton btnAddContact;
    private Button btnSwitchLayout;
    private boolean isLinearLayout = true;

    private ActivityResultLauncher<Intent> addContactLauncher;
    private ActivityResultLauncher<Intent> editContactLauncher; // لاستقبال نتيجة التعديل

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerViewContacts = findViewById(R.id.recyclerViewContacts);
        btnAddContact = findViewById(R.id.btnAddContact);
        btnSwitchLayout = findViewById(R.id.btnSwitchLayout);

        // Static contacts list
        contactsList = new ArrayList<>();
        contactsList.add(new Contact("Kenan", "0599000001", R.drawable.bussiness));
        contactsList.add(new Contact("Layan", "0599000002", R.drawable.bent));
        contactsList.add(new Contact("Salma", "0599000003", R.drawable.girl));
        contactsList.add(new Contact("Hala", "0599000004", R.drawable.woman));
        contactsList.add(new Contact("Adam", "0599000005", R.drawable.boy));
        contactsList.add(new Contact("Work", "0599000006", R.drawable.teamwork));
        contactsList.add(new Contact("Family", "0599000007", R.drawable.youth));
        contactsList.add(new Contact("Kareem", "0599000008", R.drawable.man));

        // Load saved contacts from SharedPreferences
        loadSavedContacts();

        contactsAdapter = new ContactsAdapter(this, contactsList);
        recyclerViewContacts.setLayoutManager(new LinearLayoutManager(this));
        recyclerViewContacts.setAdapter(contactsAdapter);

        // استقبال نتيجة إضافة جهة اتصال جديدة
        addContactLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK) {
                        Intent data = result.getData();
                        if (data != null) {
                            String name = data.getStringExtra("name");
                            String phone = data.getStringExtra("phone");

                            contactsList.add(new Contact(name, phone, R.drawable.ic_person));
                            contactsAdapter.notifyItemInserted(contactsList.size() - 1);

                            saveContact(name, phone);

                            Toast.makeText(MainActivity.this,
                                    "Contact added: " + name,
                                    Toast.LENGTH_SHORT).show();
                        }
                    }
                }
        );

        // استقبال نتيجة تعديل جهة الاتصال
        editContactLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK) {
                        Intent data = result.getData();
                        if (data != null) {
                            String newName = data.getStringExtra("newName");
                            String newPhone = data.getStringExtra("newPhone");
                            int position = data.getIntExtra("position", -1);

                            if (position != -1) {
                                Contact contact = contactsList.get(position);
                                contact.setName(newName);
                                contact.setPhone(newPhone);
                                contactsAdapter.notifyItemChanged(position);

                                updateContactsPrefs();

                                Toast.makeText(MainActivity.this,
                                        "Contact updated: " + newName,
                                        Toast.LENGTH_SHORT).show();
                            }
                        }
                    }
                }
        );

        // زر إضافة جهة اتصال جديدة
        btnAddContact.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddContactActivity.class);
            addContactLauncher.launch(intent);
        });

        // زر تبديل التخطيط
        btnSwitchLayout.setOnClickListener(v -> {
            if (isLinearLayout) {
                recyclerViewContacts.setLayoutManager(new GridLayoutManager(this, 2));
                isLinearLayout = false;
                Toast.makeText(MainActivity.this,
                        "Switched to Grid Layout",
                        Toast.LENGTH_SHORT).show();
            } else {
                recyclerViewContacts.setLayoutManager(new LinearLayoutManager(this));
                isLinearLayout = true;
                Toast.makeText(MainActivity.this,
                        "Switched to Linear Layout",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void saveContact(String name, String phone) {
        SharedPreferences prefs = getSharedPreferences("ContactsPrefs", MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();

        String contactData = name + ";" + phone;

        Set<String> contactsSet = prefs.getStringSet("contacts", new HashSet<>());
        contactsSet.add(contactData);

        editor.putStringSet("contacts", contactsSet);
        editor.apply();
    }

    private void loadSavedContacts() {
        SharedPreferences prefs = getSharedPreferences("ContactsPrefs", MODE_PRIVATE);
        Set<String> contactsSet = prefs.getStringSet("contacts", new HashSet<>());

        for (String contactData : contactsSet) {
            String[] parts = contactData.split(";");
            if (parts.length == 2) {
                String name = parts[0];
                String phone = parts[1];
                contactsList.add(new Contact(name, phone, R.drawable.ic_person));
            }
        }
    }

    private void updateContactsPrefs() {
        SharedPreferences prefs = getSharedPreferences("ContactsPrefs", MODE_PRIVATE);
        Set<String> contactsSet = new HashSet<>();
        for (Contact c : contactsList) {
            contactsSet.add(c.getName() + ";" + c.getPhone());
        }
        prefs.edit().putStringSet("contacts", contactsSet).apply();
    }

    // دالة لاستدعاء شاشة التعديل
    public void openEditContact(Contact contact, int position) {
        Intent intent = new Intent(this, EditContactActivity.class);
        intent.putExtra("name", contact.getName());
        intent.putExtra("phone", contact.getPhone());
        intent.putExtra("position", position);
        editContactLauncher.launch(intent);
    }
}
