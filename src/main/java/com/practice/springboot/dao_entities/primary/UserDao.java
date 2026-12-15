package com.practice.springboot.dao_entities.primary;

import jakarta.persistence.*;

import java.io.Serializable;

@Entity
@Table(name = "user_dao")
public class UserDao implements Serializable {

    @Id
   @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name = "name")
    private String name;
    @Column(name="age")
    private Integer age;

    private String city;
    private String phoneNumber;

    private String govId;

    private String state;


    public UserDao(String name, Integer age) {
        this.name = name;
        this.age = age;
    }

    public UserDao() {
        // JPA requires this
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getGovId() {
        return govId;
    }

    public void setGovId(String govId) {
        this.govId = govId;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }
}
