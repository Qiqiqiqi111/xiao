package com.it.entity;


import java.io.Serializable;

import lombok.Data;

/**
 * (SysLog)实体类
 *
 * @author makejava
 * @since 12-04 10:44:31
 */
@Data
public class SysLog implements Serializable {
    private static final long serialVersionUID = 469753748298416818L;
    /**
     * 序号
     */
    private Integer id;

    private String username;
    /**
     * 方法名
     */
    private String method;
    /**
     * 参数
     */
    private String params;

    private String ip;

    private String createDate;
    /**
     * 类型 ： 查询、新增等等
     */
    private String type;
    /**
     * 模块
     */
    private String model;

    private String result;

    private String description;
    /**
     * 请求url
     */
    private String url;


}
