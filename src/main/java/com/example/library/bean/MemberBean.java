package com.example.library.bean;

import com.example.library.dao.MemberDAO;
import com.example.library.entity.Member;

import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.RequestScoped;
import javax.faces.context.FacesContext;

@ManagedBean(name = "memberBean")
@RequestScoped
public class MemberBean {
    private String name;
    private String email;
    private String phone;

    public String addMember() {
        Member member = new Member(name, email, phone);
        new MemberDAO().save(member);
        
        FacesContext.getCurrentInstance().addMessage(null, 
            new FacesMessage(FacesMessage.SEVERITY_INFO, 
                "Success!", 
                "Member '" + name + "' added successfully!"));
        
        
        name = "";
        email = "";
        phone = "";
        
        return null; 
    }

    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}