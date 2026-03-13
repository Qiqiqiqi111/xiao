package com.it.entity;


import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * (Menus)实体类
 *
 * @author makejava
 * @since 07-22 14:24:12
 */
@Data
public class MenusJson implements Serializable {
    private static final long serialVersionUID = 472010738039395805L;
    private int id;
    private String title;
    private String field;
    private boolean spread;
    private boolean checked;
    private List<MenusJson> children;


}
