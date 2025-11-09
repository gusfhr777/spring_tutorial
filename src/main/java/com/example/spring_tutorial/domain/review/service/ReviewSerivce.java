package com.example.spring_tutorial.domain.review.service;

import com.example.spring_tutorial.domain.member.entity.Member;
import com.example.spring_tutorial.domain.member.repository.MemberRepository;
import com.example.spring_tutorial.domain.review.dto.ReviewRequestDto;
import com.example.spring_tutorial.domain.review.entity.Review;
import com.example.spring_tutorial.domain.review.repository.ReviewRepository;
import com.example.spring_tutorial.domain.store.entity.Store;
import com.example.spring_tutorial.domain.store.repository.StoreRepository;
import org.springframework.stereotype.Service;
import lombok.*;

@Service
@RequiredArgsConstructor
public class ReviewSerivce {
    private final ReviewRepository reviewRepository;
    private final MemberRepository memberRepository;
    private final StoreRepository storeRepository;

    public void createReview(ReviewRequestDto request) {
        Member member = memberRepository.findById(request.getMemberId())
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 회원."));

        Store store = storeRepository.findById(request.getStoreId())
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 가게"));

        Review review = Review.builder()
                .content(request.getContent())
                .star(request.getStar())
                .memberId(member.getId())
                .storeId(store.getId())
                .build();

        reviewRepository.save(review);
    }
}
