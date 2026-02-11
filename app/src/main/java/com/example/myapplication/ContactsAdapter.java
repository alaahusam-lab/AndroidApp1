package com.example.myapplication;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class ContactsAdapter extends RecyclerView.Adapter<ContactsAdapter.ContactViewHolder> {

    private Context context;
    private ArrayList<Contact> contactsList;

    public ContactsAdapter(Context context, ArrayList<Contact> contactsList) {
        this.context = context;
        this.contactsList = contactsList;
    }

    @NonNull
    @Override
    public ContactViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.contact_item, parent, false);
        return new ContactViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ContactViewHolder holder, int position) {
        Contact contact = contactsList.get(position);

        holder.txtName.setText(contact.getName());
        holder.txtPhone.setText(contact.getPhone());
        holder.imgContact.setImageResource(contact.getImageResId());

        // عند الضغط على العنصر → فتح شاشة التفاصيل
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, DetailsActivity.class);
            intent.putExtra("name", contact.getName());
            intent.putExtra("phone", contact.getPhone());
            intent.putExtra("imageResId", contact.getImageResId());
            intent.putExtra("position", position); // مهم لإرسال رقم العنصر
            context.startActivity(intent);
        });




        // عند الضغط المطوّل → حذف جهة الاتصال
        holder.itemView.setOnLongClickListener(v -> {
            int pos = holder.getAdapterPosition();
            if (pos != RecyclerView.NO_POSITION) {
                Contact removedContact = contactsList.get(pos);

                // امسح من القائمة
                contactsList.remove(pos);
                notifyItemRemoved(pos);

                // امسح من SharedPreferences
                SharedPreferences prefs = context.getSharedPreferences("ContactsPrefs", Context.MODE_PRIVATE);
                Set<String> contactsSet = prefs.getStringSet("contacts", new HashSet<>());
                contactsSet.remove(removedContact.getName() + ";" + removedContact.getPhone());
                prefs.edit().putStringSet("contacts", contactsSet).apply();

                // Toast للتأكيد
                Toast.makeText(context, "Deleted: " + removedContact.getName(), Toast.LENGTH_SHORT).show();
            }
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return contactsList.size();
    }

    public static class ContactViewHolder extends RecyclerView.ViewHolder {
        ImageView imgContact;
        TextView txtName, txtPhone;


        public ContactViewHolder(@NonNull View itemView) {
            super(itemView);
            imgContact = itemView.findViewById(R.id.imgContact);
            txtName = itemView.findViewById(R.id.txtName);
            txtPhone = itemView.findViewById(R.id.txtPhone);

        }
    }
}

