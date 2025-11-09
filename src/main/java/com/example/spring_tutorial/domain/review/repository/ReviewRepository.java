package com.example.spring_tutorial.domain.review.repository;

import com.example.spring_tutorial.domain.review.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReviewRepository extends JpaRepository<Review, Long> {

}
