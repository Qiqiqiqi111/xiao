package com.it.entity;


import java.io.Serializable;

import lombok.Data;

/**
 * (Courseszsd)实体类
 *
 * @author makejava
 * @since 2024-03-15 13:18:37
 */
@Data
public class Courseszsd implements Serializable {
    private static final long serialVersionUID = -32081420309818677L;
    /**
     * 序号
     */
    private Integer id;
    /**
     * 知识点标题
     */
    private String title;
    /**
     * 知识点内容
     */
    private String content;
    /**
     * 课程ID
     */
    private Integer courseid;
    /**
     * 老师ID
     */
    private Integer teacherid;

    private Sysuser sysuser;

    private Courses courses;

    private Integer qcount;//题目总数
    private Integer zqcount;//正确数
    private String zsdZql;//知识点正确率
}
