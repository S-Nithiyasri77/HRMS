package com;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.bind.annotation.CrossOrigin;

//@Configuration
//@EnableWebSecurity
//public class MyConfiguration extends WebSecurityConfigurerAdapter {
//
//	protected void configure(AuthenticationManagerBuilder a)throws Exception{//Admin@1234,HrManager@12345,Employee@9876
//		a.inMemoryAuthentication().passwordEncoder(pass()).withUser("Admin").password("$2a$12$YCeYJk1eWgw9nL1nkZ0EdeyheiLd2q2c8eHvTDNq803ljJ3vUuNRK")
//		.roles("ADMIN").and().withUser("HRManager").password("$2a$12$e0HCLLTCgaLvzGrcvpGX0O2GtisMIcJI3HiQpAszBY7yh6dPstuFm")
//		.roles("HR").and().withUser("Employee").password("$2a$12$0EMOIJMHo.23CT.V1CfL4u2igYk3ZXxFq7/60rIEl0SsIKmX8MiYi")
//		.roles("EMPLOYEE");
//	}
//	@Bean
//	public PasswordEncoder pass() {
//		return new BCryptPasswordEncoder(12);
//	}
//	protected void configure(HttpSecurity http)throws Exception{
//		http.authorizeRequests().antMatchers("/api/dept/postDept").hasRole("HR");
//		http.authorizeRequests().antMatchers("/api/dept/postAllDept").hasRole("HR");
//		http.authorizeRequests().antMatchers("/api/dept/getAll").hasAnyRole("HR","ADMIN");
//		http.authorizeRequests().antMatchers("/api/employee/postAllEmp").hasAnyRole("HR","ADMIN");
//		http.authorizeRequests().antMatchers("/api/employee/getAll").hasAnyRole("HR","ADMIN","EMPLOYEE");
//		http.authorizeRequests().antMatchers("/api/employee/getAllById/**").permitAll().and().formLogin();
//		
//	}
//
//}

@Configuration
@EnableWebSecurity
@CrossOrigin(origins = "http://localhost:4200")
public class MyConfiguration{
	
	@Bean
	public PasswordEncoder pass() {
		return new BCryptPasswordEncoder(12);
	}
	
	@Bean
	public InMemoryUserDetailsManager user() {
		
		UserDetails admin=User.withUsername("Admin").password(pass().encode("Admin@1234")).roles("ADMIN").build();
		UserDetails hr=User.withUsername("Hr").password(pass().encode("HrManager@321")).roles("HR").build();
		UserDetails employee=User.withUsername("Employee").password(pass().encode("Employee@987")).roles("EMPLOYEE").build();
		
		return new InMemoryUserDetailsManager(admin,hr,employee);
	}
	
	@Bean
	public SecurityFilterChain security(HttpSecurity http)throws Exception{
		
		http.csrf(csrf->csrf.disable()).authorizeHttpRequests(
				auth->auth
				.antMatchers("/api/dept/**").hasAnyRole("HR","ADMIN")
				.antMatchers("/api/dept/deleteById/**").hasAnyRole("HR")
				
				.antMatchers("/api/employee/postEmp").hasAnyRole("HR","ADMIN")
				.antMatchers("/api/employee/postAllEmp").hasRole("HR")
				.antMatchers("/api/employee/**").permitAll()
				.antMatchers("/api/employee/deleteById/**").hasRole("HR")
				
				.antMatchers("/api/leave/apply/*").permitAll()
				
				.antMatchers("/api/attendance/checkIn/**").permitAll()
				.antMatchers("/api/attendance/checkOut/**").permitAll()
				.antMatchers("/api/attendance/getAll").permitAll()
				
				
				 .anyRequest()
	                .authenticated()
				)
		.httpBasic(Customizer.withDefaults());

        return http.build();
	}
}
