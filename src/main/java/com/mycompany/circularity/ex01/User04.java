package com.mycompany.circularity.ex01;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL) // JSON으로 변환될 때 null값을 가진 필드는 제외하고 반환해서 처리
public class User04 {
	
	private String username;
	private String password;

}
