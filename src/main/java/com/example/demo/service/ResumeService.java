package com.example.demo.service;

import com.example.demo.model.Resume;
import com.example.demo.model.User;
import java.util.List;

public interface ResumeService {
    Resume findById(Long id);
    List<Resume> findByUser(User user);
    void save(Resume resume);
    void delete(Long id);
}

