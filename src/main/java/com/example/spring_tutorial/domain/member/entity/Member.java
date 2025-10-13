package com.example.spring_tutorial.domain.member.entity;

import com.example.spring_tutorial.domain.member.enums.*;
import com.example.spring_tutorial.global.baseEntity;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.Date;

@Entity // JPA 엔티티임을 의미
@Builder
@NoArgsConstructor(access = AccessLevel.PROTECTED) // 기본 생성자 자동 생성. 내부적으로 생성을 위해 기본 생성자를 필요로 한다. 개발자가 직접 호출하는 실수를 막기 위해 ACCESS는 PROTECTED가 권장.
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
@Table(name = "member") // DB 테이블 정의. 예약어 주의.
public class Member extends baseEntity {

    @Id // PK 부분 의미
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 생성 전략. IDENTITY는 순차생성.
    private Long id;

    @Column(name = "name", length = 20, nullable = false) // 테이블 속성 의미
    private String name;

    @Column(name = "nickname", length = 20, nullable = false)
    private String nickname;

    @Column(name = "phone_num", length = 20, nullable = false)
    private String phoneNum;

    @Column(name = "email", length = 30, nullable = false)
    private String email;

    @Column(name = "gender", nullable = false)
    @Enumerated(EnumType.STRING) // ENUM 사용 명시화
    @Builder.Default // 초기값을 지정할 때 사용한다. 요청으로 성별을 안 받는 경우, 자동으로 NONE 할당.
    private Gender gender = Gender.NONE;

    @Column(name = "login_type", nullable = false)
    @Enumerated(EnumType.STRING)
    private LoginType loginType;


    @Column(name = "is_active", nullable = false)
    private boolean isActive;

    @Column(name = "inactive_date", nullable = false)
    private Date inactiveDate;

    @Column(name = "point", nullable = false)
    private int point;

    @Column(name = "birth_date", nullable = false)
    private Date birthDate;

    @Column(name = "address", length = 50, nullable = false)
    private String address;


}
