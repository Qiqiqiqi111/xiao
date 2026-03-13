package com.it.controller;

import com.it.entity.Actionrecord;
import com.it.entity.Coursewares;
import com.it.entity.Member;
import com.it.entity.Sysuser;
import com.it.service.CoursewaresService;
import org.springframework.web.bind.annotation.*;
import com.it.common.ReturnData;
import com.it.common.page.PageResult;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

/**
 * (Coursewares)控制层
 *
 * @author makejava
 * @since 08-26 14:34:39
 */
@RestController
@RequestMapping("/coursewares")
public class CoursewaresController {
    /**
     * 服务对象
     */
    @Resource
    private CoursewaresService coursewaresService;

    /**
     * 通过主键查询单条数据
     *
     * @param coursewares 参数对象
     * @return 单条数据
     */
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public ReturnData<Coursewares> selectOne(Coursewares coursewares) {
        Coursewares result = coursewaresService.selectById(coursewares.getId());
        if (result != null) {
            return ReturnData.GET_SUCCESS(result);
        }
        return ReturnData.GET_FAIL();
    }

    /**
     * 新增一条数据
     *
     * @param coursewares 实体类
     * @return Response对象
     */
    @RequestMapping(value = "insert", method = RequestMethod.POST)
    public ReturnData<Coursewares> insert(Coursewares coursewares,HttpServletRequest request) {
        Sysuser admin = (Sysuser)request.getSession().getAttribute("admin");
        coursewares.setTeacherid(admin.getId());
        int result = coursewaresService.insert(coursewares);
        if (result > 0) {
            return ReturnData.ADD_SUCCESS();
        }
        return ReturnData.ADD_FAIL();
    }

    /**
     * 修改一条数据
     *
     * @param coursewares 实体类
     * @return Response对象
     */
    @RequestMapping(value = "update", method = RequestMethod.POST)
    public ReturnData<Coursewares> update(Coursewares coursewares) {
        Coursewares result = coursewaresService.update(coursewares);
        if (result != null) {
            return ReturnData.UPDATE_SUCCESS(result);
        }
        return ReturnData.UPDATE_FAIL();
    }

    /**
     * 删除一条数据
     *
     * @param coursewares 参数对象
     * @return Response对象
     */
    @RequestMapping(value = "delete", method = RequestMethod.POST)
    public ReturnData<Coursewares> delete(Coursewares coursewares) {
        int result = coursewaresService.deleteById(coursewares.getId());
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
    public ReturnData<List<Coursewares>> selectAll() {
        List<Coursewares> coursewaress = coursewaresService.selectAll();
        if (coursewaress != null) {
            return ReturnData.GET_SUCCESS(coursewaress);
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
    public ReturnData<PageResult> selectPage(Integer start, Integer limit, Coursewares coursewares,HttpServletRequest request) {
//        Sysuser admin = (Sysuser)request.getSession().getAttribute("admin");
//        if(admin != null &&admin.getRoleid() != 1){
//            coursewares.setTeacherid(admin.getId());
//        }
        PageResult pageResult = coursewaresService.selectPage(start, limit, coursewares);
        if (pageResult != null) {
            return ReturnData.GET_SUCCESS(pageResult);
        }
        return ReturnData.GET_FAIL();
    }


    /**
     * 增加关注度
     * @param id
     * @return
     */
    @RequestMapping(value = "loveNumAdd", method = RequestMethod.POST)
    public ReturnData<Coursewares> loveNumAdd(int id) {
        Coursewares coursewares = coursewaresService.selectById(id);
        coursewares.setLovenum(coursewares.getLovenum() + 1);
        Coursewares result = coursewaresService.update(coursewares);
        if (result != null) {
            return ReturnData.UPDATE_SUCCESS(result);
        }
        return ReturnData.UPDATE_FAIL();
    }



    /**
     * 分页查询 通过专业查询作业
     *
     * @param start 偏移
     * @param limit 条数
     * @return Response对象
     */
    @RequestMapping(value = "selectPageByMajorid", method = RequestMethod.POST)
    public ReturnData<PageResult> selectPageByMajorid(Integer start, Integer limit, Coursewares coursewares,HttpServletRequest request) {
        Member smember = (Member)request.getSession().getAttribute("sessionmember");
//        coursewares.setMajorsid(smember.getMajorsid());
        coursewares.setType(3);
        PageResult pageResult = coursewaresService.selectPageByMajorid(start, limit, coursewares,smember);
        if (pageResult != null) {
            return ReturnData.GET_SUCCESS(pageResult);
        }
        return ReturnData.GET_FAIL();
    }


    //查询任务完成情况
    @RequestMapping(value = "selectTaskWCQK", method = RequestMethod.POST)
    public ReturnData<List<Member>> selectTaskWCQK(Member member) {
        List<Member> members = coursewaresService.selectTaskWCQK(member);
        if (members != null) {
            return ReturnData.GET_SUCCESS(members);
        }
        return ReturnData.GET_FAIL();
    }

}


