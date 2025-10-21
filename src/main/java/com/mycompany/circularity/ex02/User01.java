package com.mycompany.circularity.ex02;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class User01 {
	
	private String username;
	private String password;
	
	// 유저:게시글 = 1:n
	private List<Post01> post01list;

}
