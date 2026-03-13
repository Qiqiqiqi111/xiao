package com.it.entity;


import java.io.Serializable;
import java.util.List;

import lombok.Data;

/**
 * (Papers)实体类
 *
 * @author makejava
 * @since 11-30 13:04:08
 */
@Data
public class Papers implements Serializable {
    private static final long serialVersionUID = -64606362726458525L;
    /**
     * 序号
     */
    private Integer id;
    /**
     * 试题标题
     */
    private String paperTitle;
    /**
     * 考试时间
     */
    private Integer examMinute;
    /**
     * 试卷总分
     */
    private Double totalScore;
    /**
     * 课程ID
     */
    private Integer courseid;
    /**
     * 组卷老师ID
     */
    private Integer teacherid;
    /**
     * 删除状态
     */
    private Integer delstatus;

    /*
    组卷题型数量
     */
    private Integer singleNum;
    private Integer multipleNum;
    private Integer judgmentalNum;
    private Integer jdtNum;
    private Integer tktNum;

    private Courses courses;
    private Sysuser teacher;

    private List<PapersDetail> singleList;
    private List<PapersDetail> multipleList;
    private List<PapersDetail> judgmentalList;
    private List<PapersDetail> jdtList;
    private List<PapersDetail> tktList;

    private int majorsid;

    private String iswks;//未考试过的
    private int studentid;


    private double pjScore;

    private String nycd;
    private String passagesid;

    private Passages passages;

    private String bymylove;



    private String enddate;
    private String endtime;

    private double jgscore;


    private String questionids;//手动先题的题目ID 集合

    private String type; //1章节试卷，2作业，3考试试卷

}
