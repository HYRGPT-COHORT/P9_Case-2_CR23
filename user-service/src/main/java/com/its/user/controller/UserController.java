package com.its.user.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.its.user.dto.ApiResponse;
import com.its.user.dto.IssueDTO;
import com.its.user.dto.LoginRequestDTO;
import com.its.user.dto.LoginResponseDTO;
import com.its.user.dto.UserDTO;
import com.its.user.exception.UnauthorizedAccessException;
import com.its.user.exception.UserAlreadyExistsException;
import com.its.user.exception.UserNotFoundException;
import com.its.user.service.UserService;

import jakarta.validation.Valid;

@RestController
@Validated
@RequestMapping("/v1/users")
public class UserController {
	private UserService userService;

	public UserController(UserService userService) {
		this.userService = userService;
	}

	/**
	 *  1. Retrieve a list of all users.
	 * @return List of Users
	 */
	@GetMapping
	public ResponseEntity<List<UserDTO>> retrieveAllUsers() {
		return ResponseEntity.ok(userService.retrieveAllUsers());
	}
	
	/**
	 * 2.Create a new user.
	 * @param userDTO
	 * @return User
	 * @throws UserAlreadyExistsException
	 */
	@PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<ApiResponse<UserDTO>> createUser(@Valid @RequestBody UserDTO userDTO)
	        throws UserAlreadyExistsException {
		UserDTO createdUser=userService.createUser(userDTO);
		ApiResponse<UserDTO> response=new ApiResponse<>("Your account created successfully",createdUser);
	    return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	
	
	/**
	 * 3. Authenticate a user and log them in.
	 * @param loginRequestDTO
	 * @throws UnauthorizedAccessException
	 * @throws UserNotFoundException
	 */
	@PostMapping("/login")
	public ResponseEntity<LoginResponseDTO> validateAndLoginUser(@Valid @RequestBody LoginRequestDTO loginRequestDTO)
			throws UnauthorizedAccessException, UserNotFoundException {
		LoginResponseDTO response = userService.validateAndLoginUser(loginRequestDTO);
		return ResponseEntity.ok(response);
	}


	/**
	 *  4. Retrieve details of a specific user by user ID.
	 * @param userId
	 * @return
	 * @throws UserNotFoundException
	 */
	@GetMapping("/{userId}")
	public ResponseEntity<UserDTO> getUserById(@PathVariable Integer userId) throws UserNotFoundException {
		return ResponseEntity.ok(userService.getUserById(userId));

	}
	/**
	 * 5. Retrieve issues assigned to a specific user by user ID. – Interservice communication
	 * @param userId
	 * @return
	 * @throws UserNotFoundException
	 */
	@GetMapping("/{userId}/issues")
	public ResponseEntity<List<IssueDTO>> getIssuesByUserId(@PathVariable Integer userId) throws UserNotFoundException {
		return ResponseEntity.ok(userService.getIssuesByUserId(userId));
	}

	/**
	 *  6. Retrieve issues assigned to a specific user by username. – Interservice communication
	 * @param username
	 * @return
	 * @throws UserNotFoundException
	 */
	@GetMapping("/username/{username}/issues")
	public ResponseEntity<List<IssueDTO>> getIssuesByUsername(@PathVariable String username) throws UserNotFoundException {
		return ResponseEntity.ok(userService.getIssuesByUsername(username));
	}

}
