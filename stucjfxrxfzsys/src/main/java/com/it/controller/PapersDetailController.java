package com.it.controller;

import com.it.entity.PapersDetail;
import com.it.service.PapersDetailService;
import org.springframework.web.bind.annotation.*;
import com.it.common.ReturnData;
import com.it.common.page.PageResult;

import java.util.List;

import javax.annotation.Resource;

/**
 * (PapersDetail)控制层
 *
 * @author makejava
 * @since 11-30 14:50:19
 */
@RestController
@RequestMapping("/papersDetail")
public class PapersDetailController {
    /**
     * 服务对象
     */
    @Resource
    private PapersDetailService papersDetailService;

    /**
     * 通过主键查询单条数据
     *
     * @param papersDetail 参数对象
     * @return 单条数据
     */
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public ReturnData<PapersDetail> selectOne(PapersDetail papersDetail) {
        PapersDetail result = papersDetailService.selectById(papersDetail.getId());
        if (result != null) {
            return ReturnData.GET_SUCCESS(result);
        }
        return ReturnData.GET_FAIL();
    }

    /**
     * 新增一条数据
     *
     * @param papersDetail 实体类
     * @return Response对象
     */
    @RequestMapping(value = "insert", method = RequestMethod.POST)
    public ReturnData<PapersDetail> insert(PapersDetail papersDetail) {
        int result = papersDetailService.insert(papersDetail);
        if (result > 0) {
            return ReturnData.ADD_SUCCESS();
        }
        return ReturnData.ADD_FAIL();
    }

    /**
     * 修改一条数据
     *
     * @param papersDetail 实体类
     * @return Response对象
     */
    @RequestMapping(value = "update", method = RequestMethod.POST)
    public ReturnData<PapersDetail> update(PapersDetail papersDetail) {
        PapersDetail result = papersDetailService.update(papersDetail);
        if (result != null) {
            return ReturnData.UPDATE_SUCCESS(result);
        }
        return ReturnData.UPDATE_FAIL();
    }

    /**
     * 删除一条数据
     *
     * @param papersDetail 参数对象
     * @return Response对象
     */
    @RequestMapping(value = "delete", method = RequestMethod.POST)
    public ReturnData<PapersDetail> delete(PapersDetail papersDetail) {
        int result = papersDetailService.deleteById(papersDetail.getId());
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
    public ReturnData<List<PapersDetail>> selectAll() {
        List<PapersDetail> papersDetails = papersDetailService.selectAll();
        if (papersDetails != null) {
            return ReturnData.GET_SUCCESS(papersDetails);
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
    public ReturnData<PageResult> selectPage(Integer start, Integer limit, PapersDetail papersDetail) {
        PageResult pageResult = papersDetailService.selectPage(start, limit, papersDetail);
        if (pageResult != null) {
            return ReturnData.GET_SUCCESS(pageResult);
        }
        return ReturnData.GET_FAIL();
    }

}


