package com.it.controller;

import com.it.entity.Msg;
import com.it.service.MsgService;
import com.it.util.Info;
import org.springframework.web.bind.annotation.*;
import com.it.common.ReturnData;
import com.it.common.page.PageResult;

import java.util.List;

import javax.annotation.Resource;

/**
 * (Msg)控制层
 *
 * @author makejava
 * @since 11-06 11:11:03
 */
@RestController
@RequestMapping("/msg")
public class MsgController {
    /**
     * 服务对象
     */
    @Resource
    private MsgService msgService;

    /**
     * 通过主键查询单条数据
     *
     * @param msg 参数对象
     * @return 单条数据
     */
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public ReturnData<Msg> selectOne(Msg msg) {
        Msg result = msgService.selectById(msg.getId());
        if (result != null) {
            return ReturnData.GET_SUCCESS(result);
        }
        return ReturnData.GET_FAIL();
    }

    /**
     * 新增一条数据
     *
     * @param msg 实体类
     * @return Response对象
     */
    @RequestMapping(value = "insert", method = RequestMethod.POST)
    public ReturnData<Msg> insert(Msg msg) {
        msg.setIsread("n");
        msg.setSavetime(Info.getDateStr());
        int result = msgService.insert(msg);
        if (result > 0) {
            return ReturnData.ADD_SUCCESS();
        }
        return ReturnData.ADD_FAIL();
    }

    /**
     * 修改一条数据
     *
     * @param msg 实体类
     * @return Response对象
     */
    @RequestMapping(value = "update", method = RequestMethod.POST)
    public ReturnData<Msg> update(Msg msg) {
        Msg result = msgService.update(msg);
        if (result != null) {
            return ReturnData.UPDATE_SUCCESS(result);
        }
        return ReturnData.UPDATE_FAIL();
    }

    /**
     * 删除一条数据
     *
     * @param msg 参数对象
     * @return Response对象
     */
    @RequestMapping(value = "delete", method = RequestMethod.POST)
    public ReturnData<Msg> delete(Msg msg) {
        int result = msgService.deleteById(msg.getId());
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
    public ReturnData<List<Msg>> selectAll() {
        List<Msg> msgs = msgService.selectAll();
        if (msgs != null) {
            return ReturnData.GET_SUCCESS(msgs);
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
    public ReturnData<PageResult> selectPage(Integer start, Integer limit, Msg msg) {
        PageResult pageResult = msgService.selectPage(start, limit, msg);
        if (pageResult != null) {
            return ReturnData.GET_SUCCESS(pageResult);
        }
        return ReturnData.GET_FAIL();
    }

    @RequestMapping(value = "selectByUser", method = RequestMethod.POST)
    public ReturnData<List<Msg>> selectByUser(Msg msg) {
        List<Msg> msgs = msgService.selectList(msg);
        if (msgs != null) {
            return ReturnData.GET_SUCCESS(msgs);
        }
        return ReturnData.GET_FAIL();
    }

}


