package com.example.spring_tutorial.domain.store.entity;

import com.example.spring_tutorial.domain.store.enums.*;
import com.example.spring_tutorial.global.entity.baseEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Builder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
@Table(name = "store")
public class Store extends baseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 30)
    private String name;

    @Column(nullable= false)
    private String address;

    @Column(nullable = false)
    private long location_id;

}
