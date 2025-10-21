package com.mycompany.circularity.ex01;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class User05 {

	@JsonProperty("아이디") // JSON으로 변환될 때 해당 필드의 이름을 변경
	private String username;
	
	private String password;

}
