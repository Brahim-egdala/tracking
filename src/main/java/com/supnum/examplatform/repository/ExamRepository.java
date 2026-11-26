package com.supnum.examplatform.repository;

import com.supnum.examplatform.entity.Exam;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExamRepository extends JpaRepository<Exam, String> {

    List<Exam> findAllByOrderByStartTimeDesc();
}
