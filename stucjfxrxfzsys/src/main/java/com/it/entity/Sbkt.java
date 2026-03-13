package com.it.entity;


import java.io.Serializable;

import lombok.Data;

/**
 * (Sbkt)实体类
 *
 * @author makejava
 * @since 2024-04-21 20:33:33
 */
@Data
public class Sbkt implements Serializable {
    private static final long serialVersionUID = 234616672041605254L;

    private Integer id;

    private String title;

    private Integer courseid;

    private Integer teacherid;

    private String note;

    private Integer memberid;

    private String flag;

    private Member member;

    private Courses courses;

}
