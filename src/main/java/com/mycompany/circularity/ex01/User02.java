package com.mycompany.circularity.ex01;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class User02 {
	
	private String username;
	
	@JsonIgnore // json으로 변환 될 때 해당 변수가 ignore 되어 출력되지 않게 해줌
	private String password;

}
