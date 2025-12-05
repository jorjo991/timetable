package com.solvd.schooltimetablegenerator.persistence;

import com.solvd.schooltimetablegenerator.domain.Classroom;

import java.util.List;

public interface ClassRoomRepository {

    void insert(Classroom classroom);

    void update(Classroom classroom);

    void delete( Long id);

    Classroom selectById(Long id);

    List<Classroom> selectAll();
}
