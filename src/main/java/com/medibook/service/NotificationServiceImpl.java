package com.medibook.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.medibook.dto.NotificationDTO;
import com.medibook.entity.Notification;
import com.medibook.exception.ResourceNotFoundException;
import com.medibook.repository.NotificationRepository;


@Service
public class NotificationServiceImpl implements NotificationService {

	private NotificationRepository repository;
	
	private JavaMailSender mailSender;
	
	public NotificationServiceImpl(NotificationRepository repository, JavaMailSender mailSender) {
		this.repository = repository;
		this.mailSender = mailSender;
	}
	
	@Override
	public void send(NotificationDTO dto) {
		
		Notification entity = new Notification();
        entity.setRecipientId(dto.getRecipientId());
        entity.setType(dto.getType());
        entity.setTitle(dto.getTitle());
        entity.setMessage(dto.getMessage());
        entity.setChannel(dto.getChannel());
        entity.setSentAt(LocalDateTime.now());
        entity.setIsRead(false);
        
        repository.save(entity);

        if ("EMAIL".equalsIgnoreCase(dto.getChannel())) {
            // Lookup email based on ID (temporary)
            String targetEmail = lookupEmailById(dto.getRecipientId());
            sendEmail(targetEmail, dto.getTitle(), dto.getMessage());
        } else if ("SMS".equalsIgnoreCase(dto.getChannel())) {
//            sendSMS("91" + dto.getRecipientId(), dto.getMessage());
        }
		
	}
	
	@Override
	public void sendEmail(String toEmail, String subject, String body) {
		SimpleMailMessage message = new SimpleMailMessage();
		message.setTo(toEmail);
		message.setSubject(subject);
		message.setText(body);
		mailSender.send(message);
	}
	
	@Override
	public void sendBulk(List<Integer> recipientIds, String title, String message) {
	    List<Notification> notifications = recipientIds.stream().map(id -> {
	        // create the DB record (In-App notification)
	        Notification n = new Notification();
	        n.setRecipientId(id);
	        n.setTitle(title);
	        n.setMessage(message);
	        n.setType("BULK_ADMIN"); 
	        n.setChannel("EMAIL"); // Changed to EMAIL to trigger external dispatch
	        n.setSentAt(LocalDateTime.now());
	        n.setIsRead(false);
	        
	        // trigger the actual email dispatch for this user(temporary)
	        String targetEmail = lookupEmailById(id);
	        sendEmail(targetEmail, title, message);
	        
	        return n;
	    }).collect(Collectors.toList());
	    
	    repository.saveAll(notifications);
	    System.out.println(" All emails and records are saved");
	}
	
	@Override
    public void markAsRead(int notificationId) {
        Notification notification = repository.findById(notificationId)
            .orElseThrow(() -> new RuntimeException("Notification not found with ID: " + notificationId));
        
        notification.setIsRead(true);
        repository.save(notification);
    }
	
	@Override
    public void markAllRead(int recipientId) {
        List<Notification> unreadNotifications = 
            repository.findByRecipientIdAndIsRead(recipientId, false);
        
        for (Notification notification : unreadNotifications) {
            notification.setIsRead(true);
        }
        repository.saveAll(unreadNotifications);
    }
	
	@Override
	public List<NotificationDTO> getByRecipient(int recipientId) {
	    List<Notification> notifications = repository.findByRecipientId(recipientId);
	    
	    return notifications.stream().map(notification -> {
	        NotificationDTO dto = new NotificationDTO();
	        dto.setNotificationId(notification.getNotificationId());
	        dto.setRecipientId(notification.getRecipientId());
	        dto.setType(notification.getType());
	        dto.setTitle(notification.getTitle());
	        dto.setMessage(notification.getMessage());
	        dto.setChannel(notification.getChannel());
	        dto.setRelatedId(notification.getRelatedId());
	        dto.setRelatedType(notification.getRelatedType());
	        dto.setRead(notification.getIsRead());
	        dto.setSentAt(notification.getSentAt());
	        return dto;
	    }).collect(Collectors.toList());
	}
	
	@Override
	public int getUnreadCount(int recipientId) {
	    return repository.countByRecipientIdAndIsRead(recipientId, false);
	}
	
	@Override
	public void deleteNotification(int notificationId) {
		if (repository.existsById(notificationId)) {
	        repository.deleteById(notificationId);
	    } else {
	        throw new ResourceNotFoundException("Notification not found with id: " + notificationId);
	    }
	}
	
	private String lookupEmailById(int recipientId) {
        return "user" + recipientId + "@example.com";
    }
	
	private Notification convertToEntity(NotificationDTO dto) {
		Notification entity = new Notification();
		entity.setRecipientId(dto.getRecipientId());
		entity.setType(dto.getType());
		entity.setTitle(dto.getTitle());
		entity.setMessage(dto.getMessage());
		entity.setChannel(dto.getChannel());
		entity.setRelatedId(dto.getRelatedId());
		entity.setRelatedType(dto.getRelatedType());
		return entity;
	}
}
