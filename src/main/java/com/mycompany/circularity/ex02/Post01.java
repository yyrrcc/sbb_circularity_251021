package com.mycompany.circularity.ex02;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Post01 {
	
	private String title;
	private String content;
	
	// 게시글:유저=n:1
	private User01 user;

}
