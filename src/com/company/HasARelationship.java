package com.company;
class adress{
    public String street;
    public String city;

    public adress(String street, String city) {
        this.city=city;
        this.street=street;
    }
/*
    public void setStreet(String street) {
        this.street = street;
    }

    public String getStreet() {
        return street;
    }

    public String getCity() {
        return city;
    }

 */

    @Override
    public String toString() {
        return "{" +
                "street='" + street + '\'' +
                ", city='" + city + '\'' +
                '}';
    }
}
class emp{
    int Eid=1 ;
    int id;
    private String name;
    private double salary;
    private adress address;// Has-A relationship

    public emp(int id, String name, double salary, adress address) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.address = address;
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

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public adress getAddress() {
        return address;
    }

    public void setAddress(adress address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "emp{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", salary=" + salary +
                ", address=" + address +
                '}';
    }
}
public class HasARelationship {
    public static void main(String[] args){
        adress ad=new adress("ringroad","akola");
       // System.out.println(ad.toString());
        adress ad1=new adress("mengenagar","akola");
        emp e1=new emp(1,"Rohan",200000,ad);
        emp e2=new emp(2,"Rohan2",300000,ad);
        System.out.println(e1.toString());
        System.out.println();
        System.out.println(e2.toString());
    }
}
