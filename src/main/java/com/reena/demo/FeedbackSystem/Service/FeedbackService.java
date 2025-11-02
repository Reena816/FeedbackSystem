package com.reena.demo.FeedbackSystem.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.reena.demo.FeedbackSystem.Entity.Feedback;
import com.reena.demo.FeedbackSystem.Repository.FeedbackRepository;

@Service
public class FeedbackService {
	@Autowired
	 private FeedbackRepository repo;
	public Feedback addFeedback(Feedback feedback) {
		return (Feedback) repo.save(feedback);
		
	}
	public List<Feedback> getallrecords(){
		return repo.findAll();
	}
	
    public String deletefeedback(long id) {
    	repo.deleteById(id);
    	return"feedback message has deleted";
    }
}
