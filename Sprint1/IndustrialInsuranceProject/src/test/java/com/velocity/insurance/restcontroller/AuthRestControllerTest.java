package com.velocity.insurance.restcontroller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;

import com.velocity.insurance.entity.Role;
import com.velocity.insurance.entity.User;
import com.velocity.insurance.entity.UserStatus;
import com.velocity.insurance.repository.AuthTokenRepository;
import com.velocity.insurance.repository.UserRepository;

@SpringBootTest
@AutoConfigureMockMvc
class AuthRestControllerTest {

	private static final String LOGIN_URL = "/api/v1/auth/login";

	@Autowired
	private MockMvc mockMvc;
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private AuthTokenRepository authTokenRepository;
	@Autowired
	private PasswordEncoder passwordEncoder;

	private User activeUser;

	@BeforeEach
	void setUp() {
		authTokenRepository.deleteAll();
		userRepository.deleteAll();
		activeUser = saveUser("jeevan@gmail.com", "Password@123", UserStatus.ACTIVE);
		saveUser("inactive@gmail.com", "Password@123", UserStatus.INACTIVE);
	}

	private User saveUser(String email, String password, UserStatus status) {
		User user = new User();
		user.setFullName("Test User");
		user.setEmail(email);
		user.setPassword(passwordEncoder.encode(password));
		user.setRole(Role.USER);
		user.setStatus(status);
		return userRepository.save(user);
	}

	private String loginJson(String email, String password) {
		return "{\"email\":\"" + email + "\",\"password\":\"" + password + "\"}";
	}

	@Test
	void login_withValidCredentials_returnsTokenAndUserId_andSavesToken() throws Exception {
		mockMvc.perform(post(LOGIN_URL).contentType(MediaType.APPLICATION_JSON)
				.content(loginJson("jeevan@gmail.com", "Password@123")))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.status").value("SUCCESS"))
				.andExpect(jsonPath("$.data.token").isNotEmpty())
				.andExpect(jsonPath("$.data.userId").value(activeUser.getId().intValue()))
				.andExpect(jsonPath("$.errorCode").doesNotExist());

		assertEquals(1, authTokenRepository.count());
	}

	@Test
	void login_twiceInQuickSuccession_givesTwoDifferentSavedTokens() throws Exception {
		for (int i = 0; i < 2; i++) {
			mockMvc.perform(post(LOGIN_URL).contentType(MediaType.APPLICATION_JSON)
					.content(loginJson("jeevan@gmail.com", "Password@123")))
					.andExpect(status().isOk());
		}
		assertEquals(2, authTokenRepository.count());
	}

	@Test
	void login_emailIsCaseInsensitive() throws Exception {
		mockMvc.perform(post(LOGIN_URL).contentType(MediaType.APPLICATION_JSON)
				.content(loginJson("JEEVAN@Gmail.com", "Password@123")))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.status").value("SUCCESS"));
	}

	@Test
	void login_withWrongPassword_returnsAuth003() throws Exception {
		mockMvc.perform(post(LOGIN_URL).contentType(MediaType.APPLICATION_JSON)
				.content(loginJson("jeevan@gmail.com", "WrongPassword")))
				.andExpect(status().isUnauthorized())
				.andExpect(jsonPath("$.status").value("ERROR"))
				.andExpect(jsonPath("$.errorCode").value("AUTH_003"))
				.andExpect(jsonPath("$.message").value("Invalid credentials"))
				.andExpect(jsonPath("$.data").doesNotExist());

		assertEquals(0, authTokenRepository.count());
	}

	@Test
	void login_withUnknownEmail_returnsAuth003() throws Exception {
		mockMvc.perform(post(LOGIN_URL).contentType(MediaType.APPLICATION_JSON)
				.content(loginJson("nobody@gmail.com", "Password@123")))
				.andExpect(status().isUnauthorized())
				.andExpect(jsonPath("$.errorCode").value("AUTH_003"))
				.andExpect(jsonPath("$.message").value("Invalid credentials"));
	}

	@Test
	void login_withInactiveUser_isRejected_andNoTokenSaved() throws Exception {
		mockMvc.perform(post(LOGIN_URL).contentType(MediaType.APPLICATION_JSON)
				.content(loginJson("inactive@gmail.com", "Password@123")))
				.andExpect(status().isForbidden())
				.andExpect(jsonPath("$.status").value("ERROR"))
				.andExpect(jsonPath("$.errorCode").value("AUTH_002"));

		assertEquals(0, authTokenRepository.count());
	}

	@Test
	void login_withBlankEmail_returnsValidationError() throws Exception {
		mockMvc.perform(post(LOGIN_URL).contentType(MediaType.APPLICATION_JSON)
				.content(loginJson("", "Password@123")))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.status").value("ERROR"))
				.andExpect(jsonPath("$.errorCode").value("AUTH_001"));
	}

	@Test
	void login_withMissingPassword_returnsValidationError() throws Exception {
		mockMvc.perform(post(LOGIN_URL).contentType(MediaType.APPLICATION_JSON)
				.content("{\"email\":\"jeevan@gmail.com\"}"))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.errorCode").value("AUTH_001"))
				.andExpect(jsonPath("$.message").value("Password is required"));
	}

	@Test
	void login_withMalformedJson_returnsValidationError() throws Exception {
		mockMvc.perform(post(LOGIN_URL).contentType(MediaType.APPLICATION_JSON).content("{ not json"))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.errorCode").value("AUTH_001"));
	}

	@Test
	void securedUrlWithoutToken_returns401Json() throws Exception {
		mockMvc.perform(post("/api/v1/anything-else").contentType(MediaType.APPLICATION_JSON).content("{}"))
				.andExpect(status().isUnauthorized())
				.andExpect(jsonPath("$.errorCode").value("AUTH_004"));
	}

}
