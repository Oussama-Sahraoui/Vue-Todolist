package com.example.Todo.App;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@SpringBootApplication
@RestController
@CrossOrigin(origins = "${app.cors.allowed-origins}", allowCredentials = "true")
public class TodoAppApplication {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Autowired
	private JwtUtil jwtUtil;

	private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

	public static void main(String[] args) {
		SpringApplication.run(TodoAppApplication.class, args);
	}

	// Helper: creates the JWT, wraps it in an HttpOnly cookie, and attaches it to the response
	private ResponseEntity<Map<String, Object>> buildAuthResponse(String username) {
		String token = jwtUtil.generateToken(username);

		ResponseCookie cookie = ResponseCookie.from("jwt", token)
				.httpOnly(true)       // Blocks JS (document.cookie) from reading the token -> XSS protection
				.secure(false)        // Set to true once behind HTTPS in production
				.path("/")            // Sent on every route under this domain
				.maxAge(24 * 60 * 60) // 24 hours in seconds
				.sameSite("Lax")      // Mitigates CSRF while working on normal navigation
				.build();

		Map<String, Object> response = new HashMap<>();
		response.put("success", true);
		response.put("user_name", username);

		return ResponseEntity.ok()
				.header(HttpHeaders.SET_COOKIE, cookie.toString())
				.body(response);
	}

	private String getUsernameFromCookie(String token) {
		if (token == null || token.isEmpty()) {
			return null;
		}
		try {
			return jwtUtil.extractUsername(token);
		} catch (Exception e) {
			return null;
		}
	}

	@PostMapping("/api/signup")
	public ResponseEntity<Map<String, Object>> signUp(@RequestBody Map<String, String> body) {
		Map<String, Object> response = new HashMap<>();
		String username = body.get("user_name");

		try {
			jdbcTemplate.update(
					"INSERT INTO users (user_name, password) VALUES (?, ?)",
					username,
					encoder.encode(body.get("password"))
			);
			// OpenGauss insert succeeded -> issue JWT cookie!
			return buildAuthResponse(username);

		} catch (DuplicateKeyException e) {
			response.put("success", false);
			response.put("message", "Username already exists");
			return ResponseEntity.status(HttpStatus.CONFLICT).body(response);

		} catch (Exception e) {
			response.put("success", false);
			response.put("message", "Database error: " + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
		}
	}

	@PostMapping("/api/signin")
	public ResponseEntity<Map<String, Object>> signIn(@RequestBody Map<String, String> body) {
		String username = body.get("user_name");
		List<Map<String, Object>> users = jdbcTemplate.queryForList(
				"SELECT * FROM users WHERE user_name = ?",
				username
		);

		if (!users.isEmpty()) {
			String storedHash = (String) users.get(0).get("password");
			if (encoder.matches(body.get("password"), storedHash)) {
				// Password matched -> issue JWT cookie!
				return buildAuthResponse(username);
			}
		}

		Map<String, Object> response = new HashMap<>();
		response.put("success", false);
		response.put("message", "Invalid username or password");
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
	}
}
