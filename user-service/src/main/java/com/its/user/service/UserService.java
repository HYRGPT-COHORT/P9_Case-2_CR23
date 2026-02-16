package com.its.user.service;

import java.util.List;

import com.its.user.dto.IssueDTO;
import com.its.user.dto.LoginRequestDTO;
import com.its.user.dto.LoginResponseDTO;
import com.its.user.dto.UserDTO;
import com.its.user.exception.UnauthorizedAccessException;
import com.its.user.exception.UserAlreadyExistsException;
import com.its.user.exception.UserIdInvalidException;
import com.its.user.exception.UserNotFoundException;

public interface UserService {

	public List<UserDTO> retrieveAllUsers();

	public LoginResponseDTO validateAndLoginUser(LoginRequestDTO loginRequestDTO)
			throws UnauthorizedAccessException, UserNotFoundException;

	public UserDTO getUserById(Integer userId) throws UserIdInvalidException;

	public UserDTO createUser(UserDTO userDTO) throws UserAlreadyExistsException;

	public List<IssueDTO> getIssuesByUserId(Integer userId) throws UserNotFoundException;

	public List<IssueDTO> getIssuesByUsername(String username) throws UserNotFoundException;
}
