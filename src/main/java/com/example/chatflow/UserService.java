package com.example.chatflow;



import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {
    private final UserRepository userRepository;
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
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
        user1.setPassword(user.getPassword());
        userRepository.save(user1);
        return userToDto(user1);


    }

    public String login(UserLoginRequest userLoginRequest){
        User user1 = userRepository.findByUsername(userLoginRequest.getUsername()) .orElseThrow(() -> new NotFoundException("User not found"));
        if(!user1.getPassword().equals(userLoginRequest.getPassword())){
            throw new InvalidCredentialsException("Wrong password");
        }
         return "Welcome back, " + user1.getUsername() + "!";


    }


}
