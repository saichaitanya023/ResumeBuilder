package com.example.demo.model;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

//    @Column(nullable = false)
    private String username;

//    @Column(nullable = false)
    private String password;
//    @Column(unique=true,nullable = false)
    private String email;
    
//    @Column
    private String provider; // "LOCAL" or "GOOGLE"

    // One user can have multiple resumes
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Resume> resumes;

    // Getters and Setters
    public Long getId() { 
    	return id;
    }
    public void setId(Long id) {
    	this.id = id;
    	}

    public String getUsername() { 
    	return username; 
    	}
    public void setUsername(String username) {
    	this.username = username;
    	}

    public String getPassword() { 
    	return password; 
    	}
    
    public String getEmail() {
    	return email;
    }
    public void setEmail(String email) {
    	this.email=email;
    }
    public void setPassword(String password) {
    	this.password = password; 
    	}

    public List<Resume> getResumes() { return resumes; }
    public void setResumes(List<Resume> resumes) { this.resumes = resumes; }
    public String getProvider() {
        return provider;
    }

    public void setProvider(String provider) {
        this.provider = provider;
    }

}
