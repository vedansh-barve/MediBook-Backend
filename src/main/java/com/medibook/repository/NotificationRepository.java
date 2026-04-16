package com.medibook.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.medibook.entity.Notification;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Integer> {

	List<Notification> findByRecipientId(int recipientId);
	
	List<Notification> findByRecipientIdAndIsRead(int recipientId, boolean isRead);
	
	int countByRecipientIdAndIsRead(int recipientId, boolean isRead);
	
	List<Notification> findByType(String type);
	
	List<Notification> findByRelatedId(int relatedId);
	
	void deleteByNotificationId(int notificationId);
}
