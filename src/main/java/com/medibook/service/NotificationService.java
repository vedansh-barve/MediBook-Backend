package com.medibook.service;

import java.util.List;

import com.medibook.dto.NotificationDTO;

public interface NotificationService {

	void send(NotificationDTO notification);
	
	void sendBulk(List<Integer> recipientIds, String title, String message);
//	
	void markAsRead(int notificationId);
//	
	void markAllRead(int recipientId);
//	
	List<NotificationDTO> getByRecipient(int recipientId);
//	
	int getUnreadCount(int recipientId);
//	
	void deleteNotification(int notificationId);
//	
	void sendEmail(String toEmail, String subject, String body);
//	
//	void sendSMS(String, String);
	
}
