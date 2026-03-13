package com.it.entity;


import java.io.Serializable;
import java.util.List;

import lombok.Data;

/**
 * (Actionrecord)实体类
 *
 * @author makejava
 * @since 11-04 13:30:33
 */
@Data
public class Actionrecord implements Serializable {
    private static final long serialVersionUID = -82682374203523317L;

    private Integer id;
    /**
     * 对象ID
     */
    private Integer dataid;
    /**
     * 用户ID
     */
    private Integer memberid;
    /**
     * 数据类型 1收藏
     */
    private Integer type;

    private Courses courses;
    private String titleP;
    private String courseidP;
    private String nameP;
    private int favcount;

    private String[] inParamm;

    private String[] inParammMemberid;
}
