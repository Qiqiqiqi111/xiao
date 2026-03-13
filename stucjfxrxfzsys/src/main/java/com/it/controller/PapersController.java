package com.it.controller;

import com.it.entity.Member;
import com.it.entity.Papers;
import com.it.service.PapersService;
import org.springframework.web.bind.annotation.*;
import com.it.common.ReturnData;
import com.it.common.page.PageResult;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

/**
 * (Papers)控制层
 *
 * @author makejava
 * @since 11-30 13:04:08
 */
@RestController
@RequestMapping("/papers")
public class PapersController {
    /**
     * 服务对象
     */
    @Resource
    private PapersService papersService;

    /**
     * 通过主键查询单条数据
     *
     * @param papers 参数对象
     * @return 单条数据
     */
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public ReturnData<Papers> selectOne(Papers papers) {
        Papers result = papersService.selectById(papers.getId());
        if (result != null) {
            return ReturnData.GET_SUCCESS(result);
        }
        return ReturnData.GET_FAIL();
    }

    /**
     * 新增一条数据
     *
     * @param papers 实体类
     * @return Response对象
     */
    @RequestMapping(value = "insert", method = RequestMethod.POST)
    public ReturnData<Papers> insert(Papers papers) {
        int result = papersService.insert(papers);
        if (result > 0) {
            return ReturnData.ADD_SUCCESS();
        }
        return ReturnData.ADD_FAIL();
    }

    /**
     * 手动组卷 生成试卷
     * @param papers
     * @return
     */
    @RequestMapping(value = "insertForSD", method = RequestMethod.POST)
    public ReturnData<Papers> insertForSD(Papers papers) {
        int result = papersService.insertForSD(papers);
        if (result > 0) {
            return ReturnData.ADD_SUCCESS();
        }
        return ReturnData.ADD_FAIL();
    }

    /**
     * 修改一条数据
     *
     * @param papers 实体类
     * @return Response对象
     */
    @RequestMapping(value = "update", method = RequestMethod.POST)
    public ReturnData<Papers> update(Papers papers) {
        Papers result = papersService.update(papers);
        if (result != null) {
            return ReturnData.UPDATE_SUCCESS(result);
        }
        return ReturnData.UPDATE_FAIL();
    }

    /**
     * 删除一条数据
     *
     * @param papers 参数对象
     * @return Response对象
     */
    @RequestMapping(value = "delete", method = RequestMethod.POST)
    public ReturnData<Papers> delete(Papers papers) {
        int result = papersService.deleteById(papers.getId());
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
    public ReturnData<List<Papers>> selectAll() {
        List<Papers> paperss = papersService.selectAll();
        if (paperss != null) {
            return ReturnData.GET_SUCCESS(paperss);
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
    public ReturnData<PageResult> selectPage(Integer start, Integer limit, Papers papers) {
        PageResult pageResult = papersService.selectPage(start, limit, papers);
        if (pageResult != null) {
            return ReturnData.GET_SUCCESS(pageResult);
        }
        return ReturnData.GET_FAIL();
    }


    /**
     * 分页查询 通过专业查询所有课程下的考试
     *
     * @param start 偏移
     * @param limit 条数
     * @return Response对象
     */
    @RequestMapping(value = "selectPapersByMajorid", method = RequestMethod.POST)
    public ReturnData<PageResult> selectPapersByMajorid(Integer start, Integer limit, Papers papers,HttpServletRequest request) {
        Member smember = (Member)request.getSession().getAttribute("sessionmember");
        papers.setStudentid(smember.getId());
//        papers.setMajorsid(smember.getMajorsid());
        PageResult pageResult = papersService.selectPapersByMajorid(start, limit, papers,smember);
        if (pageResult != null) {
            return ReturnData.GET_SUCCESS(pageResult);
        }
        return ReturnData.GET_FAIL();
    }

}


