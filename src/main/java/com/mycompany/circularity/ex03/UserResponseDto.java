package com.mycompany.circularity.ex03;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
// JSON 반환용 Response Dto
public class UserResponseDto {
	
	private Long id;
	
	private String username;

	// Entity의 값을 Dto로 변환 해주는 생성자로 만들기
	public UserResponseDto(User user) {
		this.id = user.getId();
		this.username = user.getUsername();
	}
	
	
	

}
