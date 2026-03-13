package com.it.entity;


import java.io.Serializable;
import java.util.List;

import lombok.Data;

/**
 * (Bbsreply)实体类
 *
 * @author makejava
 * @since 11-04 19:11:06
 */
@Data
public class Bbsreply implements Serializable {
    private static final long serialVersionUID = -69745802608282804L;

    private Integer id;
    /**
     * 回复内容
     */
    private String content;
    /**
     * 主题ID
     */
    private Integer bbsid;
    /**
     * 父级ID
     */
    private Integer fid;
    /**
     * 用户ID
     */
    private Integer memberid;
    /**
     * 回复时间
     */
    private String savetime;

    private Member member;

    private List<Bbsreply> sreplyList;//子回复


}
