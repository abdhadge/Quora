package com.example.quoraappclone.services;

import com.example.quoraappclone.dtos.UserDTO;
import com.example.quoraappclone.models.Tag;
import com.example.quoraappclone.models.User;
import com.example.quoraappclone.repository.tagRepository;
import com.example.quoraappclone.repository.userRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class userService {

    private userRepository userRepository;

    private tagRepository tagRepository;

    public void setUserRepository(userRepository userRepository, tagRepository tagRepository) {
        this.userRepository = userRepository;
        this.tagRepository = tagRepository;
    }
        public List<User> getAllUsers() {
            return userRepository.findAll();
        }

        public Optional<User> getUserById(long id) {
            return userRepository.findById(id);
        }

        public User CreateUser(UserDTO userDto) {
            User user = new User();
            user.setUsername(userDto.getUsername());
            user.setPassword(userDto.getPassword());
            return userRepository.save(user);
        }

        public void deleteUser(long id) {
            userRepository.deleteById(id);
        }

        public void followTag(long userId, long tagId) {
            User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
            Tag tag = tagRepository.findById(tagId).orElseThrow(() -> new RuntimeException("Tag not found"));

                user.getFollowedTags().add(tag);
                userRepository.save(user);
            }
        }

