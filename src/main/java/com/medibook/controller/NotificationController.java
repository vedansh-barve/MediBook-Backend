package com.medibook.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.medibook.dto.NotificationDTO;
import com.medibook.service.NotificationService;

@RestController
@RequestMapping("/notification")
public class NotificationController {

	private NotificationService notifService;
	
	public NotificationController(NotificationService notifService) {
		this.notifService = notifService;
	}
	
	@PostMapping("/send")
	public ResponseEntity<Void> send(@RequestBody NotificationDTO notificationDto) {
		notifService.send(notificationDto);
		return new ResponseEntity<>(HttpStatus.OK);
	}
	
	@PostMapping("/send-bulk")
    public ResponseEntity<String> sendBulk(@RequestParam List<Integer> ids, 
    		@RequestParam String title, @RequestParam String message) {
        
        notifService.sendBulk(ids, title, message);
        return ResponseEntity.ok().body("send Bulk called");
    }
	
	@PatchMapping("/read")
    public ResponseEntity<Void> markAsRead(@RequestParam int notificationId) {
		notifService.markAsRead(notificationId);
        return ResponseEntity.status(HttpStatus.OK).build();
    }
	
	@PutMapping("/read-all")
    public ResponseEntity<Void> markAllRead(@RequestParam int recipientId) {
		notifService.markAllRead(recipientId);
        return ResponseEntity.ok().build();
    }
	
	@GetMapping("/recipient")
	public ResponseEntity<List<NotificationDTO>> getByRecipient(@RequestParam int recipientId){
		List<NotificationDTO> notifications = notifService.getByRecipient(recipientId);
       
        if (notifications.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(notifications);
	}
	
	@GetMapping("/unread-count")
    public ResponseEntity<Integer> getUnreadCount(@RequestParam int recipientId) {
        int count = notifService.getUnreadCount(recipientId);
        return ResponseEntity.ok(count);
    }
	
	@DeleteMapping("/delete")
    public ResponseEntity<Void> deleteNotification(@RequestParam int notificationId) {
        notifService.deleteNotification(notificationId);
        return ResponseEntity.noContent().build();
    }
}
