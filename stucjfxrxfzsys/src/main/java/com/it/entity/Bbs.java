package com.it.entity;


import java.io.Serializable;
import java.util.List;

import lombok.Data;

/**
 * (Bbs)实体类
 *
 * @author makejava
 * @since 11-04 17:39:19
 */
@Data
public class Bbs implements Serializable {
    private static final long serialVersionUID = 630597776319332087L;

    private Integer id;
    /**
     * 标题
     */
    private String title;
    /**
     * 内容
     */
    private String content;
    /**
     * 发表人
     */
    private Integer memberid;
    /**
     * 时间
     */
    private String savetime;

    private Member member;

    private List<Bbsreply> replyList;//回复集合

    private int replyCount;//回复数
}
