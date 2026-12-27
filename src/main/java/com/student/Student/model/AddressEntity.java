package com.student.Student.model;

import jakarta.persistence.*;

@Entity
@Table(name = "address_entity")
public class AddressEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="address_id")
    Integer addressId;

    @Column(name="building_name")
    public String buildingName;

    @Column(name = "street")
    public String street;

    @Column(name="city")
    public String city;

    @Column(name="country")
    public String country;

    @Column(name="pincode")
    public String pincode;

    public Integer getId() {
        return addressId;
    }

    public void setId(Integer id) {
        this.addressId = id;
    }

    public String getBuildingName() {
        return buildingName;
    }

    public void setBuildingName(String buildingName) {
        this.buildingName = buildingName;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }

    @Override
    public String toString() {
        return "AddressEntity{" +
                "id=" + addressId +
                ", buildingName='" + buildingName + '\'' +
                ", street='" + street + '\'' +
                ", city='" + city + '\'' +
                ", country='" + country + '\'' +
                ", pincode='" + pincode + '\'' +
                '}';
    }
}
