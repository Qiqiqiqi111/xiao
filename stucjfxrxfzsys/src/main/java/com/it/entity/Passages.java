package com.it.entity;


import java.io.Serializable;

import lombok.Data;

/**
 * (Passages)实体类
 *
 * @author makejava
 * @since 11-05 18:19:37
 */
@Data
public class Passages implements Serializable {
    private static final long serialVersionUID = -92344560460863985L;
    /**
     * 序号
     */
    private Integer id;
    /**
     * 章节号
     */
    private Integer serno;
    /**
     * 章节标题
     */
    private String title;
    /**
     * 章节内容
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

}
