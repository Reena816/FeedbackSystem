package com.reena.demo.FeedbackSystem.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.reena.demo.FeedbackSystem.Entity.Feedback;
import com.reena.demo.FeedbackSystem.Service.FeedbackService;

@RestController
@RequestMapping("/feedbacks")
public class FeedbackController {
	@Autowired
	private FeedbackService serve;
	@PostMapping ("/add")
	public Feedback addFeedback(@RequestBody Feedback feedback) {
		return serve.addFeedback(feedback);
	}
	@GetMapping("/getall")
	public List<Feedback> getallrecords(){
		return serve.getallrecords();
	}
	@DeleteMapping("delete/{id}")
	public void deletefeedback(@PathVariable long id) {
		serve.deletefeedback(id);
	}
	

}
