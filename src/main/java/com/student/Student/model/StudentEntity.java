package com.student.Student.model;

import jakarta.persistence.*;


@Entity
@Table(
        name="student_entity",
        uniqueConstraints = @UniqueConstraint(columnNames = {"email"})
)
public class StudentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer id;

    @Column(name="name")
    public String name;

    @Column(name="email")
    public String email;

    @Column(name="phone_number")
    public String phoneNumber;

    @Column(name="last_name")
    public String lastName;

    @JoinColumn(name="address_id")
    @ManyToOne(cascade = CascadeType.PERSIST)
    public AddressEntity address;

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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public AddressEntity getAddressEntity() {
        return address;
    }

    public void setAddressEntity(AddressEntity address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "StudentEntity{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", lastName='" + lastName + '\'' +
                ", address='" + address.toString() + '\''+
                '}';
    }
}
