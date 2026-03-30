package com.whatsapp_chatbot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.whatsapp_chatbot.model.MessageRequest;
import com.whatsapp_chatbot.model.MessageResponse;
import com.whatsapp_chatbot.service.ChatService;

@RestController
public class Web_Controller {

	@Autowired
	private ChatService chatService;
	
	@PostMapping("/web")
	public MessageResponse receiveMessage(@RequestBody MessageRequest request) {
		System.out.println("Received : " + request.getMessage());
		String reply = chatService.getReply(request.getMessage());
		
		return new MessageResponse(reply);
	}
	
}
