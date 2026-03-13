package com.it.entity;


import java.io.Serializable;

import lombok.Data;

/**
 * (About)实体类
 *
 * @author makejava
 * @since 11-01 22:26:13
 */
@Data
public class About implements Serializable {
    private static final long serialVersionUID = 157942138140791050L;
    /**
     * 序号
     */
    private Integer id;
    /**
     * 图片
     */
    private String filename;
    /**
     * 内容
     */
    private String content;
    /**
     * 类型，1:关于我们，2:帮助中心
     */
    private Integer type;


}
