package com.reena.demo.FeedbackSystem.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.reena.demo.FeedbackSystem.Entity.Feedback;


@Repository
public interface FeedbackRepository extends JpaRepository<Feedback,Long> {

}
