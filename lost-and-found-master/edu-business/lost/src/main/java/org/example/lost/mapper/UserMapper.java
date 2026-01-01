package org.example.lost.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.example.lost.entity.Role;
import org.example.lost.entity.UserInfo;
import org.example.lost.entity.vo.UserInfoVO;
import org.springframework.stereotype.Repository;

import java.util.List;

@Mapper
@Repository
public interface UserMapper {
    /**
     * 根据手机号获取用户信息
     * @param userPhone
     * @return
     */
    UserInfo selectByPhone(String userPhone);

    UserInfo selectByUserName(String userName);

    /**
     * 根据用户id获取其具有的角色
     * @param userId
     * @return
     */
    Role selectByUserId(String userId);

    List<UserInfo> selectList(UserInfoVO userInfoVO);

    int delete(String userId);

    /**
     * 根据id查询用户信息
     * @param userId
     * @return
     */
    UserInfo selectUserByUserId(String userId);

    /**
     * 更新密码
     * @param userId
     * @param encode
     * @return
     */
    int updatePassword(@Param("userId") String userId, @Param("encode") String encode);

    String selectPasswordByUserPhone(String username);

    int updateUser(UserInfo userInfo);

    int insertUser(UserInfo userInfo);

    int insertRole(String userId);

    String selectByRoleName(String roleName);

    int updateRole(@Param("userId") String userId,@Param("roleId") String roleId);
}
