package com.mycompany.circularity.ex03;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
//JSON 반환용 Response Dto
public class PostResponseDto {
	
	private Long id;
	
	private String title;
	
	private String content;
	
	// Entity의 값을 Dto로 변환 해주는 생성자로 만들기
	public PostResponseDto(Post post) {
		this.id = post.getId();
		this.title = post.getTitle();
		this.content = post.getContent();
	}
	

}
