package com.example.chatflow.service;
import com.example.chatflow.dto.UserDto;
import com.example.chatflow.dto.UserLoginRequest;
import com.example.chatflow.dto.UserRegister;
import com.example.chatflow.entity.User;
import com.example.chatflow.exception.AlreadyExistsException;
import com.example.chatflow.exception.InvalidCredentialsException;
import com.example.chatflow.repository.UserRepository;
import com.example.chatflow.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public UserDto userToDto(User user){
        UserDto userDto = new UserDto();
        userDto.setId(user.getId());
        userDto.setUsername(user.getUsername());
        userDto.setEmail(user.getEmail());
        return userDto;
    }

    @Transactional
    public UserDto createUser(UserRegister user){
        if(userRepository.existsByUsername(user.getUsername())){
            throw new AlreadyExistsException("Username already exists");
        }
        if(userRepository.existsByEmail(user.getEmail())){
            throw new AlreadyExistsException("Email already exists");
        }
        User user1 = new User();
        user1.setUsername(user.getUsername());
        user1.setEmail(user.getEmail());
        user1.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user1);
        return userToDto(user1);


    }

    public String login(UserLoginRequest userLoginRequest){
        User user1 = userRepository.findByUsername(userLoginRequest.getUsername()) .orElseThrow(() -> new InvalidCredentialsException("Invalid username or password"));
        if(!passwordEncoder.matches(userLoginRequest.getPassword(), user1.getPassword())){
            throw new InvalidCredentialsException("Invalid username or password");
        }
         return jwtService.generateToken(user1.getUsername());


    }


}
