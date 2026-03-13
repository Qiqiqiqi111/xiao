package com.it.entity;


import java.io.Serializable;

import lombok.Data;

/**
 * (Yplink)实体类
 *
 * @author makejava
 * @since 11-02 12:07:21
 */
@Data
public class Yplink implements Serializable {
    private static final long serialVersionUID = -28406139498544428L;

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
