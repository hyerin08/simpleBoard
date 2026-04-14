package com.example.board.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

// 시간 관련 클래스
@Getter
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)  // 저장, 업데이트 감지
public abstract class BaseTimeEntity {
    @CreatedDate
    @Column(updatable = false)
    private  LocalDateTime createdAt;

    @LastModifiedDate
    private LocalDateTime updatedAt;
}
