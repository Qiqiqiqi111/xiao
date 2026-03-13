package com.it.entity;


import java.io.Serializable;

import lombok.Data;

/**
 * (Majors)实体类
 *
 * @author makejava
 * @since 08-25 15:45:21
 */
@Data
public class Majors implements Serializable {
    private static final long serialVersionUID = -89674208604987719L;
    /**
     * 序号
     */
    private Integer id;
    /**
     * 名称
     */
    private String name;
    /**
     * 删除状态
     */
    private Integer delstatus;


}
