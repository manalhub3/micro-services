package com.manal.school;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SchoolService {
    private final SchoolRespository repository;

    public School saveSchool(School school) {
        return repository.save(school);
    }

    public List<School> findAllSchools() {
        return repository.findAll();
    }

}
