package com.re.ex.model;

public class Doctor {
    private String id;
    private String name;
    private String phone;
    private String specialty;
    private String avatar;

    public Doctor() {
    }

    public Doctor(String id, String name, String phone, String specialty, String avatar) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.specialty = specialty;
        this.avatar = avatar;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }
}

