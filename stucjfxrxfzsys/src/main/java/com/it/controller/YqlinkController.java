package com.it.controller;

import com.it.entity.Yqlink;
import com.it.service.YqlinkService;
import org.springframework.web.bind.annotation.*;
import com.it.common.ReturnData;
import com.it.common.page.PageResult;

import java.util.List;

import javax.annotation.Resource;

/**
 * (Yqlink)控制层
 *
 * @author makejava
 * @since 11-02 12:20:12
 */
@RestController
@RequestMapping("/yqlink")
public class YqlinkController {
    /**
     * 服务对象
     */
    @Resource
    private YqlinkService yqlinkService;

    /**
     * 通过主键查询单条数据
     *
     * @param yqlink 参数对象
     * @return 单条数据
     */
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public ReturnData<Yqlink> selectOne(Yqlink yqlink) {
        Yqlink result = yqlinkService.selectById(yqlink.getId());
        if (result != null) {
            return ReturnData.GET_SUCCESS(result);
        }
        return ReturnData.GET_FAIL();
    }

    /**
     * 新增一条数据
     *
     * @param yqlink 实体类
     * @return Response对象
     */
    @RequestMapping(value = "insert", method = RequestMethod.POST)
    public ReturnData<Yqlink> insert(Yqlink yqlink) {
        int result = yqlinkService.insert(yqlink);
        if (result > 0) {
            return ReturnData.ADD_SUCCESS();
        }
        return ReturnData.ADD_FAIL();
    }

    /**
     * 修改一条数据
     *
     * @param yqlink 实体类
     * @return Response对象
     */
    @RequestMapping(value = "update", method = RequestMethod.POST)
    public ReturnData<Yqlink> update(Yqlink yqlink) {
        Yqlink result = yqlinkService.update(yqlink);
        if (result != null) {
            return ReturnData.UPDATE_SUCCESS(result);
        }
        return ReturnData.UPDATE_FAIL();
    }

    /**
     * 删除一条数据
     *
     * @param yqlink 参数对象
     * @return Response对象
     */
    @RequestMapping(value = "delete", method = RequestMethod.POST)
    public ReturnData<Yqlink> delete(Yqlink yqlink) {
        int result = yqlinkService.deleteById(yqlink.getId());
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
    public ReturnData<List<Yqlink>> selectAll() {
        List<Yqlink> yqlinks = yqlinkService.selectAll();
        if (yqlinks != null) {
            return ReturnData.GET_SUCCESS(yqlinks);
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
    public ReturnData<PageResult> selectPage(Integer start, Integer limit, Yqlink yqlink) {
        PageResult pageResult = yqlinkService.selectPage(start, limit, yqlink);
        if (pageResult != null) {
            return ReturnData.GET_SUCCESS(pageResult);
        }
        return ReturnData.GET_FAIL();
    }

}


