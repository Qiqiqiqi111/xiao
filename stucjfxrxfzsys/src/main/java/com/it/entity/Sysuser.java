package com.it.entity;


import java.io.Serializable;
import java.util.List;

import lombok.Data;

/**
 * (Sysuser)实体类
 *
 * @author makejava
 * @since 07-21 10:44:48
 */
@Data
public class Sysuser implements Serializable {
    private static final long serialVersionUID = 323854075764623029L;
    /**
     * 登录名
     */
    private Integer id;

    private String uname;
    /**
     * 密码
     */
    private String upass;
    /**
     * 姓名
     */
    private String tname;
    /**
     * 性别
     */
    private String sex;
    /**
     * 电话
     */
    private String tel;
    /**
     * 头像图片
     */
    private String filename;
    /**
     * 权限ID
     */
    private Integer roleid;
    /**
     * 删除状态 0:正常; 1:已删除
     */
    private int delstatus;

    /**
     * 用户角色权限对象
     */
    private Roletab roletab;
    /**
     * 介绍
     */
    private String content;

    private List<Courses> coursesList;

}
