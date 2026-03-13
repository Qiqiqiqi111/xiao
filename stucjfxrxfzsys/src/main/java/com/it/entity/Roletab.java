package com.it.entity;


import java.io.Serializable;

import lombok.Data;

/**
 * (Roletab)实体类
 *
 * @author makejava
 * @since 07-22 09:20:48
 */
@Data
public class Roletab implements Serializable {
    private static final long serialVersionUID = 720975729190647650L;

    private Integer id;
    /**
     * 角色名
     */
    private String rolename;
    /**
     * 删除状态
     */
    private Integer delstatus;

    private String notisadmin;


}
