package com.mycompany.circularity.ex02;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ex02")
public class UserPostController {
	

	// 무한루프에 빠짐 ..
	@GetMapping("/user01")
	public Post01 user01() {
		User01 user01 = new User01();
		user01.setUsername("tiger");
		user01.setPassword("12345");
		Post01 post01 = new Post01();
		post01.setTitle("제목입니다");
		post01.setContent("내용");
		post01.setUser(user01);
		return post01;
	}
}
