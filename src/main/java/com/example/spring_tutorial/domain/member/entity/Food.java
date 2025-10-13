package com.example.spring_tutorial.domain.member.entity;

import com.example.spring_tutorial.domain.member.enums.FoodName;
import jakarta.persistence.*;
import lombok.*;

@Entity // JPA 엔티티임을 의미
@Builder
@NoArgsConstructor(access = AccessLevel.PROTECTED) // 기본 생성자 자동 생성. 내부적으로 생성을 위해 기본 생성자를 필요로 한다. 개발자가 직접 호출하는 실수를 막기 위해 ACCESS는 PROTECTED가 권장.
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
@Table(name = "food") // DB 테이블 정의. 예약어 주의.
public class Food {

    @Id // PK 부분 의미
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 생성 전략. IDENTITY는 순차생성.
    private Long id;

    @Column(name = "name", length = 20, nullable = false) // 테이블 속성 의미
    private FoodName name;
}
