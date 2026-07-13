package com.example.demo.domain;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED) // 외부 직접 생성 방지
@AllArgsConstructor
@Builder
public class Customer {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "user_id")
	private Long userId;
	
	@Column(name = "user_login_id")
	private String userLoginId;
	
	@Column(name = "user_pwd")
	private String userPwd;
	
	@Column(name = "user_name")
	private String userName;
	
	@Column(name = "user_phone")
	private String userPhone;
	
	@Column(name = "user_join_date")
	private LocalDateTime userJoinDate;
	
	private int status;
	
}
