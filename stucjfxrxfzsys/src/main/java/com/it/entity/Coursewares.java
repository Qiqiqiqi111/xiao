package com.it.entity;


import java.io.Serializable;
import java.util.List;

import lombok.Data;

/**
 * (Coursewares)实体类
 *
 * @author makejava
 * @since 08-26 14:52:48
 */
@Data
public class Coursewares implements Serializable {
    private static final long serialVersionUID = 920073029975220140L;
    /**
     * 序号
     */
    private Integer id;
    /**
     * 标题
     */
    private String title;
    /**
     * 附件
     */
    private String filename;
    /**
     * 内容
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
    /**
     * 类型,1:视频，2:文档，3:作业
     */
    private Integer type;
    /**
     * 删除状态
     */
    private Integer delstatus;

    /**
     * 关注数
     */
    private int lovenum;

    private Courses courses;
    private Sysuser sysuser;

    private String pOrderbyPlayerCount;
    private String typeIs12;

    private int majorsid;


    private String notinWc;//未完成的任务



    private int wcCount;//完成数

    private int totalRs;//总人数

    private String percentage;//百分比



    private int mymajorsid;


    private String pjf;//平均分

    private int memberidP;

}
