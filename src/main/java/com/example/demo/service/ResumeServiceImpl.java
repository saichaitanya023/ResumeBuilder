package com.example.demo.service;

import com.example.demo.model.Resume;
import com.example.demo.model.User;
import com.example.demo.repository.ResumeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ResumeServiceImpl implements ResumeService {

    @Autowired
    private ResumeRepository resumeRepository;

    @Override
    public Resume findById(Long id) {
        Optional<Resume> optionalResume = resumeRepository.findById(id);
        return optionalResume.orElse(null);
    }

    @Override
    public List<Resume> findByUser(User user) {
        return resumeRepository.findByUser(user);
    }

    @Override
    public void save(Resume resume) {
        resumeRepository.save(resume);
    }

    @Override
    public void delete(Long id) {
        resumeRepository.deleteById(id);
    }
}
