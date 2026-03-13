package com.it.entity;


import java.io.Serializable;

import lombok.Data;

/**
 * (Banners)实体类
 *
 * @author makejava
 * @since 10-19 11:15:09
 */
@Data
public class Banners implements Serializable {
    private static final long serialVersionUID = -58064915047256664L;
    /**
     * 序号
     */
    private Integer id;
    /**
     * 图片
     */
    private String filename;


}
