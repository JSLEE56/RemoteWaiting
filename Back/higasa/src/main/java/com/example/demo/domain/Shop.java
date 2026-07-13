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
public class Shop {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "shop_id")
	private Long shopId;
	
	@Column(name = "shop_login_id")
	private String shopLoginId;
	
	@Column(name = "shop_pwd")
	private String shopPwd;
	
	@Column(name = "shop_name")
	private String shopName;
	
	@Column(name = "shop_tel")
	private String shopTel;
	
	@Column(name = "shop_join_date")
	private LocalDateTime shopJoinDate;
	
	private int seats;
	
	@Column(name = "avg_serve_time")
	private int avgServeTime;
	
	@Column(name = "is_available")
	private int isAvailable;
	
	@Column(name = "postal_code")
	private String postalCode;
	
	private String prefectures;
	
	@Column(name = "city_ward")
	private String cityWard;
	
	@Column(name = "block_number")
	private String blockNumber;
	
	@Column(name = "address_detail")
	private String addressDetail;
	
	@Column(name = "full_address")
	private String fullAddress;

}
