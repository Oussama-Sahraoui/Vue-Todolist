package com.example.Todo.App;



import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
// on sign up:
//String hashedPassword = encoder.encode(rawPassword);
// on sing in:
//boolean isMatch = encoder.matches(rawPassword, storedHashFromDb);

@SpringBootApplication
@RestController
@CrossOrigin(origins = "${app.cors.allowed-origins}")
public class TodoAppApplication {
	@Autowired
	private JdbcTemplate jdbcTemplate;


	private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
	public static void main(String[] args) {
		SpringApplication.run(TodoAppApplication.class, args);
	}



	@PostMapping("/api/signup")
	public Map<String, Object> signUp(@RequestBody Map<String, String> body) {
		jdbcTemplate.update(
				"INSERT INTO users (user_name, password) VALUES (?, ?)",
				body.get("user_name"),
				encoder.encode(body.get("password"))
		);

		Map<String, Object> response = new HashMap<>();
		response.put("success", true);
		return response;
	}
	@PostMapping("api/signin")
	public Map<String, Object> signIn(@RequestBody Map<String,String> body){
		List<Map<String, Object>> users  = jdbcTemplate.queryForList(
		 "SELECT * FROM users WHERE user_name = ?",
				body.get("user_name")
		);
		Map<String, Object> response = new HashMap<>();
		if (!users.isEmpty()) {
			String storedHash = (String) users.get(0).get("password");
			if(encoder.matches(body.get("password"), storedHash)){
				response.put("success", true);
				response.put("user_name", body.get("user_name"));
			}else{
			response.put("success", false);
			response.put("message", "Invalid username or password");}
		} else {
			response.put("success", false);
			response.put("message", "Invalid username or password");
		}
		return response;
	}

}
