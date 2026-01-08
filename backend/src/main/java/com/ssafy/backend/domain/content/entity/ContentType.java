package com.ssafy.backend.domain.content.entity;

import com.ssafy.backend.global.entity.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@Entity
@Table(name = "content_type")
public class ContentType extends BaseEntity {
    @Id
    private Long id;
    private String name;
}