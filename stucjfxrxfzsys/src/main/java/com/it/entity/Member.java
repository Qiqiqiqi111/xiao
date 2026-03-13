package com.it.entity;


import java.io.Serializable;

import lombok.Data;

/**
 * (Member)实体类
 *
 * @author makejava
 * @since 10-19 10:58:19
 */
@Data
public class Member implements Serializable {
    private static final long serialVersionUID = 475375584893225086L;
    /**
     * 序号
     */
    private Integer id;
    /**
     * 用户名
     */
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
     * 生日
     */
    private String birthday;
    /**
     * 电话
     */
    private String tel;
    /**
     * 邮箱
     */
    private String email;
    /**
     * 住址
     */
    private String addr;
    /**
     * 头像
     */
    private String filename;
    /**
     * 专业ID
     */
    private Integer majorsid;
    /**
     * 专业名称
     */
    private String classname;
    /**
     * 删除状态
     */
    private Integer delstatus;

    private String savetime;

    private Majors majors;

    private int pubnum;

    private int num;

    private String mymajorsid;


    private int coursewaresid;

    private String wcnote;//任务完成说明

    private String zql;


}
