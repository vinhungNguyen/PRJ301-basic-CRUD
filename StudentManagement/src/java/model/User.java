/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author vinhung
 */
public class User {
    
    private int id;
    private String fullName;
    private String gender;
    private String date;
    private String email;
    private String phone;

    public User(int id, String fullName, String gender, String date, String email, String phone) {
        this.id = id;
        this.fullName = fullName;
        this.gender = gender;
        this.date = date;
        this.email = email;
        this.phone = phone;
    }

    public User(String fullName, String gender, String date, String email, String phone) {
        this.fullName = fullName;
        this.gender = gender;
        this.date = date;
        this.email = email;
        this.phone = phone;
    }
    
    

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public String toString() {
        return "User{" + "id=" + id + ", fullName=" + fullName + ", gender=" + gender + ", date=" + date + ", email=" + email + ", phone=" + phone + '}';
    }
    
    
    
}
