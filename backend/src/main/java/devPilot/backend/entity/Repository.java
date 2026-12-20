package devPilot.backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.UUID;


@Entity
@Table(name = "Repositories", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"user_id","github_repo_id"})
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Repository {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(nullable = false, updatable = false)
    private UUID id;

    @Column(name = "user_id", nullable = false)
    private UUID userId;

    @Column(name = "github_repo_id", nullable = false)
    private Long githubRepoId;

    @Column(name = "github_repo_name", nullable = false)
    private String githubRepoName;

    @Column(name = "owner_name", nullable = false)
    private String ownerName;

    @Column(name = "is_private", nullable = false)
    private boolean isPrivate;

    @Column(name = "default_branch", nullable = false)
    private String defaultBranch;

    @Column
    private String language;

    @Column(name = "html_url",length=500, nullable = false)
    private String htmlUrl;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "indexing_status", nullable = false)
    @Builder.Default
    private IndexStatus indexingStatus = IndexStatus.PENDING;

    @Column(name = "indexed_at")
    private Instant indexedAt;

    @Column(name = "chunks_count", nullable = false)
    @Builder.Default
    private int chunksCount = 0;

    @Column(name = "total_files_count", nullable = false)
    private int totalfilesCount = 0;

    @Column(name = "total_processed_files_count", nullable = false)
    private int totalProcessedFilesCount = 0;

    @Column(name = "error_message", columnDefinition = "TEXT")
    private String errorMessage;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    @PrePersist
    void onCreated() {
        Instant now = Instant.now();
        if (createdAt == null) {
            createdAt = now;
        }
        updatedAt = now;
        if (indexingStatus == null) {
            indexingStatus = IndexStatus.PENDING;
        }
    }

    @PreUpdate
    void onUpdated() {
        updatedAt = Instant.now();
    }
}