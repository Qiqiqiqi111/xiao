package com.it.controller;

import com.it.entity.Erroqst;
import com.it.service.ErroqstService;
import org.springframework.web.bind.annotation.*;
import com.it.common.ReturnData;
import com.it.common.page.PageResult;

import java.util.List;

import javax.annotation.Resource;

/**
 * (Erroqst)控制层
 *
 * @author makejava
 * @since -03-07 20:45:31
 */
@RestController
@RequestMapping("/erroqst")
public class ErroqstController {
    /**
     * 服务对象
     */
    @Resource
    private ErroqstService erroqstService;

    /**
     * 通过主键查询单条数据
     *
     * @param erroqst 参数对象
     * @return 单条数据
     */
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public ReturnData<Erroqst> selectOne(Erroqst erroqst) {
        Erroqst result = erroqstService.selectById(erroqst.getId());
        if (result != null) {
            return ReturnData.GET_SUCCESS(result);
        }
        return ReturnData.GET_FAIL();
    }

    /**
     * 新增一条数据
     *
     * @param erroqst 实体类
     * @return Response对象
     */
    @RequestMapping(value = "insert", method = RequestMethod.POST)
    public ReturnData<Erroqst> insert(Erroqst erroqst) {
        int result = erroqstService.insert(erroqst);
        if (result > 0) {
            return ReturnData.ADD_SUCCESS();
        }
        return ReturnData.ADD_FAIL();
    }

    /**
     * 修改一条数据
     *
     * @param erroqst 实体类
     * @return Response对象
     */
    @RequestMapping(value = "update", method = RequestMethod.POST)
    public ReturnData<Erroqst> update(Erroqst erroqst) {
        Erroqst result = erroqstService.update(erroqst);
        if (result != null) {
            return ReturnData.UPDATE_SUCCESS(result);
        }
        return ReturnData.UPDATE_FAIL();
    }

    /**
     * 删除一条数据
     *
     * @param erroqst 参数对象
     * @return Response对象
     */
    @RequestMapping(value = "delete", method = RequestMethod.POST)
    public ReturnData<Erroqst> delete(Erroqst erroqst) {
        int result = erroqstService.deleteById(erroqst.getId());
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
    public ReturnData<List<Erroqst>> selectAll() {
        List<Erroqst> erroqsts = erroqstService.selectAll();
        if (erroqsts != null) {
            return ReturnData.GET_SUCCESS(erroqsts);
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
    public ReturnData<PageResult> selectPage(Integer start, Integer limit, Erroqst erroqst) {
        PageResult pageResult = erroqstService.selectPage(start, limit, erroqst);
        if (pageResult != null) {
            return ReturnData.GET_SUCCESS(pageResult);
        }
        return ReturnData.GET_FAIL();
    }

}


