package com.rishu.cls;



import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;

@Entity
@Table(name = "retvals")
public class Retvals {

    @Id
    @Column(name = "id")
    private int id;

    @Column(name = "valsent")
    private String valsent;

    @Column(name = "sname")
    private String sname;

    // Default constructor
    public Retvals() {
        super();
    }

    // Parameterized constructor
    public Retvals(int id, String valsent, String sname) {
        this.id = id;
        this.valsent = valsent;
        this.sname = sname;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getValsent() {
        return valsent;
    }

    public void setValsent(String valsent) {
        this.valsent = valsent;
    }

    public String getSname() {
        return sname;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }
}