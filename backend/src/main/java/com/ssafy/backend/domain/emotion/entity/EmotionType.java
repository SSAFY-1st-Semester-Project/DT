package com.ssafy.backend.domain.emotion.entity;

import com.ssafy.backend.global.entity.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@Entity
@Table(name = "emotion_type")
public class EmotionType extends BaseEntity {
    @Id
    private Long id;
    private String name;
}
