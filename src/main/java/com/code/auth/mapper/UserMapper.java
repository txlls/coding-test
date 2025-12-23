package com.code.auth.mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.code.auth.model.User;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * User Mapper interface
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {
    
    /**
     * Select user by user name
     */
    User selectByUserName(String userName);
    
    /**
     * Select user by email
     */
    User selectByEmail(String email);
    
    /**
     * Select users by dept ID
     */
    List<User> selectByDeptId(String deptId);
    
    /**
     * Select users by user type
     */
    List<User> selectByUserType(String userType);
    
    /**
     * Select users by status
     */
    List<User> selectByStatus(String status);
    
    /**
     * Select users by sex
     */
    List<User> selectBySex(String sex);
    
    /**
     * Update last login time by user ID
     */
    int updateLastLoginById(Long userId, java.time.LocalDateTime loginDate);
}
