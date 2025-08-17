
package com.example;

import com.fasterxml.jackson.annotation.JsonProperty;

public class User {
    @JsonProperty("Name")
    private String name;
    
    @JsonProperty("Surname")
    private String surname;
    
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

    @Override
    public String toString() {
        return "User{name='" + name + "', surname='" + surname + "'}";
    }
}
