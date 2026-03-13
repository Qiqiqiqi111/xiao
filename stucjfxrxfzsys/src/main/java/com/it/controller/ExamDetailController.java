package com.it.controller;

import com.it.entity.ExamDetail;
import com.it.service.ExamDetailService;
import org.springframework.web.bind.annotation.*;
import com.it.common.ReturnData;
import com.it.common.page.PageResult;

import java.util.List;

import javax.annotation.Resource;

/**
 * (ExamDetail)控制层
 *
 * @author makejava
 * @since 12-03 13:11:35
 */
@RestController
@RequestMapping("/examDetail")
public class ExamDetailController {
    /**
     * 服务对象
     */
    @Resource
    private ExamDetailService examDetailService;

    /**
     * 通过主键查询单条数据
     *
     * @param examDetail 参数对象
     * @return 单条数据
     */
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public ReturnData<ExamDetail> selectOne(ExamDetail examDetail) {
        ExamDetail result = examDetailService.selectById(examDetail.getId());
        if (result != null) {
            return ReturnData.GET_SUCCESS(result);
        }
        return ReturnData.GET_FAIL();
    }

    /**
     * 新增一条数据
     *
     * @param examDetail 实体类
     * @return Response对象
     */
    @RequestMapping(value = "insert", method = RequestMethod.POST)
    public ReturnData<ExamDetail> insert(ExamDetail examDetail) {
        int result = examDetailService.insert(examDetail);
        if (result > 0) {
            return ReturnData.ADD_SUCCESS();
        }
        return ReturnData.ADD_FAIL();
    }

    /**
     * 修改一条数据
     *
     * @param examDetail 实体类
     * @return Response对象
     */
    @RequestMapping(value = "update", method = RequestMethod.POST)
    public ReturnData<ExamDetail> update(ExamDetail examDetail) {
        ExamDetail result = examDetailService.update(examDetail);
        if (result != null) {
            return ReturnData.UPDATE_SUCCESS(result);
        }
        return ReturnData.UPDATE_FAIL();
    }

    /**
     * 删除一条数据
     *
     * @param examDetail 参数对象
     * @return Response对象
     */
    @RequestMapping(value = "delete", method = RequestMethod.POST)
    public ReturnData<ExamDetail> delete(ExamDetail examDetail) {
        int result = examDetailService.deleteById(examDetail.getId());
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
    public ReturnData<List<ExamDetail>> selectAll() {
        List<ExamDetail> examDetails = examDetailService.selectAll();
        if (examDetails != null) {
            return ReturnData.GET_SUCCESS(examDetails);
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
    public ReturnData<PageResult> selectPage(Integer start, Integer limit, ExamDetail examDetail) {
        PageResult pageResult = examDetailService.selectPage(start, limit, examDetail);
        if (pageResult != null) {
            return ReturnData.GET_SUCCESS(pageResult);
        }
        return ReturnData.GET_FAIL();
    }

}


