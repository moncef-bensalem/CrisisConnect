package tn.esprit.crisisconnect.localisation.document;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Document(collection = "notifications")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Notification {
    @Id
    private String id;
    private String userId;
    private String title;
    private String message;
    private Long missionId;
    private boolean read;
    private LocalDateTime createdAt;
}
