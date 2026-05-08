package com.nosakiforsoyo.server.model.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Repository;

import java.util.Date;

/**
 * 用户表
 */
@Data
@TableName(value = "t_user")
@Repository
public class User {
    /**
    * 主键，自动增长，用户ID
    */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
    * 登录账号
    */
    private String loginAct;

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", loginAct='" + loginAct + '\'' +
                ", userAvatar='" + userAvatar + '\'' +
                ", userRole='" + userRole + '\'' +
                ", loginPwd='" + loginPwd + '\'' +
                ", name='" + name + '\'' +
                ", phone='" + phone + '\'' +
                ", email='" + email + '\'' +
                ", accountNoExpired=" + accountNoExpired +
                ", credentialsNoExpired=" + credentialsNoExpired +
                ", accountNoLocked=" + accountNoLocked +
                ", accountEnabled=" + accountEnabled +
                ", createTime=" + createTime +
                ", createBy=" + createBy +
                ", editTime=" + editTime +
                ", editBy=" + editBy +
                ", lastLoginTime=" + lastLoginTime +
                '}';
    }

    /**
     * 头像
     */
    @TableField(value = "user_avatar")
    private String userAvatar;


    @TableField(value = "user_role")
    private String userRole;
    /**
    * 登录密码
    */

    private String loginPwd;

    /**
    * 用户姓名
    */
    private String name;

    /**
    * 用户手机
    */
    private String phone;

    /**
    * 用户邮箱
    */
    private String email;

    /**
    * 账户是否没有过期，0已过期 1正常
    */
    private Integer accountNoExpired;

    /**
    * 密码是否没有过期，0已过期 1正常
    */
    private Integer credentialsNoExpired;

    /**
    * 账号是否没有锁定，0已锁定 1正常
    */
    private Integer accountNoLocked;

    /**
    * 账号是否启用，0禁用 1启用
    */
    private Integer accountEnabled;

    /**
    * 创建时间
    */
    private Date createTime;

    /**
    * 创建人
    */
    private Integer createBy;

    /**
    * 编辑时间
    */
    private Date editTime;

    /**
    * 编辑人
    */
    private Integer editBy;

    /**
    * 最近登录时间
    */
    private Date lastLoginTime;

}