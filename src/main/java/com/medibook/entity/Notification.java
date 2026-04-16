package com.medibook.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "notifications")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Notification {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer notificationId;
	
	@Column(nullable = false)
	private int recipientId;
	
	// Requirement 4.7: Types like BOOKING, REMINDER, CANCELLATION, etc.
    @Column(nullable = false)
	private String type;
	
    @Column(nullable = false)
	private String title;
		
    @Column(columnDefinition = "TEXT")
	private String message;
	
	private String channel;
	
	private int relatedId;
	
	private String relatedType;
	
	@Column(name = "is_read")
	private Boolean isRead;
	
	LocalDateTime sentAt;
	
	
}
