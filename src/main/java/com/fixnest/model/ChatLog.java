package com.fixnest.model;
import jakarta.persistence.*; import lombok.*; import java.time.LocalDateTime;
/** One row per chatbot exchange: what the visitor asked and what the bot answered. */
@Entity @Table(name="chat_logs") @Getter @Setter @NoArgsConstructor
public class ChatLog {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @Column(length=64) private String sessionId;      // one browser = one chat session
  private Long customerId;                          // filled only when the visitor is logged in
  @Column(nullable=false, length=1000) private String userMessage;
  @Column(nullable=false, length=1000) private String botReply;
  @Column(length=200) private String actions;       // buttons the bot offered, e.g. AGENT,CALLBACK
  private LocalDateTime createdAt = LocalDateTime.now();
}
