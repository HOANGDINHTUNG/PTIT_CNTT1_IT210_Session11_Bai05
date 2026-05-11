package com.re.bai05.model;

public class Doctor {

    private String doctorId;
    private String name;
    private String specialization;
    private int experience;
    private String phone;
    private String address;
    private String workingDate;
    private String avatar;

    public Doctor() {
    }

    public Doctor(String doctorId, String name, String specialization,
                  int experience, String phone, String address,
                  String workingDate, String avatar) {

        this.doctorId = doctorId;
        this.name = name;
        this.specialization = specialization;
        this.experience = experience;
        this.phone = phone;
        this.address = address;
        this.workingDate = workingDate;
        this.avatar = avatar;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(String doctorId) {
        this.doctorId = doctorId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public int getExperience() {
        return experience;
    }

    public void setExperience(int experience) {
        this.experience = experience;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getWorkingDate() {
        return workingDate;
    }

    public void setWorkingDate(String workingDate) {
        this.workingDate = workingDate;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }
}
