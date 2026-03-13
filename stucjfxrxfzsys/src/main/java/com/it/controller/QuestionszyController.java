package com.it.controller;

import com.it.entity.Questions;
import com.it.entity.Questionszy;
import com.it.service.QuestionsService;
import com.it.service.QuestionszyService;
import org.springframework.web.bind.annotation.*;
import com.it.common.ReturnData;
import com.it.common.page.PageResult;

import java.util.List;

import javax.annotation.Resource;

/**
 * (Questionszy)控制层
 *
 * @author makejava
 * @since
 */
@RestController
@RequestMapping("/questionszy")
public class QuestionszyController {
    /**
     * 服务对象
     */
    @Resource
    private QuestionszyService questionszyService;
    @Resource
    private QuestionsService questionsService;
    /**
     * 通过主键查询单条数据
     *
     * @param questionszy 参数对象
     * @return 单条数据
     */
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public ReturnData<Questionszy> selectOne(Questionszy questionszy) {
        Questionszy result = questionszyService.selectById(questionszy.getId());
        if (result != null) {
            return ReturnData.GET_SUCCESS(result);
        }
        return ReturnData.GET_FAIL();
    }

    /**
     * 新增一条数据
     *
     * @param questionszy 实体类
     * @return Response对象
     */
    @RequestMapping(value = "insert", method = RequestMethod.POST)
    public ReturnData<Questionszy> insert(Questionszy questionszy) {
        Questions questions = questionsService.selectById(questionszy.getQuestionsid());
        questionszy.setTeacherid(questions.getTeacherid());
        int result = questionszyService.insert(questionszy);
        if (result > 0) {
            return ReturnData.ADD_SUCCESS();
        }
        return ReturnData.ADD_FAIL();
    }

    /**
     * 修改一条数据
     *
     * @param questionszy 实体类
     * @return Response对象
     */
    @RequestMapping(value = "update", method = RequestMethod.POST)
    public ReturnData<Questionszy> update(Questionszy questionszy) {
        Questionszy result = questionszyService.update(questionszy);
        if (result != null) {
            return ReturnData.UPDATE_SUCCESS(result);
        }
        return ReturnData.UPDATE_FAIL();
    }

    /**
     * 删除一条数据
     *
     * @param questionszy 参数对象
     * @return Response对象
     */
    @RequestMapping(value = "delete", method = RequestMethod.POST)
    public ReturnData<Questionszy> delete(Questionszy questionszy) {
        int result = questionszyService.deleteById(questionszy.getId());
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
    public ReturnData<List<Questionszy>> selectAll() {
        List<Questionszy> questionszys = questionszyService.selectAll();
        if (questionszys != null) {
            return ReturnData.GET_SUCCESS(questionszys);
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
    public ReturnData<PageResult> selectPage(Integer start, Integer limit, Questionszy questionszy) {
        PageResult pageResult = questionszyService.selectPage(start, limit, questionszy);
        if (pageResult != null) {
            return ReturnData.GET_SUCCESS(pageResult);
        }
        return ReturnData.GET_FAIL();
    }

}


