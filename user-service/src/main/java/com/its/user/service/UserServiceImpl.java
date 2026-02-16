package com.its.user.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.its.user.dto.IssueDTO;
import com.its.user.dto.LoginRequestDTO;
import com.its.user.dto.LoginResponseDTO;
import com.its.user.dto.UserDTO;
import com.its.user.entity.User;
import com.its.user.exception.UnauthorizedAccessException;
import com.its.user.exception.UserAlreadyExistsException;
import com.its.user.exception.UserIdInvalidException;
import com.its.user.exception.UserNotFoundException;
import com.its.user.feign.IssueFeign;
import com.its.user.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {
	private final UserRepository userRepository;
	private final ModelMapper modelMapper;
	private final IssueFeign issueFeign;

	public UserServiceImpl(UserRepository userRepository, ModelMapper modelMapper, IssueFeign issueFeign) {
		this.userRepository = userRepository;
		this.modelMapper = modelMapper;
		this.issueFeign = issueFeign;

	}

	@Override
	public List<UserDTO> retrieveAllUsers() {
		return userRepository.findAll().stream().map(user -> modelMapper.map(user, UserDTO.class))
				.collect(Collectors.toList());
	}

	//login user
	@Override
	public LoginResponseDTO validateAndLoginUser(LoginRequestDTO loginRequestDTO)
			throws UserNotFoundException, UnauthorizedAccessException {

		User user = userRepository.findByEmail(loginRequestDTO.getEmail()).orElseThrow(
				() -> new UserNotFoundException("User not found with email: " + loginRequestDTO.getEmail()));

		if (user.getPassword() == null || !user.getPassword().equals(loginRequestDTO.getPassword())) {
			throw new UnauthorizedAccessException("Invalid email or password");
		}

		return modelMapper.map(user, LoginResponseDTO.class);
	}

	//register user
	@Override
	public UserDTO createUser(UserDTO userDTO) throws UserAlreadyExistsException {
		if (userRepository.existsByEmail(userDTO.getEmail())) {
			throw new UserAlreadyExistsException("Email already exists: " + userDTO.getEmail());
		}
		// Convert DTO to Entity
		User user = modelMapper.map(userDTO, User.class);
		user.setPassword(userDTO.getPassword());

		user.setRole(normalizeRole(userDTO.getRole()));

		User saved = userRepository.save(user);
		return modelMapper.map(saved, UserDTO.class);
	}

	//retrieve user by userId
	@Override
	public UserDTO getUserById(Integer userId) {
		if (userId == null || userId <= 0) {
			throw new UserIdInvalidException("UserId can't be negative");
		}
		User user = userRepository.findById(userId)
				.orElseThrow(() -> new UserNotFoundException("User not found with id: " + userId));

		return modelMapper.map(user, UserDTO.class);
	}

	//helper method to store the role in a same standard way in table
	private String normalizeRole(String role) {
		if (role == null)
			return null;
		String r = role.trim();
		if (r.equalsIgnoreCase("Project Owner"))
			return "PROJECT_OWNER";
		if (r.equalsIgnoreCase("Assignee"))
			return "ASSIGNEE";
		return r.toUpperCase();
	}

	//get issues by user Id
	@Override
	public List<IssueDTO> getIssuesByUserId(Integer userId) throws UserNotFoundException{
		if (!userRepository.existsById(userId)) {
			throw new UserNotFoundException("User not found with id: " + userId);
		}
		// fetch issues assigned to user from issue-service via Feign-client
		ResponseEntity<List<IssueDTO>> response = issueFeign.getIssuesByAssigneeId(userId);
		List<IssueDTO> issues = response.getBody();
		
		// Return the list directly or empty list if null
		return issues != null ? issues : new java.util.ArrayList<>();
	}

	//get issues by name
	@Override
	public List<IssueDTO> getIssuesByUsername(String name) throws UserNotFoundException{
		// Verifying that the user exists by username (assuming name field is username)
		User user = userRepository.findAll().stream()
				.filter(u -> u.getName() != null && u.getName().equals(name))
				.findFirst()
				.orElseThrow(() -> new UserNotFoundException("User not found with username: " + name));
		
		// Get issues by userId
		return getIssuesByUserId(user.getUserId());
	}

}
