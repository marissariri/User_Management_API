package com.example.miniprojectapi.service;

import com.example.miniprojectapi.dto.LoginRequest;
import com.example.miniprojectapi.dto.RegisterRequest;
import com.example.miniprojectapi.entity.User;
import com.example.miniprojectapi.repository.UserRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;
import com.example.miniprojectapi.exception.BadRequestException;
import com.example.miniprojectapi.exception.UnauthorizedException;
import com.example.miniprojectapi.exception.NotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@Service
public class UserService {

    private static final Logger log = LoggerFactory.getLogger(UserService.class);

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // ✅ REGISTER
    public User register(RegisterRequest request) {

        log.info("Register attempt for username: {}", request.getUsername());

        if (request.getUsername() == null || request.getUsername().isEmpty()) {
            log.warn("Register gagal - username kosong");
            throw new BadRequestException("Username tidak boleh kosong");
        }

        if (request.getPassword() == null || request.getPassword().isEmpty()) {
            log.warn("Register gagal - password kosong");
            throw new BadRequestException("Password tidak boleh kosong");
        }

        if (request.getEmail() == null || request.getEmail().isEmpty()) {
            log.warn("Register gagal - email kosong");
            throw new BadRequestException("Email tidak boleh kosong");
        }

        if (request.getUsia() == null) {
            log.warn("Register gagal - usia kosong");
            throw new BadRequestException("Usia wajib diisi");
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword());
        user.setEmail(request.getEmail());
        user.setAddress(request.getAddress());
        user.setUsia(request.getUsia());

        User savedUser = userRepository.save(user);

        log.info("User berhasil register: {}", savedUser.getUsername());

        return savedUser;
    }

    // ✅ LOGIN
    public User login(LoginRequest request) {

        log.info("Login attempt: {}", request.getUsername());

        if (request.getUsername() == null || request.getUsername().isEmpty()) {
            log.warn("Login gagal - username kosong");
            throw new BadRequestException("Username wajib diisi");
        }

        if (request.getPassword() == null || request.getPassword().isEmpty()) {
            log.warn("Login gagal - password kosong");
            throw new BadRequestException("Password wajib diisi");
        }

        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> {
                    log.error("User tidak ditemukan: {}", request.getUsername());
                    return new NotFoundException("User tidak ditemukan");
                });

        if (!user.getPassword().equals(request.getPassword())) {
            log.warn("Password salah untuk user: {}", request.getUsername());
            throw new UnauthorizedException("Password salah");
        }

        log.info("Login sukses: {}", request.getUsername());

        return user;
    }

    // ✅ GET BY ID
    @Cacheable(value = "user", key = "#id", unless = "#result == null")
    public User getUserById(Long id) {

        log.info("Get user by id: {}", id);

        return userRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("User tidak ditemukan id: {}", id);
                    return new NotFoundException("User tidak ditemukan");
                });
    }

    // ✅ GET ALL
    @Cacheable(value = "userList")
    public List<User> getAllUsers() {

        log.info("Get all users");

        return userRepository.findAll();
    }

    // ✅ UPDATE
    @Caching(evict = {
            @CacheEvict(value = "userList", allEntries = true),
            @CacheEvict(value = "user", key = "#id")
    })
    public User updateUser(Long id, RegisterRequest request) {

        log.info("Update user id: {}", id);

        User user = userRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("User tidak ditemukan id: {}", id);
                    return new NotFoundException("User tidak ditemukan");
                });

        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setAddress(request.getAddress());
        user.setUsia(request.getUsia());

        User updatedUser = userRepository.save(user);

        log.info("User berhasil diupdate id: {}", id);

        return updatedUser;
    }

    // ✅ DELETE
    @Caching(evict = {
            @CacheEvict(value = "userList", allEntries = true),
            @CacheEvict(value = "user", key = "#id")
    })
    public void deleteUser(Long id) {

        log.info("Delete user id: {}", id);

        User user = userRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("User tidak ditemukan id: {}", id);
                    return new NotFoundException("User tidak ditemukan");
                });

        userRepository.delete(user);

        log.info("User berhasil dihapus id: {}", id);
    }
}