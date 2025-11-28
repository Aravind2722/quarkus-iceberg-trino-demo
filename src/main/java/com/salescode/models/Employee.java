package com.salescode.models;

public class Employee {

    private int id;
    private String name;
    private String department;
    private String op;

    public Employee() {
    }

    public Employee(int id, String name, String department, String op) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.op = op;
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

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getOp() {
        return op;
    }

    public void setOp(String op) {
        this.op = op;
    }
}
