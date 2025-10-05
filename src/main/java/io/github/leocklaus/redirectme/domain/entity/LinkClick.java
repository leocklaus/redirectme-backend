package io.github.leocklaus.redirectme.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "link_clicks")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LinkClick {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "link_id")
    private Link link;
    @CreationTimestamp
    private LocalDateTime createdAt;
    private String ip;
    private String userAgent;
    private String country;
    private String city;
    private String referer;
}
