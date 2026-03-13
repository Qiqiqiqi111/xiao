package com.it.controller;

import com.it.entity.Bbs;
import com.it.entity.Member;
import com.it.service.BbsService;
import com.it.util.Info;
import org.springframework.web.bind.annotation.*;
import com.it.common.ReturnData;
import com.it.common.page.PageResult;

import java.util.HashMap;
import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

/**
 * (Bbs)控制层
 *
 * @author makejava
 * @since 11-04 17:39:19
 */
@RestController
@RequestMapping("/bbs")
public class BbsController {
    /**
     * 服务对象
     */
    @Resource
    private BbsService bbsService;

    /**
     * 通过主键查询单条数据
     *
     * @param bbs 参数对象
     * @return 单条数据
     */
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public ReturnData<Bbs> selectOne(Bbs bbs) {
        Bbs result = bbsService.selectById(bbs.getId());
        if (result != null) {
            return ReturnData.GET_SUCCESS(result);
        }
        return ReturnData.GET_FAIL();
    }

    /**
     * 新增一条数据
     *
     * @param bbs 实体类
     * @return Response对象
     */
    @RequestMapping(value = "insert", method = RequestMethod.POST)
    public ReturnData<Bbs> insert(Bbs bbs, HttpServletRequest request) {
        Member smember = (Member) request.getSession().getAttribute("sessionmember");
        bbs.setMemberid(smember.getId());
        bbs.setSavetime(Info.getDateStr());
        int result = bbsService.insert(bbs);
        if (result > 0) {
            return ReturnData.ADD_SUCCESS();
        }
        return ReturnData.ADD_FAIL();
    }

    /**
     * 修改一条数据
     *
     * @param bbs 实体类
     * @return Response对象
     */
    @RequestMapping(value = "update", method = RequestMethod.POST)
    public ReturnData<Bbs> update(Bbs bbs) {
        Bbs result = bbsService.update(bbs);
        if (result != null) {
            return ReturnData.UPDATE_SUCCESS(result);
        }
        return ReturnData.UPDATE_FAIL();
    }

    /**
     * 删除一条数据
     *
     * @param bbs 参数对象
     * @return Response对象
     */
    @RequestMapping(value = "delete", method = RequestMethod.POST)
    public ReturnData<Bbs> delete(Bbs bbs) {
        int result = bbsService.deleteById(bbs.getId());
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
    public ReturnData<List<Bbs>> selectAll() {
        List<Bbs> bbss = bbsService.selectAll();
        if (bbss != null) {
            return ReturnData.GET_SUCCESS(bbss);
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
    public ReturnData<PageResult> selectPage(Integer start, Integer limit, Bbs bbs) {
        PageResult pageResult = bbsService.selectPage(start, limit, bbs);
        if (pageResult != null) {
            return ReturnData.GET_SUCCESS(pageResult);
        }
        return ReturnData.GET_FAIL();
    }



    @RequestMapping(value = "getHotBbs", method = RequestMethod.POST)
    public ReturnData<List<Bbs>> getHotBbs() {
        List<Bbs> bbss = bbsService.selectHotBbbsList();
        if (bbss != null) {
            return ReturnData.GET_SUCCESS(bbss);
        }
        return ReturnData.GET_FAIL();
    }

    @RequestMapping(value = "selectCount", method = RequestMethod.POST)
    public HashMap<String, Object> selectCount() {
        HashMap<String, Object> res = new HashMap<String, Object>();
        int count = bbsService.count();
        res.put("data",count);
        return res;
    }

}


