package com.it.entity;


import java.io.Serializable;

import lombok.Data;

/**
 * (Jbtimudt)实体类
 *
 * @author makejava
 * @since 2024-04-21 19:52:23
 */
@Data
public class Jbtimudt implements Serializable {
    private static final long serialVersionUID = -68405923585865002L;

    private Integer id;

    private Integer jbtmid;

    private String note;

    private Integer memberid;

    private String reply;

    private Member member;
    private Jbtimu jbtimu;


}
