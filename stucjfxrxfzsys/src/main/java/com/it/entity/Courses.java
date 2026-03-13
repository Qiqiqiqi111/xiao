package com.it.entity;


import java.io.Serializable;
import java.util.List;

import lombok.Data;

/**
 * (Courses)实体类
 *
 * @author makejava
 * @since 08-25 16:12:42
 */
@Data
public class Courses implements Serializable {
    private static final long serialVersionUID = -19037015029752140L;
    /**
     * 序号
     */
    private Integer id;
    /**
     * 名称
     */
    private String name;
    /**
     * 课程图片
     */
    private String filename;
    /**
     * 介绍
     */
    private String content;
    /**
     * 老师ID，对应sysuser表ID
     */
    private Integer teacherid;
    /**
     * 课程ID，对应majors表ID
     */
    private Integer majorid;
    /**
     * 删除状态
     */
    private Integer delstatus;

    private Majors majors;

    private Sysuser sysuser;

    private List<Passages> passagesList;
    private List<Courseszsd> courseszsdList;

    private int totalTaskCount;//课程总任务数

    private int finishCount;//完成数

    private String percentage;//完成百分比


    private int memberid;



    private int totalSingleNum;//单选题数量

    private int totalmultipleNum;//多选题数量
    private int totaljudgmentalNum;//判断题数量
    private int totalJdtNum;//简答题数量
    private int totalTktNum;//填空题数量

    private String nycd;

    private String passagesid;

    private String books;

    private String stflag;


}
