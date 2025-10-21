package com.mycompany.circularity.ex01;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.annotation.JsonProperty;

@RestController
@RequestMapping("/ex01")
public class UserController {
	
	// 기본
	@GetMapping("/user01")
	public User01 user01() {
		User01 user01 = new User01();
		user01.setUsername("tiger");
		user01.setPassword("12345");
		return user01;
	}

	// @JsonIgnore 적용
	@GetMapping("/user02")
	public User02 user02() {
		User02 user02 = new User02();
		user02.setUsername("doglover");
		user02.setPassword("12345");
		return user02;
	}
	
	// @JsonIgnoreProperties 적용
	@GetMapping("/user03")
	public User03 user03() {
		User03 user03 = new User03();
		user03.setUsername("catlover3");
		user03.setPassword("98765");
		user03.setEmail("333@aaa.com");
		return user03;
	}
	
	// @JsonInclude(JsonInclude.Include.NON_NULL) 적용
	@GetMapping("/user04")
	public User04 user04() {
		User04 user04 = new User04();
		user04.setUsername("foodlover");
		// user04.setPassword("12345");
		return user04;
	}
	
	// @JsonProperty 적용
	@GetMapping("/user05")
	public User05 user05() {
		User05 user05 = new User05();
		user05.setUsername("helloworld");
		user05.setPassword("112233");
		return user05;
	}
}
