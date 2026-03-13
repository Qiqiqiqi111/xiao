package com.it.service.impl;

import com.it.dao.*;
import com.it.entity.*;
import com.it.service.PapersService;
import org.springframework.stereotype.Service;
import com.it.common.page.PageResult;
import com.it.common.page.PageRequest;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.it.common.util.PageUtils;

import javax.annotation.Resource;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * (Papers表)服务实现类
 *
 * @author makejava
 * @since 11-30 13:04:08
 */
@Service("papersService")
public class PapersServiceImpl implements PapersService {
    @Resource
    private PapersDao papersDao;

    @Resource
    private QuestionsDao questionsDao;

    @Resource
    private PapersDetailDao papersDetailDao;

    @Resource
    private CoursesDao coursesDao;

    @Resource
    private SysuserDao sysuserDao;

    @Resource
    private QuestionsDetailDao questionsDetailDao;

    @Resource
    private ExamDao examDao;

    @Resource
    private PassagesDao passagesDao;
    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public Papers selectById(Integer id) {
        Papers obj = this.papersDao.selectById(id);
        obj.setCourses(this.coursesDao.selectById(obj.getCourseid()));
        obj.setTeacher(sysuserDao.selectById(obj.getTeacherid()));
        if(obj.getType().equals("1")){
            obj.setPassages(passagesDao.selectById(Integer.valueOf(obj.getPassagesid())));
        }

        PapersDetail p1 = new PapersDetail();
        p1.setPaperid(id);
        p1.setType(1);
        List<PapersDetail> singlelist = papersDetailDao.selectList(p1);
        for(PapersDetail pd:singlelist){
            Questions questions = questionsDao.selectById(pd.getQuestionid());
            QuestionsDetail qd = new QuestionsDetail();
            qd.setQuestionid(questions.getId());
            questions.setQuestionsDetailList(questionsDetailDao.selectList(qd));
            pd.setQuestions(questions);
        }
        obj.setSingleList(singlelist);

        PapersDetail p2 = new PapersDetail();
        p2.setPaperid(id);
        p2.setType(2);
        List<PapersDetail> multiplelist = papersDetailDao.selectList(p2);
        for(PapersDetail pd:multiplelist){
            Questions questions = questionsDao.selectById(pd.getQuestionid());
            QuestionsDetail qd = new QuestionsDetail();
            qd.setQuestionid(questions.getId());
            questions.setQuestionsDetailList(questionsDetailDao.selectList(qd));
            pd.setQuestions(questions);
        }
        obj.setMultipleList(multiplelist);

        PapersDetail p3 = new PapersDetail();
        p3.setPaperid(id);
        p3.setType(3);
        List<PapersDetail> judgmentallist = papersDetailDao.selectList(p3);
        for(PapersDetail pd:judgmentallist){
            Questions questions = questionsDao.selectById(pd.getQuestionid());
            QuestionsDetail qd = new QuestionsDetail();
            qd.setQuestionid(questions.getId());
            questions.setQuestionsDetailList(questionsDetailDao.selectList(qd));
            pd.setQuestions(questions);
        }
        obj.setJudgmentalList(judgmentallist);

        PapersDetail p5 = new PapersDetail();
        p5.setPaperid(id);
        p5.setType(5);
        List<PapersDetail> tktlist = papersDetailDao.selectList(p5);
        for(PapersDetail tkt:tktlist){
            Questions questions = questionsDao.selectById(tkt.getQuestionid());
            QuestionsDetail qd = new QuestionsDetail();
            qd.setQuestionid(questions.getId());
            questions.setQuestionsDetailList(questionsDetailDao.selectList(qd));
            tkt.setQuestions(questions);
        }
        obj.setTktList(tktlist);

        PapersDetail p4 = new PapersDetail();
        p4.setPaperid(id);
        p4.setType(4);
        List<PapersDetail> jdtlist = papersDetailDao.selectList(p4);
        for(PapersDetail jdt:jdtlist){
            Questions questions = questionsDao.selectById(jdt.getQuestionid());
            QuestionsDetail qd = new QuestionsDetail();
            qd.setQuestionid(questions.getId());
            questions.setQuestionsDetailList(questionsDetailDao.selectList(qd));
            jdt.setQuestions(questions);
        }
        obj.setJdtList(jdtlist);

        return obj;
    }

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    @Override
    public PageResult selectPage(int start, int limit, Papers papers) {
        PageRequest pageRequest = new PageRequest(start, limit);
        return PageUtils.getPageResult(pageRequest, getPageInfo(pageRequest, papers));
    }

    /**
     * 调用分页插件完成分页
     *
     * @param pageRequest
     * @return
     */
    private PageInfo<Papers> getPageInfo(PageRequest pageRequest, Papers papers) {
        DecimalFormat df = new DecimalFormat("#.00");
        int pageNum = pageRequest.getPageNum();
        int pageSize = pageRequest.getPageSize();
        PageHelper.startPage(pageNum, pageSize);
        List<Papers> paperss = this.papersDao.selectList(papers);
        for(Papers obj:paperss){
            obj.setCourses(this.coursesDao.selectById(obj.getCourseid()));
            obj.setTeacher(sysuserDao.selectById(obj.getTeacherid()));
            if(obj.getType().equals("1")){
                obj.setPassages(passagesDao.selectById(Integer.valueOf(obj.getPassagesid())));
            }
            Exam examP = new Exam();
            examP.setPaperid(obj.getId());
            List<Exam> examList = examDao.selectList(examP);
            double total = 0;
            for(Exam exam:examList){
                total+=exam.getScore();
            }
            double pjf = 0;
            if(total > 0){
                pjf = total/examList.size();
                obj.setPjScore(Double.valueOf(df.format(pjf)));
            }else{
                obj.setPjScore(pjf);
            }
        }
        return new PageInfo<>(paperss);
    }

    /**
     * 查询所有
     *
     * @return 实例对象的集合
     */
    @Override
    public List<Papers> selectAll() {
        return this.papersDao.selectAll();
    }

    /**
     * 根据条件查询
     *
     * @return 实例对象的集合
     */
    @Override
    public List<Papers> selectList(Papers papers) {
        return this.papersDao.selectList(papers);
    }

    /**
     * 新增数据
     *
     * @param papers 实例对象
     * @return 实例对象
     */
    @Override
    public int insert(Papers papers) {
        this.papersDao.insert(papers);
        Questions q1 = new Questions();
        q1.setCourseid(papers.getCourseid());
        q1.setQnum(papers.getSingleNum());
        q1.setType(1);
        q1.setIsRadom("y");
        q1.setDelstatus(0);
        q1.setTeacherid(papers.getTeacherid());
        List<Questions> singleList = questionsDao.selectList(q1);//单选集合

        Questions q2 = new Questions();
        q2.setCourseid(papers.getCourseid());
        q2.setQnum(papers.getMultipleNum());
        q2.setType(2);
        q2.setIsRadom("y");
        q2.setDelstatus(0);
        q2.setTeacherid(papers.getTeacherid());
        List<Questions> multipleList = questionsDao.selectList(q2);//多选集合

        Questions q3 = new Questions();
        q3.setCourseid(papers.getCourseid());
        q3.setQnum(papers.getJudgmentalNum());
        q3.setType(3);
        q3.setIsRadom("y");
        q3.setDelstatus(0);
        q3.setTeacherid(papers.getTeacherid());
        List<Questions> judgmentalList = questionsDao.selectList(q3);//多选集合

        Questions q4 = new Questions();
        q4.setCourseid(papers.getCourseid());
        q4.setQnum(papers.getJdtNum());
        q4.setType(4);
        q4.setIsRadom("y");
        q4.setDelstatus(0);
        q4.setTeacherid(papers.getTeacherid());
        List<Questions> jdtList = questionsDao.selectList(q4);//简答集合

        Questions q5 = new Questions();
        q5.setCourseid(papers.getCourseid());
        q5.setQnum(papers.getTktNum());
        q5.setType(5);
        q5.setIsRadom("y");
        q5.setDelstatus(0);
        q5.setTeacherid(papers.getTeacherid());
        List<Questions> tktList = questionsDao.selectList(q5);//填空集合


        double totalScore = 0;
        int qno = 0;
        for(Questions single:singleList){
            qno++;
            PapersDetail papersDetail = new PapersDetail();
            papersDetail.setQno(qno);
            papersDetail.setPaperid(papers.getId());
            papersDetail.setQuestionid(single.getId());
            papersDetail.setType(single.getType());
            papersDetailDao.insert(papersDetail);//明细插入单选
            totalScore += single.getScore();
        }
        for(Questions multiple:multipleList){
            qno++;
            PapersDetail papersDetail = new PapersDetail();
            papersDetail.setQno(qno);
            papersDetail.setPaperid(papers.getId());
            papersDetail.setQuestionid(multiple.getId());
            papersDetail.setType(multiple.getType());
            papersDetailDao.insert(papersDetail);//明细插入多选
            totalScore += multiple.getScore();
        }
        for(Questions judgmental:judgmentalList){
            qno++;
            PapersDetail papersDetail = new PapersDetail();
            papersDetail.setQno(qno);
            papersDetail.setPaperid(papers.getId());
            papersDetail.setQuestionid(judgmental.getId());
            papersDetail.setType(judgmental.getType());
            papersDetailDao.insert(papersDetail);//明细插入判断
            totalScore += judgmental.getScore();
        }
        for(Questions tkt:tktList){
            qno++;
            PapersDetail papersDetail = new PapersDetail();
            papersDetail.setQno(qno);
            papersDetail.setPaperid(papers.getId());
            papersDetail.setQuestionid(tkt.getId());
            papersDetail.setType(tkt.getType());
            papersDetailDao.insert(papersDetail);//明细插入填空
            totalScore += tkt.getScore();
        }
        for(Questions jdt:jdtList){
            qno++;
            PapersDetail papersDetail = new PapersDetail();
            papersDetail.setQno(qno);
            papersDetail.setPaperid(papers.getId());
            papersDetail.setQuestionid(jdt.getId());
            papersDetail.setType(jdt.getType());
            papersDetailDao.insert(papersDetail);//明细插入简答
            totalScore += jdt.getScore();
        }


        papers.setTotalScore(totalScore);
        papersDao.update(papers);

        return 0;
    }



    @Override
    public int insertForSD(Papers papers) {
        this.papersDao.insert(papers);
        String arr[] = papers.getQuestionids().split(",");
        List<Questions> singleList = new ArrayList<Questions>();//单选集合
        List<Questions> multipleList = new ArrayList<Questions>();//多选集合
        List<Questions> judgmentalList = new ArrayList<Questions>();//判断集合
        List<Questions> jdtList = new ArrayList<Questions>();//简答集合
        List<Questions> tktList = new ArrayList<Questions>();//填空集合
        for(int i = 0;i<arr.length;i++){
            Questions questions = questionsDao.selectById(Integer.valueOf(arr[i]));
            if(questions.getType() == 1){
                singleList.add(questions);
            }
            if(questions.getType() == 2){
                multipleList.add(questions);
            }
            if(questions.getType() == 3){
                judgmentalList.add(questions);
            }
            if(questions.getType() == 4){
                jdtList.add(questions);
            }
            if(questions.getType() == 5){
                tktList.add(questions);
            }
        }

        double totalScore = 0;
        int qno = 0;
        for(Questions single:singleList){
            qno++;
            PapersDetail papersDetail = new PapersDetail();
            papersDetail.setQno(qno);
            papersDetail.setPaperid(papers.getId());
            papersDetail.setQuestionid(single.getId());
            papersDetail.setType(single.getType());
            papersDetailDao.insert(papersDetail);//明细插入单选
            totalScore += single.getScore();
        }
        for(Questions multiple:multipleList){
            qno++;
            PapersDetail papersDetail = new PapersDetail();
            papersDetail.setQno(qno);
            papersDetail.setPaperid(papers.getId());
            papersDetail.setQuestionid(multiple.getId());
            papersDetail.setType(multiple.getType());
            papersDetailDao.insert(papersDetail);//明细插入多选
            totalScore += multiple.getScore();
        }
        for(Questions judgmental:judgmentalList){
            qno++;
            PapersDetail papersDetail = new PapersDetail();
            papersDetail.setQno(qno);
            papersDetail.setPaperid(papers.getId());
            papersDetail.setQuestionid(judgmental.getId());
            papersDetail.setType(judgmental.getType());
            papersDetailDao.insert(papersDetail);//明细插入判断
            totalScore += judgmental.getScore();
        }
        for(Questions tkt:tktList){
            qno++;
            PapersDetail papersDetail = new PapersDetail();
            papersDetail.setQno(qno);
            papersDetail.setPaperid(papers.getId());
            papersDetail.setQuestionid(tkt.getId());
            papersDetail.setType(tkt.getType());
            papersDetailDao.insert(papersDetail);//明细插入填空
            totalScore += tkt.getScore();
        }
        for(Questions jdt:jdtList){
            qno++;
            PapersDetail papersDetail = new PapersDetail();
            papersDetail.setQno(qno);
            papersDetail.setPaperid(papers.getId());
            papersDetail.setQuestionid(jdt.getId());
            papersDetail.setType(jdt.getType());
            papersDetailDao.insert(papersDetail);//明细插入简答
            totalScore += jdt.getScore();
        }


        papers.setTotalScore(totalScore);
        papersDao.update(papers);

        return 0;
    }
    /**
     * 批量新增
     *
     * @param paperss 实例对象的集合
     * @return 生效的条数
     */
    @Override
    public int batchInsert(List<Papers> paperss) {
        return this.papersDao.batchInsert(paperss);
    }

    /**
     * 修改数据
     *
     * @param papers 实例对象
     * @return 实例对象
     */
    @Override
    public Papers update(Papers papers) {
        this.papersDao.update(papers);
        return this.selectById(papers.getId());
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public int deleteById(Integer id) {
        return this.papersDao.deleteById(id);
    }

    /**
     * 查询总数据数
     *
     * @return 数据总数
     */
    @Override
    public int count() {
        return this.papersDao.count();
    }



    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    @Override
    public PageResult selectPapersByMajorid(int start, int limit, Papers papers, Member member) {
        PageRequest pageRequest = new PageRequest(start, limit);
        return PageUtils.getPageResult(pageRequest, getPageInfoByMajorid(pageRequest, papers, member));
    }


    /**
     * 调用分页插件完成分页
     *
     * @param pageRequest
     * @return
     */
    private PageInfo<Papers> getPageInfoByMajorid(PageRequest pageRequest, Papers papers, Member member) {
        int pageNum = pageRequest.getPageNum();
        int pageSize = pageRequest.getPageSize();
        PageHelper.startPage(pageNum, pageSize);
        List<Papers> papersList = this.papersDao.selectList(papers);
        for (Papers obj : papersList) {
            obj.setCourses(this.coursesDao.selectById(obj.getCourseid()));
            obj.setTeacher(sysuserDao.selectById(obj.getTeacherid()));
            if(obj.getType().equals("1")){
                obj.setPassages(passagesDao.selectById(Integer.valueOf(obj.getPassagesid())));
            }

        }
        return new PageInfo<>(papersList);
    }
}


