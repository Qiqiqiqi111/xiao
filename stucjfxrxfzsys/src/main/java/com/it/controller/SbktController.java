package com.it.controller;

import com.it.entity.Sbkt;
import com.it.service.CoursesService;
import com.it.service.SbktService;
import org.springframework.web.bind.annotation.*;
import com.it.common.ReturnData;
import com.it.common.page.PageResult;

import java.util.List;

import javax.annotation.Resource;

/**
 * (Sbkt)控制层
 *
 * @author makejava
 * @since
 */
@RestController
@RequestMapping("/sbkt")
public class SbktController {
    /**
     * 服务对象
     */
    @Resource
    private SbktService sbktService;



    /**
     * 通过主键查询单条数据
     *
     * @param sbkt 参数对象
     * @return 单条数据
     */
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public ReturnData<Sbkt> selectOne(Sbkt sbkt) {
        Sbkt result = sbktService.selectById(sbkt.getId());
        if (result != null) {
            return ReturnData.GET_SUCCESS(result);
        }
        return ReturnData.GET_FAIL();
    }

    /**
     * 新增一条数据
     *
     * @param sbkt 实体类
     * @return Response对象
     */
    @RequestMapping(value = "insert", method = RequestMethod.POST)
    public ReturnData<Sbkt> insert(Sbkt sbkt) {
        int result = sbktService.insert(sbkt);
        if (result > 0) {
            return ReturnData.ADD_SUCCESS();
        }
        return ReturnData.ADD_FAIL();
    }

    /**
     * 修改一条数据
     *
     * @param sbkt 实体类
     * @return Response对象
     */
    @RequestMapping(value = "update", method = RequestMethod.POST)
    public ReturnData<Sbkt> update(Sbkt sbkt) {
        Sbkt result = sbktService.update(sbkt);
        if (result != null) {
            return ReturnData.UPDATE_SUCCESS(result);
        }
        return ReturnData.UPDATE_FAIL();
    }

    /**
     * 删除一条数据
     *
     * @param sbkt 参数对象
     * @return Response对象
     */
    @RequestMapping(value = "delete", method = RequestMethod.POST)
    public ReturnData<Sbkt> delete(Sbkt sbkt) {
        int result = sbktService.deleteById(sbkt.getId());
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
    public ReturnData<List<Sbkt>> selectAll() {
        List<Sbkt> sbkts = sbktService.selectAll();
        if (sbkts != null) {
            return ReturnData.GET_SUCCESS(sbkts);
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
    public ReturnData<PageResult> selectPage(Integer start, Integer limit, Sbkt sbkt) {
        PageResult pageResult = sbktService.selectPage(start, limit, sbkt);
        if (pageResult != null) {
            return ReturnData.GET_SUCCESS(pageResult);
        }
        return ReturnData.GET_FAIL();
    }

}


