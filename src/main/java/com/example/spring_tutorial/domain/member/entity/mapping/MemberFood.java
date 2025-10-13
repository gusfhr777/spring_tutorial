package com.example.spring_tutorial.domain.member.entity.mapping;

import com.example.spring_tutorial.domain.member.entity.Food;
import com.example.spring_tutorial.domain.member.entity.Member;
import jakarta.persistence.*;
import lombok.*;

@Entity // JPA 엔티티임을 의미
@Builder
@NoArgsConstructor(access = AccessLevel.PROTECTED) // 기본 생성자 자동 생성. 내부적으로 생성을 위해 기본 생성자를 필요로 한다. 개발자가 직접 호출하는 실수를 막기 위해 ACCESS는 PROTECTED가 권장.
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
@Table(name = "member_food") // DB 테이블 정의. 예약어 주의.
public class MemberFood {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY) // 1:N 관계에서 이 엔티티가 1임을 정의. 지연 로딩
    @JoinColumn(name = "member_id") // FK 의 주인 설정
    private Member member;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "food_id")
    private Food food;
}
