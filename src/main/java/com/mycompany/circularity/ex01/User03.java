package com.mycompany.circularity.ex01;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonIgnoreProperties({"username", "password"}) // ignore 원하는 필드명을 추가해서 적용
public class User03 {
	
	private String username;
	private String password;
	private String email;

}
