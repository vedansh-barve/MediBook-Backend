package com.medibook.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NotificationDTO {
	private Integer notificationId;    // Primary key for updates/deletes
    private int recipientId;       // Patient, Provider, or Admin ID
    private String type;           // BOOKING, REMINDER, CANCELLATION, etc.
    private String title;
    private String message;
    private String channel;        // APP, EMAIL, or SMS
    private int relatedId;         // e.g., AppointmentId or RecordId
    private String relatedType;    // e.g., "APPOINTMENT"
    private boolean isRead;        // To track unread badge count
    private LocalDateTime sentAt;
}
