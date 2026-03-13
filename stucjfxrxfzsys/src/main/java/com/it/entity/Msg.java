package com.it.entity;


import java.io.Serializable;

import lombok.Data;

/**
 * (Msg)实体类
 *
 * @author makejava
 * @since 11-06 12:12:42
 */
@Data
public class Msg implements Serializable {
    private static final long serialVersionUID = -67730024626877590L;
    /**
     * 序号
     */
    private Integer id;
    /**
     * 老师ID
     */
    private Integer teacherid;
    /**
     * 学生ID
     */
    private Integer memberid;
    /**
     * 消息内容
     */
    private String content;
    /**
     * 回复内容
     */
    private String reply;
    /**
     * 发送时间
     */
    private String savetime;
    /**
     * 已读状态
     */
    private String isread;
    /**
     * 标识由谁发起的消息 t老师 s学生
     */
    private String flag;

    private Member member;
    private Sysuser teacher;
}
