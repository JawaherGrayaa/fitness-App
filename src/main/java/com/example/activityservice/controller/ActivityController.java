package com.example.activityservice.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.activityservice.dto.ActivityRequest;
import com.example.activityservice.dto.ActivityResponse;
import com.example.activityservice.service.ActivityService;

import lombok.AllArgsConstructor;


@RestController
@AllArgsConstructor
@RequestMapping("/api/activity")
public class ActivityController {
	private ActivityService activityservice;

   @PostMapping
   public ResponseEntity<ActivityResponse> trackActivity(@RequestBody ActivityRequest request){
	   return ResponseEntity.ok(activityservice.trackActivity(request));
	   
   }
   @GetMapping
   public ResponseEntity<List<ActivityResponse>> getUserActivities(@RequestHeader("X-User-ID") String userId){
	   return ResponseEntity.ok(activityservice.getUserActivities(userId));
	   
   }
   @GetMapping("/{activityId}")
   public ResponseEntity<ActivityResponse> getActivityById(@PathVariable("activityId") String ActivityId){
	   return ResponseEntity.ok(activityservice.getActivityById(ActivityId));
	   
   }
	

}
