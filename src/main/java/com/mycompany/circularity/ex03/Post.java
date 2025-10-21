package com.mycompany.circularity.ex03;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Post {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String title;
	
	private String content;
	
	// 게시글:유저=n:1
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "user_id") // 이건 외래키 FK인데 사용자 지정 가능, 기본적으로 자동으로 만들어줌
	//@JsonIgnore // 1. 아예 배제 시키기
	//@JsonBackReference // 2. Managed 쓴 곳이 관리한다고 생각하면 됨 (단방향으로 만들어주기) Back은 무시 됨
	private User user;
	
	@OneToMany(mappedBy = "post", cascade = CascadeType.ALL)
	//@JsonBackReference
	private List<Comment> comments = new ArrayList<>();

}
