package com.it.controller;

import com.it.entity.Actionrecord;
import com.it.entity.Member;
import com.it.service.ActionrecordService;
import org.springframework.web.bind.annotation.*;
import com.it.common.ReturnData;
import com.it.common.page.PageResult;

import java.util.HashMap;
import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

/**
 * (Actionrecord)控制层
 *
 * @author makejava
 * @since 11-04 13:30:32
 */
@RestController
@RequestMapping("/actionrecord")
public class ActionrecordController {
    /**
     * 服务对象
     */
    @Resource
    private ActionrecordService actionrecordService;

    /**
     * 通过主键查询单条数据
     *
     * @param actionrecord 参数对象
     * @return 单条数据
     */
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public ReturnData<Actionrecord> selectOne(Actionrecord actionrecord) {
        Actionrecord result = actionrecordService.selectById(actionrecord.getId());
        if (result != null) {
            return ReturnData.GET_SUCCESS(result);
        }
        return ReturnData.GET_FAIL();
    }

    /**
     * 新增一条数据
     *
     * @param actionrecord 实体类
     * @return Response对象
     */
    @RequestMapping(value = "insert", method = RequestMethod.POST)
    public ReturnData<Actionrecord> insert(Actionrecord actionrecord) {
        int result = actionrecordService.insert(actionrecord);
        if (result > 0) {
            return ReturnData.ADD_SUCCESS();
        }
        return ReturnData.ADD_FAIL();
    }

    /**
     * 修改一条数据
     *
     * @param actionrecord 实体类
     * @return Response对象
     */
    @RequestMapping(value = "update", method = RequestMethod.POST)
    public ReturnData<Actionrecord> update(Actionrecord actionrecord) {
        Actionrecord result = actionrecordService.update(actionrecord);
        if (result != null) {
            return ReturnData.UPDATE_SUCCESS(result);
        }
        return ReturnData.UPDATE_FAIL();
    }

    /**
     * 删除一条数据
     *
     * @param actionrecord 参数对象
     * @return Response对象
     */
    @RequestMapping(value = "delete", method = RequestMethod.POST)
    public ReturnData<Actionrecord> delete(Actionrecord actionrecord) {
        int result = actionrecordService.deleteById(actionrecord.getId());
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
    @RequestMapping(value = "selectAll", method = RequestMethod.POST)
    public ReturnData<List<Actionrecord>> selectAll(Actionrecord actionrecords) {
        List<Actionrecord> list = actionrecordService.selectList(actionrecords);
        if (actionrecords != null) {
            return ReturnData.GET_SUCCESS(list);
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
    public ReturnData<PageResult> selectPage(Integer start, Integer limit, Actionrecord actionrecord) {
        PageResult pageResult = actionrecordService.selectPage(start, limit, actionrecord);
        if (pageResult != null) {
            return ReturnData.GET_SUCCESS(pageResult);
        }
        return ReturnData.GET_FAIL();
    }


    /**
     * @param actionrecord
     * @return
     */
    @RequestMapping(value = "add", method = RequestMethod.POST)
    public HashMap<String, Object> add(Actionrecord actionrecord, HttpServletRequest request) {
        HashMap<String, Object> res = new HashMap<String, Object>();
        Member smember = (Member) request.getSession().getAttribute("sessionmember");
        if (smember == null) {
            res.put("data", -1);
        } else {
            if (actionrecord.getType() == 0 || actionrecord.getType() == 1 || actionrecord.getType() == 2 || actionrecord.getType() == 3) {
                Actionrecord p = new Actionrecord();
                p.setDataid(actionrecord.getDataid());
                p.setMemberid(smember.getId());
                p.setType(actionrecord.getType());
                List<Actionrecord> list = actionrecordService.selectList(p);
                if (list.size() == 0) {
                    actionrecord.setMemberid(smember.getId());
                    actionrecordService.insert(actionrecord);
                    res.put("data", 0);//插入成功
                } else {
                    res.put("data", 2);//已收藏或点赞，插入失败
                }
            } else {
                actionrecord.setMemberid(smember.getId());
                actionrecordService.insert(actionrecord);
                res.put("data", 0);//插入成功
            }


        }
        return res;
    }

    /**
     * 个人收藏
     *
     * @return
     */
    @RequestMapping(value = "selectFavList", method = RequestMethod.POST)
    public ReturnData<PageResult> selectFavList(Integer start, Integer limit, HttpServletRequest request) {
        Member smember = (Member) request.getSession().getAttribute("sessionmember");
        Actionrecord p = new Actionrecord();
        p.setMemberid(smember.getId());
        p.setType(1);
        PageResult pageResult = actionrecordService.selectPage(start, limit, p);
        if (pageResult != null) {
            return ReturnData.GET_SUCCESS(pageResult);
        }
        return ReturnData.GET_FAIL();
    }

}


