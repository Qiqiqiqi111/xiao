package com.it.entity;


import java.io.Serializable;

import lombok.Data;

/**
 * (QuestionsDetail)实体类
 *
 * @author makejava
 * @since 11-26 23:21:14
 */
@Data
public class QuestionsDetail implements Serializable {
    private static final long serialVersionUID = -93206505754181448L;
    /**
     * 序号
     */
    private Integer id;
    /**
     * 试题ID
     */
    private Integer questionid;
    /**
     * 选项
     */
    private String options;
    /**
     * 选项内容
     */
    private String content;

    /**
     * 是否正确答案
     */
    private String istrue;


    private boolean ischeck;
}
