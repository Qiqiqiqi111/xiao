package com.it.controller;

import com.it.entity.Bbsreply;
import com.it.entity.Member;
import com.it.service.BbsreplyService;
import com.it.util.Info;
import org.springframework.web.bind.annotation.*;
import com.it.common.ReturnData;
import com.it.common.page.PageResult;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

/**
 * (Bbsreply)控制层
 *
 * @author makejava
 * @since 11-04 19:11:05
 */
@RestController
@RequestMapping("/bbsreply")
public class BbsreplyController {
    /**
     * 服务对象
     */
    @Resource
    private BbsreplyService bbsreplyService;

    /**
     * 通过主键查询单条数据
     *
     * @param bbsreply 参数对象
     * @return 单条数据
     */
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public ReturnData<Bbsreply> selectOne(Bbsreply bbsreply) {
        Bbsreply result = bbsreplyService.selectById(bbsreply.getId());
        if (result != null) {
            return ReturnData.GET_SUCCESS(result);
        }
        return ReturnData.GET_FAIL();
    }

    /**
     * 新增一条数据
     *
     * @param bbsreply 实体类
     * @return Response对象
     */
    @RequestMapping(value = "insert", method = RequestMethod.POST)
    public ReturnData<Bbsreply> insert(Bbsreply bbsreply, HttpServletRequest request) {
        Member smember = (Member) request.getSession().getAttribute("sessionmember");
        bbsreply.setMemberid(smember.getId());
        bbsreply.setSavetime(Info.getDateStr());
        int result = bbsreplyService.insert(bbsreply);
        if (result > 0) {
            return ReturnData.ADD_SUCCESS();
        }
        return ReturnData.ADD_FAIL();
    }

    /**
     * 修改一条数据
     *
     * @param bbsreply 实体类
     * @return Response对象
     */
    @RequestMapping(value = "update", method = RequestMethod.POST)
    public ReturnData<Bbsreply> update(Bbsreply bbsreply) {
        Bbsreply result = bbsreplyService.update(bbsreply);
        if (result != null) {
            return ReturnData.UPDATE_SUCCESS(result);
        }
        return ReturnData.UPDATE_FAIL();
    }

    /**
     * 删除一条数据
     *
     * @param bbsreply 参数对象
     * @return Response对象
     */
    @RequestMapping(value = "delete", method = RequestMethod.POST)
    public ReturnData<Bbsreply> delete(Bbsreply bbsreply) {
        int result = bbsreplyService.deleteById(bbsreply.getId());
        if (result > 0) {
            return ReturnData.DELETE_SUCCESS();
        }
        return ReturnData.DELETE_FAIL();
    }

    /**
     * 查询全部
     *
     * @return Response对象
     */
    @RequestMapping(value = "selectAll", method = RequestMethod.GET)
    public ReturnData<List<Bbsreply>> selectAll() {
        List<Bbsreply> bbsreplys = bbsreplyService.selectAll();
        if (bbsreplys != null) {
            return ReturnData.GET_SUCCESS(bbsreplys);
        }
        return ReturnData.GET_FAIL();
    }

    /**
     * 分页查询
     *
     * @param start 偏移
     * @param limit 条数
     * @return Response对象
     */
    @RequestMapping(value = "selectPage", method = RequestMethod.POST)
    public ReturnData<PageResult> selectPage(Integer start, Integer limit, Bbsreply bbsreply) {
        PageResult pageResult = bbsreplyService.selectPage(start, limit, bbsreply);
        if (pageResult != null) {
            return ReturnData.GET_SUCCESS(pageResult);
        }
        return ReturnData.GET_FAIL();
    }

}


