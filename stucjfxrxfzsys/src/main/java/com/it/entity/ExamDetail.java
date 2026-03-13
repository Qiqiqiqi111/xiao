package com.it.entity;


import java.io.Serializable;

import lombok.Data;

/**
 * (ExamDetail)实体类
 *
 * @author makejava
 * @since 12-03 13:11:35
 */
@Data
public class ExamDetail implements Serializable {
    private static final long serialVersionUID = -43434021478895090L;
    /**
     * 序号
     */
    private Integer id;
    /**
     * 考试主表ID
     */
    private Integer examid;
    /**
     * 试题ID
     */
    private Integer questionid;
    /**
     * 选择答案
     */
    private String answer;


    private String jdtscore;
    private String tktscore;
}
