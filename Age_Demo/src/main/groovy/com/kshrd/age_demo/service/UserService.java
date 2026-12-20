package com.kshrd.age_demo.service;


import com.kshrd.age_demo.dto.UserCreateRequest;
import com.kshrd.age_demo.entity.Order;
import com.kshrd.age_demo.entity.User;
import com.kshrd.age_demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class UserService {

    private final UserRepository userRepository;

    @Transactional
    public User createUserWithOrder(UserCreateRequest userCreateRequest){
        User user = User.builder()
                .name(userCreateRequest.getName())
                .age(userCreateRequest.getAge())
                .email(userCreateRequest.getEmail())
                .build();

        if (userCreateRequest.getOrders() !=null ){
            for (var OrderReq: userCreateRequest.getOrders()){
                Order order = Order.builder()
                        .orderNumber(OrderReq.getOrderNumber())
                        .totalAmount(OrderReq.getTotalAmount())
                        .orderStatus(OrderReq.getOrderStatus())
                        .build();
                user.addOrder(order);
            }
        }
        return userRepository.save(user);
    }

    public Optional<User> getUserByEmail(String email){
        return userRepository.findByEmail(email);
    }


}
