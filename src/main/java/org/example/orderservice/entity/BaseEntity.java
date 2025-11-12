package org.example.orderservice.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.Instant;

@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
@Getter
@Setter
@NoArgsConstructor
public class BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id ;

    @CreatedDate
    @Column(updatable = false , nullable = false)
    private Instant createdAt ;

    @LastModifiedDate
    @Column( nullable = false)
    private Instant updatedAt ;

    @PrePersist
    public void onCreate(){
        this.createdAt = Instant.now() ;
        this.updatedAt = Instant.now() ;
    }

    @PreUpdate
    public void onUpdate(){
        this.updatedAt = Instant.now() ;
    }
}
