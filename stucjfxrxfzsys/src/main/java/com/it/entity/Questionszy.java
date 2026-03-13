package com.it.entity;


import java.io.Serializable;

import lombok.Data;

/**
 * (Questionszy)实体类
 *
 * @author makejava
 * @since 2024-03-09 19:53:21
 */
@Data
public class Questionszy implements Serializable {
    private static final long serialVersionUID = -98540671011935434L;

    private Integer id;
    /**
     * 学生ID
     */
    private Integer studentid;
    /**
     * 题目ID
     */
    private Integer questionsid;
    /**
     * 出师老师ID
     */
    private Integer teacherid;
    /**
     * 质疑内容
     */
    private String note;

    private String reply;

    private Questions questions;
    private Sysuser teacher;
    private Member member;

    private String key;

}
