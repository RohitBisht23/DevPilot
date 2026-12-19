package devPilot.backend.entity;


import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Users")
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "github_Id", unique = true, nullable = false)
    private Long githubId;

    @Column(name = "github_name", nullable = false, length = 100)
    private String githubUserName;

    @Column(name = "display_name", nullable = false, length = 100)
    private String displayName;

    @Column(name = "avatar_URL", length = 600)
    private String avatarURL;

    @Column(name = "access_Token", nullable = false, columnDefinition = "TEXT")
    private String accessToken; //to access the user github and its repo

    @Column(name = "token_Scope",  length = 500)
    private String tokenScopes; //what is the scope of this token consist

    @Column(name = "created_At", nullable = false, updatable = false)
    private Instant createdAt;

    @PrePersist
    void onCreated() {
        if(createdAt == null) {
            createdAt = Instant.now();
        }
    }
}
