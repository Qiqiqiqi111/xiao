package com.it.entity;


import java.io.Serializable;

import lombok.Data;

/**
 * (Erroqst)实体类
 *
 * @author makejava
 * @since -03-07 20:45:31
 */
@Data
public class Erroqst implements Serializable {
    private static final long serialVersionUID = -11857248931776662L;

    private Integer id;
    /**
     * 用户ID
     */
    private Integer memberid;
    /**
     * 错题ID
     */
    private Integer questionid;
    /**
     * 是否正确
     */
    private String istrue;

    private Questions questions;

    private String note;
}
