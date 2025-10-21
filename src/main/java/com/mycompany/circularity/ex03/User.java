package com.mycompany.circularity.ex03;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String username;
	
	private String password;
	
	// 유저:게시글=1:n
	// mappedBy : 두 객체중 하나의 객체만 테이블을 관리할 수 있도록 정하는 것 (현재 필드 posts 의 주인이 user임을 명시)
	// cascade : 주인인 user 변경(저장, 삭제 ..)되면 현재 필드 (posts)도 함께 변경되게 해주는 옵션 
	@OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	//@JsonManagedReference // 2. Managed 쓴 곳이 관리한다고 생각하면 됨 (단방향으로 만들어주기)
	//@JsonIgnore
	private List<Post> posts = new ArrayList<>();
	
	// 유저:댓글=1:n
	@OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	//@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
	//@JsonIgnore
	//@JsonBackReference
	private List<Comment> comments = new ArrayList<>();

}
