package com.nosakiforsoyo.server.model.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Repository;

import java.util.Date;

/**
 * 用户表
 */
@Setter
@Getter
@Repository
public class User {
    /**
    * 主键，自动增长，用户ID
    */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
    * 登录账号
    */
    private String loginAct;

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