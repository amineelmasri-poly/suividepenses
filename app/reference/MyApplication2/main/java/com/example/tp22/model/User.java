package com.example.tp22.model;

public class User {

    //attributs + constructeur + methodes + getter / setter + to
    private String id;
    private String nomprenom;
    private String email;
    private String password;
    private String genre;

    public User() {
        id ="";
        nomprenom ="";
        email ="";
        password ="";
        genre ="";
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNomprenom() {
        return nomprenom;
    }

    public void setNomprenom(String nomprenom) {
        this.nomprenom = nomprenom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    @Override
    public String toString() {
        return "User{" +
                "id='" + id + '\'' +
                ", nomprenom='" + nomprenom + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", genre='" + genre + '\'' +
                '}';
    }
}
