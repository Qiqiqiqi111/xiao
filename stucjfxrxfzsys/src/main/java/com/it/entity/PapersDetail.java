package com.it.entity;


import java.io.Serializable;

import lombok.Data;

/**
 * (PapersDetail)实体类
 *
 * @author makejava
 * @since 11-30 14:50:21
 */
@Data
public class PapersDetail implements Serializable {
    private static final long serialVersionUID = -96333096058319626L;
    /**
     * 序号
     */
    private Integer id;
    /**
     * 试卷主表ID
     */
    private Integer paperid;
    /**
     * 试题ID
     */
    private Integer questionid;
    /**
     * 试题类型1、2：选择题；3：判断题
     */
    private Integer type;
    /**
     * 试题序号
     */
    private Integer qno;

    private Questions questions;

    private String yourAnswer;

    private int exam_detail_id;

    private double jdtscore;

    private double tktscore;

}
