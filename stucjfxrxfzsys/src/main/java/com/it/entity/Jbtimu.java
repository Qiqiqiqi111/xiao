package com.it.entity;


import java.io.Serializable;

import lombok.Data;

/**
 * (Jbtimu)实体类
 *
 * @author makejava
 * @since 2024-04-21 17:43:20
 */
@Data
public class Jbtimu implements Serializable {
    private static final long serialVersionUID = 763841143992657010L;

    private Integer id;

    private String title;

    private Integer courseid;

    private Integer teacherid;

    private Courses courses;


}
