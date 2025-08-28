package com.lugovoy.spring.mvc;


import com.lugovoy.spring.mvc.validation.CheckEmail;
import jakarta.validation.constraints.Size;

public class Employee {

    @Size(min=2, max=50, message = "Лимит от 2 до 50")
    private String name;
    private String surname;
    private int salary;
    private String department;
    private String carBrend;
    private String languvich;

    @CheckEmail(value = "abc.com",message = "dfhfdh")
    private String email;

    public Employee() {
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getLanguvich() {
        return languvich;
    }

    public void setLanguvich(String languvich) {
        this.languvich = languvich;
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

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public String getDepartment() {
        return department;
    }

    public String getCarBrend() {
        return carBrend;
    }

    public void setCarBrend(String carBrend) {
        this.carBrend = carBrend;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", salary=" + salary +
                ", department='" + department + '\'' +
                ", carBrend='" + carBrend + '\'' +
                ", languvich='" + languvich + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
