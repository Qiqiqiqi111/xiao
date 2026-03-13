package com.it.entity;


import java.io.Serializable;

import lombok.Data;

/**
 * (Brands)实体类
 *
 * @author makejava
 * @since 07-29 10:50:06
 */
@Data
public class Brands implements Serializable {
    private static final long serialVersionUID = -93945544333429746L;

    private Integer id;
    /**
     * 名称
     */
    private String name;
    /**
     * 介绍
     */
    private String content;
    /**
     * 删除状态
     */
    private Integer delstatus;


}
