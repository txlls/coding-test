package com.code.auth.service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.code.auth.mapper.UserMapper;
import com.code.auth.model.User;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * User Service implementation
 */
@Service
public class UserService extends ServiceImpl<UserMapper, User> {
    
    /**
     * Select user by user name
     */
    public User selectByUserName(String userName) {
        return baseMapper.selectByUserName(userName);
    }

    /**
     * Select user by email
     */
    public User selectByEmail(String email) {
        return baseMapper.selectByEmail(email);
    }

    /**
     * Select users by dept ID
     */
    public List<User> selectByDeptId(String deptId) {
        return baseMapper.selectByDeptId(deptId);
    }

    /**
     * Select users by user type
     */
    public List<User> selectByUserType(String userType) {
        return baseMapper.selectByUserType(userType);
    }

    /**
     * Select users by status
     */
    public List<User> selectByStatus(String status) {
        return baseMapper.selectByStatus(status);
    }

    /**
     * Select users by sex
     */
    public List<User> selectBySex(String sex) {
        return baseMapper.selectBySex(sex);
    }

    /**
     * Update last login time by user ID
     */
    public boolean updateLastLogin(Long userId, LocalDateTime loginDate) {
        return baseMapper.updateLastLoginById(userId, loginDate) > 0;
    }
}
