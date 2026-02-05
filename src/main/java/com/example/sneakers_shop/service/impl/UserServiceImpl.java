package com.example.sneakers_shop.service.impl;

import com.example.sneakers_shop.model.dto.UserDTO;
import com.example.sneakers_shop.model.entity.User;
import com.example.sneakers_shop.repository.UserRepository;
import com.example.sneakers_shop.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    @Autowired
    public UserServiceImpl(UserRepository userRepository){
        this. userRepository = userRepository;}
    @Override
    public UserDTO create(UserDTO dto){
        User user = User.builder()
                .model(dto.getModel())
                .color(dto.getColor())
                .brand(dto.getBrand())
                .size(dto.getSize())
                .price(dto.getPrice())
                .build();

        user = userRepository.save(user);
        return mapToDTO(user);

    }

    @Override
    public UserDTO getById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User no found"));
        return mapToDTO(user);
    }


    @Override
    public List<UserDTO> getAll(){
        return userRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public UserDTO update(Long id, UserDTO dto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setModel(dto.getModel());
        user.setColor(dto.getColor());
        user.setBrand(dto.getBrand());
        user.setSize(dto.getSize());
        user.setPrice(dto.getPrice());



        user = userRepository.save(user);
        return mapToDTO(user);
    }

    @Override
    public void delete(Long id) {
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("User not found");
        }
        userRepository.deleteById(id);
    }

    private UserDTO mapToDTO(User user){
        return UserDTO.builder()
                .id(user.getId())
                .model(user.getModel())
                .color(user.getColor())
                .brand(user.getBrand())
                .size(user.getSize())
                .price(user.getPrice())
                .build();
    }
}
