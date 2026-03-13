package com.it.controller;

import com.it.entity.Jbtimudt;
import com.it.service.JbtimudtService;
import org.springframework.web.bind.annotation.*;
import com.it.common.ReturnData;
import com.it.common.page.PageResult;

import java.util.List;

import javax.annotation.Resource;

/**
 * (Jbtimudt)控制层
 *
 * @author makejava
 * @since
 */
@RestController
@RequestMapping("/jbtimudt")
public class JbtimudtController {
    /**
     * 服务对象
     */
    @Resource
    private JbtimudtService jbtimudtService;

    /**
     * 通过主键查询单条数据
     *
     * @param jbtimudt 参数对象
     * @return 单条数据
     */
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public ReturnData<Jbtimudt> selectOne(Jbtimudt jbtimudt) {
        Jbtimudt result = jbtimudtService.selectById(jbtimudt.getId());
        if (result != null) {
            return ReturnData.GET_SUCCESS(result);
        }
        return ReturnData.GET_FAIL();
    }

    /**
     * 新增一条数据
     *
     * @param jbtimudt 实体类
     * @return Response对象
     */
    @RequestMapping(value = "insert", method = RequestMethod.POST)
    public ReturnData<Jbtimudt> insert(Jbtimudt jbtimudt) {
        int result = jbtimudtService.insert(jbtimudt);
        if (result > 0) {
            return ReturnData.ADD_SUCCESS();
        }
        return ReturnData.ADD_FAIL();
    }

    /**
     * 修改一条数据
     *
     * @param jbtimudt 实体类
     * @return Response对象
     */
    @RequestMapping(value = "update", method = RequestMethod.POST)
    public ReturnData<Jbtimudt> update(Jbtimudt jbtimudt) {
        Jbtimudt result = jbtimudtService.update(jbtimudt);
        if (result != null) {
            return ReturnData.UPDATE_SUCCESS(result);
        }
        return ReturnData.UPDATE_FAIL();
    }

    /**
     * 删除一条数据
     *
     * @param jbtimudt 参数对象
     * @return Response对象
     */
    @RequestMapping(value = "delete", method = RequestMethod.POST)
    public ReturnData<Jbtimudt> delete(Jbtimudt jbtimudt) {
        int result = jbtimudtService.deleteById(jbtimudt.getId());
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
    public ReturnData<List<Jbtimudt>> selectAll() {
        List<Jbtimudt> jbtimudts = jbtimudtService.selectAll();
        if (jbtimudts != null) {
            return ReturnData.GET_SUCCESS(jbtimudts);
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
    public ReturnData<PageResult> selectPage(Integer start, Integer limit, Jbtimudt jbtimudt) {
        PageResult pageResult = jbtimudtService.selectPage(start, limit, jbtimudt);
        if (pageResult != null) {
            return ReturnData.GET_SUCCESS(pageResult);
        }
        return ReturnData.GET_FAIL();
    }

}


