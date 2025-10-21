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
public class CommentResponseDto {
	
	private Long id;
	private String content;
	private UserResponseDto user;
	private PostResponseDto post;
	
	// Entity의 값을 Dto로 변환 해주는 생성자로 만들기
	public CommentResponseDto(Comment comment) {
		this.id = comment.getId();
		this.content = comment.getContent();
		this.user = new UserResponseDto(comment.getUser());
		this.post = new PostResponseDto(comment.getPost());
	}
	
	
	

}
