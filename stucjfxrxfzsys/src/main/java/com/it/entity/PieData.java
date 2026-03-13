package com.it.entity;


import java.io.Serializable;


/**
 * (Backorder)实体类
 *
 * @author makejava
 * @since 10-07 18:43:53
 */
public class PieData implements Serializable {
    private static final long serialVersionUID = -82114219286225122L;


    private int value;

    private String name;

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
