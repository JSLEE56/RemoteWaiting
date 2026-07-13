package com.example.demo.domain;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
public class Queue {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "waiting_id")
	private Long waitingId;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "user_id") // DB의 외래키 컬럼명
	private Customer customer;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "shop_id") // DB의 외래키 컬럼명
	private Shop shop;
	
	@Column(name = "waiting_datetime")
	private LocalDateTime waitingDatetime;
	
	@Column(name = "waiting_updated")
	private LocalDateTime waitingUpdated;
	
	private int postpone;
	
	@Column(name = "people_count")
	private int peopleCount;
	
	private int status;
	
}
