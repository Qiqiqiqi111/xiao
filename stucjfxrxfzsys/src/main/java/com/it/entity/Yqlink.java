package com.it.entity;


import java.io.Serializable;

import lombok.Data;

/**
 * (Yqlink)实体类
 *
 * @author makejava
 * @since 11-02 12:20:12
 */
@Data
public class Yqlink implements Serializable {
    private static final long serialVersionUID = 144957392007356881L;

    private Integer id;
    /**
     * 链接名称
     */
    private String name;
    /**
     * 链接地址
     */
    private String linkurl;


}
