package com.it.entity;


import java.io.Serializable;

import lombok.Data;

/**
 * (Exam)实体类
 *
 * @author makejava
 * @since 12-03 13:11:35
 */
@Data
public class Exam implements Serializable {
    private static final long serialVersionUID = 656719029350232665L;
    /**
     * 序号
     */
    private Integer id;
    /**
     * 试卷ID
     */
    private Integer paperid;
    /**
     * 学生ID
     */
    private Integer studentid;
    /**
     * 得分
     */
    private Double score;
    /**
     * 答题时间
     */
    private String savetime;
    private String array0;//填空
    private String array;//简答

    private Papers papers;

    private String paperTitle;
    private Integer courseid;

    private Member student;

    private int teacherid;

    private String tname;

    private String pj;

    private String byScore;

    private int pm;

    private String pgstatus;//批改状态

    private String type;
}
