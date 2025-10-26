package edu.jarv.login_fx;

import java.time.LocalDate;

public class Jugador {
    private int id;
    private String name;
    private String surname;
    private String nickname;
    private String country;
    private LocalDate birthdate;
    private String gameType;

    public Jugador(String name, String surname, String nickname, String country, LocalDate birthdate, String gameType) {
        this.name = name;
        this.surname = surname;
        this.nickname = nickname;
        this.country = country;
        this.birthdate = birthdate;
        this.gameType = gameType;
    }

    public Jugador(int id, String name, String surname, String nickname, String country, LocalDate birthdate, String gameType) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.nickname = nickname;
        this.country = country;
        this.birthdate = birthdate;
        this.gameType = gameType;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public LocalDate getBirthdate() {
        return birthdate;
    }

    public void setBirthdate(LocalDate birthdate) {
        this.birthdate = birthdate;
    }

    public String getGameType() {
        return gameType;
    }

    public void setGameType(String gameType) {
        this.gameType = gameType;
    }

}
