package com.it.entity;


import java.io.Serializable;
import java.util.List;

import lombok.Data;

/**
 * (Menus)实体类
 *
 * @author makejava
 * @since 07-22 14:24:12
 */
@Data
public class Menus implements Serializable {
    private static final long serialVersionUID = 472010738039395805L;

    private Integer id;
    /**
     * 序号
     */
    private Integer serno;
    /**
     * 功能名称
     */
    private String name;
    /**
     * 链接地址
     */
    private String url;
    /**
     * 父级ID
     */
    private Integer fatherid;
    /**
     * 父子标识
     */
    private Integer leaf;
    /**
     * 图标代码
     */
    private String icon;
    /**
     * 删除状态
     */
    private Integer delstatus;

    private List<Menus> childlist;
    private List minlist;
    private int roleid;


}
