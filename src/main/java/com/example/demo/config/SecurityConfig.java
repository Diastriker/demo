package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration // 영어뜻은 배열
public class SecurityConfig {
	
	// SpringSecurity 의 암호는 Bcrypt 암호화된 정보를 사용한다
	// import org.springframework.security.core.userdetails.User;
	// @Bean : 스프링의 부품 - configuration 에서 주로 사용하는 에노테이션

	@Bean
	public UserDetailsService userDetailsService(
		PasswordEncoder passwordEncoder
			) {
		// 아레 builder 페턴과 동일 
//		UserDetails user = new UserDetails("user","{noop}password","USER");
		
		 UserDetails user = User.builder()
				 .username("user")
			  // .password("{noop}password")
			  // .password("$2a$12$8CPwUsguja6VEEYocTGO.O885OkCtMXgbezo3fSH6EvugsJmaimam")
			  //   위에 긴거는 password란 문자열이 인코딩된 암호임
				 .password(passwordEncoder.encode("password"))
				 .roles("USER")
				 .build();
		 
		 UserDetails admin = User.builder()
				 .username("admin")
				 .password(passwordEncoder.encode("password"))
				 .roles("USER","ADMIN")
				 .build();
		 
		 return new InMemoryUserDetailsManager(user, admin);
	}
	
	// password를 BCrypt 암호화 해주는 함수 : 필수!
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
}
