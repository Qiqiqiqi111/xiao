package com.it.entity;


import java.io.Serializable;

import lombok.Data;

/**
 * (Permissions)实体类
 *
 * @author makejava
 * @since 07-27 15:56:53
 */
@Data
public class Permissions implements Serializable {
    private static final long serialVersionUID = 209249055922127006L;

    private Integer id;
    /**
     * 角色ID
     */
    private Integer roleid;
    /**
     * 功能ID
     */
    private Integer menuid;


}
