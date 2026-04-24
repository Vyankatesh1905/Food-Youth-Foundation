package com.food.foodfoundation.controller;

import com.food.foodfoundation.service.SocketService;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.stereotype.Controller;

@Controller
public class SocketController {
    private final SocketService socketService;

    public SocketController(SocketService socketService) {
        this.socketService = socketService;
    }

    @MessageMapping("/donation")
    public void donationMessage(String message) {
        socketService.broadcastDonation(message);
    }
}
