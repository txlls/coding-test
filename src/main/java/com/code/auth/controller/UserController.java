package com.code.auth.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.code.auth.model.User;
import com.code.auth.service.UserService;
import com.code.common.ResponseResult;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * User Controller
 */
@RestController
@RequestMapping("/api/users")
@Validated
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * Get all users with pagination support
     * @param page Current page number (default: 1)
     * @param size Page size (default: 10)
     * @return Page of users wrapped in ResponseResult
     */
    @GetMapping
    public ResponseResult<Page<User>> getUsers(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size) {
        Page<User> pageParam = new Page<>(page, size);
        Page<User> result = userService.page(pageParam);
        return ResponseResult.success(result);
    }

    /**
     * Get user by ID
     * @param userId User ID
     * @return User information wrapped in ResponseResult
     */
    @GetMapping("/{userId}")
    public ResponseResult<User> getUserById(@PathVariable Long userId) {
        User user = userService.getById(userId);
        return ResponseResult.success(user);
    }

    /**
     * Get user by user name
     * @param userName User name
     * @return User information wrapped in ResponseResult
     */
    @GetMapping("/userName/{userName}")
    public ResponseResult<User> getUserByUserName(@PathVariable String userName) {
        User user = userService.selectByUserName(userName);
        return ResponseResult.success(user);
    }

    /**
     * Create a new user
     * @param user User information
     * @return Created user wrapped in ResponseResult
     */
    @PostMapping
    public ResponseResult<User> createUser(@Valid @RequestBody User user) {
        boolean success = userService.save(user);
        if (success) {
            return ResponseResult.success(user, "User created successfully");
        } else {
            return ResponseResult.error("Failed to create user");
        }
    }

    /**
     * Update user by ID
     * @param userId User ID
     * @param user User information
     * @return Updated user wrapped in ResponseResult
     */
    @PutMapping("/{userId}")
    public ResponseResult<User> updateUser(@PathVariable Long userId, @Valid @RequestBody User user) {
        user.setUserId(userId);
        boolean success = userService.updateById(user);
        if (success) {
            User updatedUser = userService.getById(userId);
            return ResponseResult.success(updatedUser, "User updated successfully");
        } else {
            return ResponseResult.error("Failed to update user");
        }
    }

    /**
     * Delete user by ID
     * @param userId User ID
     * @return Delete result wrapped in ResponseResult
     */
    @DeleteMapping("/{userId}")
    public ResponseResult<Boolean> deleteUser(@PathVariable Long userId) {
        // 1. Get user by ID
        User user = userService.getById(userId);
        if (user == null) {
            return ResponseResult.error("User not found");
        }
        
        // 2. Set user status to disabled (1)
        user.setStatus("1");
        boolean updateSuccess = userService.updateById(user);
        if (!updateSuccess) {
            return ResponseResult.error("Failed to disable user");
        }
        
        // 3. Delete user
        boolean deleteSuccess = userService.removeById(userId);
        if (deleteSuccess) {
            return ResponseResult.success(true, "User deleted successfully");
        } else {
            return ResponseResult.error("Failed to delete user");
        }
    }

    /**
     * Get user by email
     * @param email User email
     * @return User information wrapped in ResponseResult
     */
    @GetMapping("/email/{email}")
    public ResponseResult<User> getUserByEmail(@PathVariable String email) {
        User user = userService.selectByEmail(email);
        return ResponseResult.success(user);
    }

    /**
     * Get users by dept ID
     * @param deptId Department ID
     * @return List of users wrapped in ResponseResult
     */
    @GetMapping("/dept/{deptId}")
    public ResponseResult<List<User>> getUsersByDeptId(@PathVariable String deptId) {
        List<User> users = userService.selectByDeptId(deptId);
        return ResponseResult.success(users);
    }

    /**
     * Get users by user type
     * @param userType User type
     * @return List of users wrapped in ResponseResult
     */
    @GetMapping("/type/{userType}")
    public ResponseResult<List<User>> getUsersByUserType(@PathVariable String userType) {
        List<User> users = userService.selectByUserType(userType);
        return ResponseResult.success(users);
    }

    /**
     * Get users by status
     * @param status User status
     * @return List of users wrapped in ResponseResult
     */
    @GetMapping("/status/{status}")
    public ResponseResult<List<User>> getUsersByStatus(@PathVariable String status) {
        List<User> users = userService.selectByStatus(status);
        return ResponseResult.success(users);
    }

    /**
     * Get users by sex
     * @param sex User sex
     * @return List of users wrapped in ResponseResult
     */
    @GetMapping("/sex/{sex}")
    public ResponseResult<List<User>> getUsersBySex(@PathVariable String sex) {
        List<User> users = userService.selectBySex(sex);
        return ResponseResult.success(users);
    }
}
