package com.atul.entity;

import org.springframework.web.multipart.MultipartFile;

public class UserDTO {

    private String uName;
    private String email;
    private Long contact;
    private String password;
    private MultipartFile photo;

    public String getuName() {
        return uName;
    }

    public void setuName(String uName) {
        this.uName = uName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getContact() {
        return contact;
    }

    public void setContact(Long contact) {
        this.contact = contact;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public MultipartFile getPhoto() {
        return photo;
    }

    public void setPhoto(MultipartFile photo) {
        this.photo = photo;
    }

    @Override
    public String toString() {
        return "UserDTO [uName=" + uName + ", email=" + email + ", contact=" + contact + ", password=" + password
                + ", photo=" + photo + "]";
    }

}
