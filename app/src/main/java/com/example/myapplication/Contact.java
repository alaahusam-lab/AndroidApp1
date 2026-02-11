package com.example.myapplication;

public class Contact {
    private String name;
    private String phone;
    private int imageResId; // صورة من drawable (افتراضية أو ثابتة)

    public Contact(String name, String phone, int imageResId) {
        this.name = name;
        this.phone = phone;
        this.imageResId = imageResId;
    }

    // Getters
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public int getImageResId() { return imageResId; }

    // Setters (مهم للتعديل)
    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setImageResId(int imageResId) {
        this.imageResId = imageResId;
    }
}
