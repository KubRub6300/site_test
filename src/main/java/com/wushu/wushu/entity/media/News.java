package com.wushu.wushu.entity.media;

import com.wushu.wushu.entity.common.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;

@Entity
@Table(schema = "media", name = "news")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class News {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 255)
    private String title;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;

    @Column(columnDefinition = "TEXT")
    private String imageUrl;

    @ManyToOne
    @JoinColumn(name = "id_user")
    private User user;

    private boolean published = false;

    @Column(nullable = false, insertable = false, updatable = false)
    private OffsetDateTime publishedAt;

    @Column(nullable = false, insertable = false, updatable = false)
    private OffsetDateTime createdAt;

    @Column(nullable = false, insertable = false, updatable = false)
    private OffsetDateTime updatedAt;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof News news)) return false;
        return id != null && id.equals(news.getId());
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}