package com.it.controller;

import com.it.common.ReturnData;
import com.it.common.page.PageResult;
import com.it.entity.Erroqst;
import com.it.entity.Member;
import com.it.entity.Questions;
import com.it.service.ErroqstService;
import com.it.service.MemberService;
import com.it.util.ExcelUtil;
import com.it.util.Info;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * (Member)控制层
 *
 * @author makejava
 * @since 10-19 10:58:19
 */
@RestController
@RequestMapping("/member")
public class MemberController {
    /**
     * 服务对象
     */
    @Resource
    private MemberService memberService;


    @Resource
    private ErroqstService erroqstService;

    /**
     * 通过主键查询单条数据
     *
     * @param member 参数对象
     * @return 单条数据
     */
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public ReturnData<Member> selectOne(Member member) {
        Member result = memberService.selectById(member.getId());
        if (result != null) {
            return ReturnData.GET_SUCCESS(result);
        }
        return ReturnData.GET_FAIL();
    }

    /**
     * 新增一条数据
     *
     * @param member 实体类
     * @return Response对象
     */
    @RequestMapping(value = "insert", method = RequestMethod.POST)
    public ReturnData<Member> insert(Member member) {
        int result = memberService.insert(member);
        if (result > 0) {
            return ReturnData.ADD_SUCCESS();
        }
        return ReturnData.ADD_FAIL();
    }

    /**
     * 修改一条数据
     *
     * @param member 实体类
     * @return Response对象
     */
    @RequestMapping(value = "update", method = RequestMethod.POST)
    public ReturnData<Member> update(Member member) {
        Member result = memberService.update(member);
        if (result != null) {
            return ReturnData.UPDATE_SUCCESS(result);
        }
        return ReturnData.UPDATE_FAIL();
    }

    /**
     * 删除一条数据
     *
     * @param member 参数对象
     * @return Response对象
     */
    @RequestMapping(value = "delete", method = RequestMethod.POST)
    public ReturnData<Member> delete(Member member) {
        member.setDelstatus(1);
        Member result = memberService.update(member);
        if (result != null) {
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
    public ReturnData<List<Member>> selectAll() {
        List<Member> members = memberService.selectAll();
        if (members != null) {
            return ReturnData.GET_SUCCESS(members);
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
    public ReturnData<PageResult> selectPage(Integer start, Integer limit, Member member) {
        PageResult pageResult = memberService.selectPage(start, limit, member);
        if (pageResult != null) {
            return ReturnData.GET_SUCCESS(pageResult);
        }
        return ReturnData.GET_FAIL();
    }


    /**
     * 验证用户名唯一性
     *
     * @param member
     * @return
     */
    @ResponseBody
    @RequestMapping(value = "checkMembername", method = RequestMethod.POST)
    public HashMap<String, Object> checkMembername(Member member) {
        HashMap<String, Object> res = new HashMap<String, Object>();
        HashMap<String, String> map = new HashMap<String, String>();
        List<Member> members = memberService.selectList(member);
        if (members.size() == 0) {
            res.put("data", 200);
        } else {
            res.put("data", 400);
        }
        return res;
    }

    /**
     * 用户登录
     *
     * @param member
     * @param request
     * @return
     */
    @ResponseBody
    @RequestMapping(value = "Login", method = RequestMethod.POST)
    public HashMap<String, Object> Login(Member member, HttpServletRequest request) {
        HashMap<String, Object> res = new HashMap<String, Object>();
        HashMap<String, String> map = new HashMap<String, String>();
        List<Member> list = memberService.selectList(member);
        if (list.size() == 0) {
            res.put("data", "");
            res.put("code", 400);
        } else {
            res.put("data", list.get(0));
            res.put("code", 200);
            request.getSession().setAttribute("sessionmember", list.get(0));
        }
        return res;
    }

    /**
     * 判断用户是否登录
     *
     * @param member
     * @param request
     * @return
     */
    @RequestMapping(value = "checkMember", method = RequestMethod.POST)
    public ReturnData<Member> checkMember(Member member, HttpServletRequest request) {
        Member smember = (Member) request.getSession().getAttribute("sessionmember");
        String zql = "0";
        System.out.println(smember != null);
        if (smember != null) {
            DecimalFormat df = new DecimalFormat("#.00");
            Erroqst erroqst = new Erroqst();
            erroqst.setMemberid(smember.getId());
            List<Erroqst> erroqstList = erroqstService.selectList(erroqst);
            int allnum = 0;
            int truenum = 0;
            for (Erroqst erroqst1 : erroqstList) {
                if (erroqst1.getIstrue().equals("y")) {
                    truenum++;
                }
            }
            allnum = erroqstList.size();
            if (allnum > 0) {
                double a = Double.valueOf(truenum) / Double.valueOf(allnum);
                zql = df.format(a * 100);
            }
            smember.setZql(zql + "%");
        }
        if (smember != null) {
            Member result = memberService.selectById(smember.getId());
            result.setZql(zql + "%");
            if (result != null) {
                return ReturnData.GET_SUCCESS(result);
            }
        }
        return ReturnData.ERROR_ACCOUNT();
    }

    /**
     * 用户退出
     *
     * @param request
     */
    @RequestMapping(value = "memberExit", method = RequestMethod.POST)
    public void memberExit(HttpServletRequest request) {
        request.getSession().removeAttribute("sessionmember");
    }


    /**
     * 发帖活跃用户
     *
     * @return
     */
    @RequestMapping(value = "getActiveList", method = RequestMethod.POST)
    public ReturnData<List<Member>> getActiveList() {
        List<Member> members = memberService.getActiveList();
        if (members != null) {
            return ReturnData.GET_SUCCESS(members);
        }
        return ReturnData.GET_FAIL();
    }

    /**
     * 查询数量
     *
     * @return
     */
    @RequestMapping(value = "selectCount", method = RequestMethod.POST)
    public HashMap<String, Object> selectCount() {
        HashMap<String, Object> res = new HashMap<String, Object>();
        int count = memberService.count();
        res.put("data", count);
        return res;
    }

    /**
     * 用户增长统计
     *
     * @return
     */
    @RequestMapping(value = "newMemberAddTj", method = RequestMethod.POST)
    public HashMap<String, Object> newMemberAddTj() {
        HashMap<String, Object> res = new HashMap<String, Object>();
        res = memberService.newMemberAddTj();
        return res;
    }


    /**
     * 找回密码
     *
     * @param member
     * @param request
     * @return
     */
    @ResponseBody
    @RequestMapping(value = "Forget", method = RequestMethod.POST)
    public HashMap<String, Object> Forget(Member member, HttpServletRequest request) {
        HashMap<String, Object> res = new HashMap<String, Object>();
        HashMap<String, String> map = new HashMap<String, String>();
        List<Member> list = memberService.selectList(member);
        if (list.size() == 0) {
            res.put("data", "");
            res.put("code", 400);
        } else {
            res.put("data", list.get(0));
            res.put("code", 200);
        }
        return res;
    }


    /**
     * 批量导入试题
     *
     * @param
     * @return
     */
    @RequestMapping(value = "patchInsert", method = RequestMethod.POST)
    public HashMap<String, Object> patchInsert(HttpServletRequest request, HttpServletResponse response) throws IOException {

        HashMap<String, Object> res = new HashMap<String, Object>();

        MultipartHttpServletRequest multipartRequest = null;
        if (request instanceof MultipartHttpServletRequest) {
            multipartRequest = (MultipartHttpServletRequest) (request);
        }

        //Sysuser teacher = (Sysuser)request.getSession().getAttribute("admin");
        MultipartFile file = multipartRequest.getFile("file");

        if (file.isEmpty()) {
            try {
                throw new Exception("文件不存在！");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        InputStream in = null;
        try {
            in = file.getInputStream();
        } catch (IOException e) {
            e.printStackTrace();
        }

        List<List<Object>> listob = null;
        try {
            listob = new ExcelUtil().getBankListByExcel(in, file.getOriginalFilename());
        } catch (Exception e) {
            e.printStackTrace();
        }
        int sucnum = 0;
        int erronum = 0;
        String savetime = Info.getDateStr();

        //该处可调用service相应方法进行数据保存到数据库中，现只对数据输出
        for (int i = 0; i < listob.size(); i++) {

            List<Object> lo = listob.get(i);

            if (lo != null) {
                Member obj = new Member();
                obj.setUname(String.valueOf(lo.get(0)));
                obj.setUpass(String.valueOf(lo.get(1)));
                obj.setTname(String.valueOf(lo.get(2)));
                obj.setSex(String.valueOf(lo.get(3)));
                obj.setTel(String.valueOf(lo.get(4)));
//                obj.setMajorsid(Integer.valueOf(String.valueOf(lo.get(5))));

                obj.setFilename("nopic.jpg");
                obj.setDelstatus(0);
                obj.setSavetime(savetime);
                Member p = new Member();
                p.setUpass(obj.getUname());
                List<Member> memberList = memberService.selectList(p);
                if (memberList.size() == 0) {
                    memberService.insert(obj);
                    sucnum++;
                }
            }
        }
        res.put("message", "文件导入成功" + sucnum + "条，失败" + erronum + "条!");
        return res;
    }

    //导出学生
    @ResponseBody
    @RequestMapping("exportXs")
    public void exportXs(HttpServletRequest request, HttpServletResponse response) {

        List<List> list1 = new ArrayList();
        Member mem = new Member();
        mem.setDelstatus(0);
        List<Member> list = memberService.selectList(mem);
        int i = 0;
        for (Member member : list) {
            i++;
            List mlist = new ArrayList();
            mlist.add(i);
            mlist.add(member.getUname());
            mlist.add(member.getUpass());
            mlist.add(member.getTname());
            mlist.add(member.getSex());
            mlist.add(member.getTel());
            mlist.add(member.getAddr()==null?"":member.getAddr());
            list1.add(mlist);
        }
        String[] pros = {"序号", "用户名", "密码", "姓名", "性别", "电话", "地址"};
        Info.writeExcel(request.getRealPath("/upload/") + "/student.xls", pros, list1, request, response);
    }

}


