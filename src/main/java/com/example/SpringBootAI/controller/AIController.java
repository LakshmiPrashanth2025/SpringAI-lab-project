package com.example.SpringBootAI.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.SpringBootAI.service.AudioService;
import com.example.SpringBootAI.service.ChatService;
import com.example.SpringBootAI.service.ImageService;

@RestController
public class AIController {
	 
	@Autowired
	private ChatService chatService;
	
	@Autowired
	private AudioService audioService;
	
	@Autowired
	private ImageService imageService;
	
	
	@GetMapping("/ask")
	public String askAI(@RequestParam String prompt) {
		System.out.println("In ask");
		return chatService.askAI(prompt);
	}
	
	@GetMapping("/toSpeech")
	public String textToSpeech(@RequestParam String prompt) {
		return audioService.convertTextToSpeech(prompt);
	}
	
	
	@GetMapping("/toImage")
	public String textToImage(@RequestParam String prompt) {
		return imageService.generateImage(prompt);
	}
	
	@GetMapping("/hello")
	public String hello(@RequestParam String prompt) {
		return "Hello from cloud platform";
	}
	
	
	

}
