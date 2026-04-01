package com.ownCompany.service.secretService.secretServiceDTO;


public class secretEntity {
    private Integer id;
    private String name;
    private Integer age;
    private String transaction;

    // Getters and Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public String getTransaction() {
        return transaction;
    }

    public void setTransaction(String transaction) {
        this.transaction = transaction;
    }

    public String toString() {
        return "SecretEntity{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", transaction='" + transaction + '\'' +
                '}';
    }
}