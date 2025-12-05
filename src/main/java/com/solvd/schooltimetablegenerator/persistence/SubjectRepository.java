package com.solvd.schooltimetablegenerator.persistence;

import com.solvd.schooltimetablegenerator.domain.Classroom;
import com.solvd.schooltimetablegenerator.domain.Subject;

import java.util.List;

public interface SubjectRepository {

    void insert(Subject subject);

    void update(Subject subject);

    void delete( Long id);

    Subject selectById(Long id);

    List<Subject> selectAll();
}
