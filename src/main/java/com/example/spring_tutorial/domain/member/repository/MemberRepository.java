package com.example.spring_tutorial.domain.member.repository;

import com.example.spring_tutorial.domain.member.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface MemberRepository extends JpaRepository<Member, Long> {
//
//    List<Member> findByNameAndDeleteAtIsNull(String name);
//


    @Query("select m from Member m where m.id = :memberId")
    Optional<Member> findById(@Param("memberId") Long memberId);
}
