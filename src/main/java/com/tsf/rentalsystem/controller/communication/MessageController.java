package com.tsf.rentalsystem.controller.communication;

import com.tsf.rentalsystem.controller.BaseController;
import com.tsf.rentalsystem.dto.request.communication.*;
import com.tsf.rentalsystem.dto.response.communication.*;
import com.tsf.rentalsystem.repository.UserRepository;
import com.tsf.rentalsystem.service.communication.MessageService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/messages")
public class MessageController extends BaseController {

    private final MessageService messageService;

    public MessageController(UserRepository userRepository, MessageService messageService) {
        super(userRepository);
        this.messageService = messageService;
    }

    @PostMapping("/conversations")
    public ResponseEntity<ConversationResponse> createConversation(
            @AuthenticationPrincipal UserDetails ud,
            @Valid @RequestBody CreateConversationRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(messageService.createConversation(resolveUserId(ud), request));
    }

    @GetMapping("/conversations")
    public ResponseEntity<ConversationListResponse> getConversations(@AuthenticationPrincipal UserDetails ud) {
        return ResponseEntity.ok(messageService.getConversations(resolveUserId(ud)));
    }

    @GetMapping("/conversations/{id}")
    public ResponseEntity<ConversationResponse> getConversation(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails ud) {
        return ResponseEntity.ok(messageService.getConversation(id, resolveUserId(ud)));
    }

    @PostMapping
    public ResponseEntity<MessageResponse> send(
            @AuthenticationPrincipal UserDetails ud,
            @Valid @RequestBody SendMessageRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(messageService.sendMessage(resolveUserId(ud), request));
    }

    @PostMapping("/read")
    public ResponseEntity<Void> markRead(
            @AuthenticationPrincipal UserDetails ud,
            @RequestBody MarkMessageReadRequest request) {
        messageService.markAsRead(resolveUserId(ud), request);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/unread-count")
    public ResponseEntity<UnreadCountResponse> getUnreadCount(@AuthenticationPrincipal UserDetails ud) {
        return ResponseEntity.ok(messageService.getUnreadCount(resolveUserId(ud)));
    }
}
