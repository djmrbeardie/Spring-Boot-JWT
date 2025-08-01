package com.example.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.binding.Course;
import com.example.repository.CourseRepository;

@Service
public class CourseServiceImpl implements CourseService{

	@Autowired
	private CourseRepository courseRepository;
	
	@Override
	public String upsert(Course course) {
		courseRepository.save(course); //upsert (insert / update based on PK)
		
		return "success";
	}

	@Override
	public Course getById(Integer cid) {
		Optional<Course> course = courseRepository.findById(cid);
		
		if(course.isPresent())
			return course.get();
		
		return null;
	}

	@Override
	public List<Course> getAllCourses() {
		return courseRepository.findAll();
	}

	@Override
	public String deleteById(Integer cid) {
		if(courseRepository.existsById(cid)) {
			courseRepository.deleteById(cid);
			return "Deleted successfully!";
		}
		else {
			return "No record found!";
		}
	}

}
