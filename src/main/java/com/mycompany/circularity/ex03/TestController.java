package com.mycompany.circularity.ex03;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ex03")
public class TestController {
	
	@Autowired
	UserRepository userRepository;
	@Autowired
	PostRepository postRepository;
	@Autowired
	CommentRepository commentRepository;
	
	// 무한루프에 빠졌음 .. 순환 참조 오류!
	// user -> post -> user -> post -> user ...
	@GetMapping("/users")
	public List<User> getUser() {
		return userRepository.findAll();
	}
	
	@GetMapping("/posts")
	public List<Post> getPost() {
		return postRepository.findAll();
	}
	
	@GetMapping("/comments")
	public List<Comment> getComment() {
		return commentRepository.findAll();
	}
	
	// DTO를 활용한 순환 참조 문제 해결
	@GetMapping("/ok")
	@Transactional(readOnly = true) // LAZY 관계 안전하게 조회하게 해줌
	public List<CommentResponseDto> getCommentOk() {
		// 엔티티의 리스트를 자바 스트링으로 변환 후 map으로 변환
		return commentRepository.findAll().stream()
				// 각 엔티티를 CommentResponseDto로 반환
				.map(CommentResponseDto::new)
				.collect(Collectors.toList());
	}
	
}
