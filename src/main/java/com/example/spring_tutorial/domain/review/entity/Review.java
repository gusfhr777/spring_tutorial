package com.example.spring_tutorial.domain.review.entity;

import com.example.spring_tutorial.global.entity.baseEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Builder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
@Table(name = "review")
public class Review extends baseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;


    @Column(nullable = false, length = 250)
    private String content;

    @Column(nullable = false)
    private float star;

    @Column(nullable = false)
    private long storeId;

    @Column(nullable = false)
    private long memberId;

}
