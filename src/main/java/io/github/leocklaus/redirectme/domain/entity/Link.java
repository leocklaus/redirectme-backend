package io.github.leocklaus.redirectme.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Table(name = "links")
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Link {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String originalUrl;
    @Column(nullable = false)
    private String shortCode;
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
    @Setter(AccessLevel.NONE)
    private boolean isActive;
    @CreationTimestamp
    private LocalDateTime createdAt;

    public void setAtActive(){
        this.isActive = true;
    }

    public void setAsInactive(){
        this.isActive = false;
    }

}
