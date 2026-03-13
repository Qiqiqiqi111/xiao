package com.it.controller;

import com.it.entity.Jbtimu;
import com.it.entity.Jbtimudt;
import com.it.entity.Member;
import com.it.service.JbtimuService;
import com.it.service.JbtimudtService;
import com.it.service.MemberService;
import com.it.util.Info;
import org.springframework.web.bind.annotation.*;
import com.it.common.ReturnData;
import com.it.common.page.PageResult;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * (Jbtimu)控制层
 *
 * @author makejava
 * @since
 */
@RestController
@RequestMapping("/jbtimu")
public class JbtimuController {
    /**
     * 服务对象
     */
    @Resource
    private JbtimuService jbtimuService;
    @Resource
    private JbtimudtService jbtimudtService;
    @Resource
    private MemberService memberService;

    /**
     * 通过主键查询单条数据
     *
     * @param jbtimu 参数对象
     * @return 单条数据
     */
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public ReturnData<Jbtimu> selectOne(Jbtimu jbtimu) {
        Jbtimu result = jbtimuService.selectById(jbtimu.getId());
        if (result != null) {
            return ReturnData.GET_SUCCESS(result);
        }
        return ReturnData.GET_FAIL();
    }

    /**
     * 新增一条数据
     *
     * @param jbtimu 实体类
     * @return Response对象
     */
    @RequestMapping(value = "insert", method = RequestMethod.POST)
    public ReturnData<Jbtimu> insert(Jbtimu jbtimu) {
        int result = jbtimuService.insert(jbtimu);
        if (result > 0) {
            return ReturnData.ADD_SUCCESS();
        }
        return ReturnData.ADD_FAIL();
    }

    /**
     * 修改一条数据
     *
     * @param jbtimu 实体类
     * @return Response对象
     */
    @RequestMapping(value = "update", method = RequestMethod.POST)
    public ReturnData<Jbtimu> update(Jbtimu jbtimu) {
        Jbtimu result = jbtimuService.update(jbtimu);
        if (result != null) {
            return ReturnData.UPDATE_SUCCESS(result);
        }
        return ReturnData.UPDATE_FAIL();
    }

    /**
     * 删除一条数据
     *
     * @param jbtimu 参数对象
     * @return Response对象
     */
    @RequestMapping(value = "delete", method = RequestMethod.POST)
    public ReturnData<Jbtimu> delete(Jbtimu jbtimu) {
        int result = jbtimuService.deleteById(jbtimu.getId());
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
    public ReturnData<List<Jbtimu>> selectAll() {
        List<Jbtimu> jbtimus = jbtimuService.selectAll();
        if (jbtimus != null) {
            return ReturnData.GET_SUCCESS(jbtimus);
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
    public ReturnData<PageResult> selectPage(Integer start, Integer limit, Jbtimu jbtimu) {
        PageResult pageResult = jbtimuService.selectPage(start, limit, jbtimu);
        if (pageResult != null) {
            return ReturnData.GET_SUCCESS(pageResult);
        }
        return ReturnData.GET_FAIL();
    }


    @ResponseBody
    @RequestMapping("exportDt")
    public void exportDt(HttpServletRequest request, HttpServletResponse response) {
        String jbtmid = request.getParameter("jbtmid");
        List<List> list1 = new ArrayList();
        Jbtimudt mem = new Jbtimudt();
        mem.setJbtmid(Integer.valueOf(jbtmid));
        List<Jbtimudt> list = jbtimudtService.selectList(mem);
        int i = 0;
        for (Jbtimudt jbtimudt : list) {
            i++;
            Jbtimu jbtimu = jbtimuService.selectById(jbtimudt.getJbtmid());
            Member member = memberService.selectById(jbtimudt.getMemberid());
            List mlist = new ArrayList();
            mlist.add(i);
            mlist.add(jbtimu.getTitle());
            mlist.add(jbtimudt.getNote());
            mlist.add(jbtimudt.getReply()==null ?"":jbtimudt.getReply());
            mlist.add(member.getTname());
            list1.add(mlist);
        }
        String[] pros = {"序号", "题目", "学生解答", "老师批阅", "答题学生"};
        Info.writeExcel(request.getRealPath("/upload/") + "/jbtimudt.xls", pros, list1, request, response);
    }

}


