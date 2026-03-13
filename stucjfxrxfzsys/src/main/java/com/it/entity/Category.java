package com.it.entity;


import java.io.Serializable;
import java.util.List;

import lombok.Data;

/**
 * (Category)实体类
 *
 * @author makejava
 * @since 07-29 10:29:58
 */
@Data
public class Category implements Serializable {
    private static final long serialVersionUID = -68758433757827901L;

    private Integer id;
    /**
     * 名称
     */
    private String name;
    /**
     * 父类ID
     */
    private Integer fatherid;

    private Integer delstatus;

    private List<Category> childlist;

    private List minlist;


}
