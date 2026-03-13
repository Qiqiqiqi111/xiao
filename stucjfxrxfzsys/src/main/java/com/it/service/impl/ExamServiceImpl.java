package com.it.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.it.common.page.PageRequest;
import com.it.common.page.PageResult;
import com.it.common.util.PageUtils;
import com.it.dao.*;
import com.it.entity.*;
import com.it.service.ExamService;
import com.it.util.Info;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * (Exam表)服务实现类
 *
 * @author makejava
 * @since 12-03 13:11:35
 */
@Service("examService")
public class ExamServiceImpl implements ExamService {
    @Resource
    private ExamDao examDao;
    @Resource
    private ExamDetailDao examDetailDao;


    @Resource
    private QuestionsDao questionsDao;
    @Resource
    private QuestionsDetailDao questionsDetailDao;

    @Resource
    private PapersDao papersDao;

    @Resource
    private CoursesDao coursesDao;

    @Resource
    private SysuserDao sysuserDao;

    @Resource
    private PapersDetailDao papersDetailDao;

    @Resource
    private MemberDao memberDao;


    @Resource
    private ErroqstDao erroqstDao;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public Exam selectById(Integer id) {
        Exam exam = this.examDao.selectById(id);
        exam.setStudent(memberDao.selectById(exam.getStudentid()));
        Papers obj = papersDao.selectById(exam.getPaperid());
        obj.setCourses(this.coursesDao.selectById(obj.getCourseid()));
        obj.setTeacher(sysuserDao.selectById(obj.getTeacherid()));
        PapersDetail p1 = new PapersDetail();
        p1.setPaperid(obj.getId());
        p1.setType(1);
        List<PapersDetail> singlelist = papersDetailDao.selectList(p1);
        for (PapersDetail pd : singlelist) {
            Questions questions = questionsDao.selectById(pd.getQuestionid());
            QuestionsDetail qd = new QuestionsDetail();
            qd.setQuestionid(questions.getId());
            questions.setQuestionsDetailList(questionsDetailDao.selectList(qd));
            pd.setQuestions(questions);
            ExamDetail examDetailP = new ExamDetail();
            examDetailP.setQuestionid(questions.getId());
            examDetailP.setExamid(exam.getId());
            List<ExamDetail> examDetailList = examDetailDao.selectList(examDetailP);
            if (examDetailList.size() > 0) {
                pd.setYourAnswer(examDetailList.get(0).getAnswer());
            }
        }
        obj.setSingleList(singlelist);

        PapersDetail p2 = new PapersDetail();
        p2.setPaperid(obj.getId());
        p2.setType(2);
        List<PapersDetail> multiplelist = papersDetailDao.selectList(p2);
        for (PapersDetail pd : multiplelist) {
            Questions questions = questionsDao.selectById(pd.getQuestionid());
            QuestionsDetail qd = new QuestionsDetail();
            qd.setQuestionid(questions.getId());
            questions.setQuestionsDetailList(questionsDetailDao.selectList(qd));
            pd.setQuestions(questions);
            ExamDetail examDetailP = new ExamDetail();
            examDetailP.setQuestionid(questions.getId());
            examDetailP.setExamid(exam.getId());
            List<ExamDetail> examDetailList = examDetailDao.selectList(examDetailP);
            if (examDetailList.size() > 0) {
                pd.setYourAnswer(examDetailList.get(0).getAnswer());
            }
        }
        obj.setMultipleList(multiplelist);

        PapersDetail p3 = new PapersDetail();
        p3.setPaperid(obj.getId());
        p3.setType(3);
        List<PapersDetail> judgmentallist = papersDetailDao.selectList(p3);
        for (PapersDetail pd : judgmentallist) {
            Questions questions = questionsDao.selectById(pd.getQuestionid());
            QuestionsDetail qd = new QuestionsDetail();
            qd.setQuestionid(questions.getId());
            questions.setQuestionsDetailList(questionsDetailDao.selectList(qd));
            pd.setQuestions(questions);
            ExamDetail examDetailP = new ExamDetail();
            examDetailP.setQuestionid(questions.getId());
            examDetailP.setExamid(exam.getId());
            List<ExamDetail> examDetailList = examDetailDao.selectList(examDetailP);
            if (examDetailList.size() > 0) {
                pd.setYourAnswer(examDetailList.get(0).getAnswer());
            }
        }
        obj.setJudgmentalList(judgmentallist);

        PapersDetail p4 = new PapersDetail();
        p4.setPaperid(obj.getId());
        p4.setType(4);
        List<PapersDetail> jdtlist = papersDetailDao.selectList(p4);
        for (PapersDetail jdt : jdtlist) {
            Questions questions = questionsDao.selectById(jdt.getQuestionid());
            QuestionsDetail qd = new QuestionsDetail();
            qd.setQuestionid(questions.getId());
            questions.setQuestionsDetailList(questionsDetailDao.selectList(qd));
            jdt.setQuestions(questions);
            ExamDetail examDetailP = new ExamDetail();
            examDetailP.setQuestionid(questions.getId());
            examDetailP.setExamid(exam.getId());
            List<ExamDetail> examDetailList = examDetailDao.selectList(examDetailP);
            if (examDetailList.size() > 0) {
                jdt.setYourAnswer(examDetailList.get(0).getAnswer());
                jdt.setExam_detail_id(examDetailList.get(0).getId());
                if (examDetailList.get(0).getJdtscore() != null && !examDetailList.get(0).getJdtscore().equals("")) {
                    jdt.setJdtscore(Double.valueOf(examDetailList.get(0).getJdtscore()));
                }
            }
        }
        obj.setJdtList(jdtlist);


        PapersDetail p5 = new PapersDetail();
        p5.setPaperid(obj.getId());
        p5.setType(5);
        List<PapersDetail> tktlist = papersDetailDao.selectList(p5);
        for (PapersDetail tkt : tktlist) {
            Questions questions = questionsDao.selectById(tkt.getQuestionid());
            QuestionsDetail qd = new QuestionsDetail();
            qd.setQuestionid(questions.getId());
            questions.setQuestionsDetailList(questionsDetailDao.selectList(qd));
            tkt.setQuestions(questions);
            ExamDetail examDetailP = new ExamDetail();
            examDetailP.setQuestionid(questions.getId());
            examDetailP.setExamid(exam.getId());
            List<ExamDetail> examDetailList = examDetailDao.selectList(examDetailP);
            if (examDetailList.size() > 0) {
                tkt.setYourAnswer(examDetailList.get(0).getAnswer());
                tkt.setExam_detail_id(examDetailList.get(0).getId());
                if (examDetailList.get(0).getJdtscore() != null && !examDetailList.get(0).getJdtscore().equals("")) {
                    tkt.setJdtscore(Double.valueOf(examDetailList.get(0).getJdtscore()));
                }
            }
        }
        obj.setTktList(tktlist);


        exam.setPapers(obj);
        return exam;
    }

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    @Override
    public PageResult selectPage(int start, int limit, Exam exam) {
        PageRequest pageRequest = new PageRequest(start, limit);
        return PageUtils.getPageResult(pageRequest, getPageInfo(pageRequest, exam));
    }

    /**
     * 调用分页插件完成分页
     *
     * @param pageRequest
     * @return
     */
    private PageInfo<Exam> getPageInfo(PageRequest pageRequest, Exam exam) {
        int pageNum = pageRequest.getPageNum();
        int pageSize = pageRequest.getPageSize();
        PageHelper.startPage(pageNum, pageSize);
        exam.setByScore("y");
        List<Exam> exams = this.examDao.selectList(exam);
        for (Exam obj : exams) {
            obj.setStudent(memberDao.selectById(obj.getStudentid()));
            Papers papers = papersDao.selectById(obj.getPaperid());
            papers.setCourses(coursesDao.selectById(papers.getCourseid()));
            obj.setPapers(papers);

            Exam exam1 = new Exam();
//            exam1.setStudentid(obj.getStudentid());
            exam1.setPaperid(obj.getPaperid());
            exam1.setByScore("y");
            List<Exam> examList = this.examDao.selectList(exam1);
            int i = 0;
            for (Exam exam2 : examList) {
                i++;
                if (exam2.getStudentid() == obj.getStudentid()) {
                    obj.setPm(i);
                    continue;
                }
            }
        }
        return new PageInfo<>(exams);
    }

    /**
     * 查询所有
     *
     * @return 实例对象的集合
     */
    @Override
    public List<Exam> selectAll() {
        return this.examDao.selectAll();
    }

    /**
     * 根据条件查询
     *
     * @return 实例对象的集合
     */
    @Override
    public List<Exam> selectList(Exam exam) {
        return this.examDao.selectList(exam);
    }

    /**
     * 新增数据
     *
     * @param exam 实例对象
     * @return 实例对象
     */
    @Override
    public int insert(Exam exam) {
        exam.setSavetime(Info.getDateStr());
        int ret = this.examDao.insert(exam);
        System.out.println(exam.getArray());
        JSONArray jsonArray = JSONArray.fromObject(exam.getArray());
        double totalScore = 0;
        for (int i = 0; i < jsonArray.size(); i++) {//遍历操作转化json对象
            Object obj = jsonArray.get(i);
            JSONObject jsonObject = JSONObject.fromObject(obj);
            int questionid = Integer.valueOf(jsonObject.get("questionid").toString());
            Questions questions = questionsDao.selectById(questionid);

            String trueAnswer = "";
            if (jsonObject.get("optionid") != null) {
                trueAnswer = jsonObject.get("optionid").toString().replace("[", "").replace("]", "").replace(",", "").replace("\"", "");
                if (questions.getType() == 2) {
                    trueAnswer = Info.myStrSort(trueAnswer);
                }
            }
            ExamDetail ed = new ExamDetail();
            ed.setExamid(exam.getId());
            ed.setQuestionid(questionid);
            ed.setAnswer(trueAnswer);
            examDetailDao.insert(ed);


            Erroqst erroqst = new Erroqst();
            erroqst.setMemberid(exam.getStudentid());
            erroqst.setQuestionid(questions.getId());
            erroqst.setIstrue("n");
            if (questions.getType() != 4 && questions.getType() != 5) {
                if (trueAnswer.equals(questions.getAnswer())) {
                    totalScore += questions.getScore();
                    erroqst.setIstrue("y");
                }
            }
            if (exam.getType().equals("3")) {//考试才写错题表
                erroqstDao.insert(erroqst);
            }
            exam.setScore(totalScore);
            this.examDao.update(exam);
        }
        return 1;
    }

    /**
     * 批量新增
     *
     * @param exams 实例对象的集合
     * @return 生效的条数
     */
    @Override
    public int batchInsert(List<Exam> exams) {
        return this.examDao.batchInsert(exams);
    }

    /**
     * 修改数据
     *
     * @param exam 实例对象
     * @return 实例对象
     */
    @Override
    public Exam update(Exam exam) {
        this.examDao.update(exam);
        return this.selectById(exam.getId());
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public int deleteById(Integer id) {
        return this.examDao.deleteById(id);
    }

    /**
     * 查询总数据数
     *
     * @return 数据总数
     */
    @Override
    public int count() {
        return this.examDao.count();
    }


    /**
     * 批改
     *
     * @param exam 实例对象
     * @return 实例对象
     */
    @Override
    public int examPg(Exam exam) {
        System.out.println(exam.getArray());
        JSONArray jsonArray0 = JSONArray.fromObject(exam.getArray0());
        JSONArray jsonArray = JSONArray.fromObject(exam.getArray());
        double totalScore = 0;
        for (int i = 0; i < jsonArray0.size(); i++) {//遍历操作转化json对象
            Object obj = jsonArray0.get(i);
            JSONObject jsonObject = JSONObject.fromObject(obj);
            int exam_detail_id = Integer.valueOf(jsonObject.get("exam_detail_id").toString());
            ExamDetail examDetail = examDetailDao.selectById(exam_detail_id);
            System.out.println("aa==" + jsonObject.get("tktscore").toString());
            examDetail.setJdtscore(jsonObject.get("tktscore").toString());
            examDetailDao.update(examDetail);
            totalScore += Integer.valueOf(jsonObject.get("tktscore").toString());
        }

        for (int i = 0; i < jsonArray.size(); i++) {//遍历操作转化json对象
            Object obj = jsonArray.get(i);
            JSONObject jsonObject = JSONObject.fromObject(obj);
            int exam_detail_id = Integer.valueOf(jsonObject.get("exam_detail_id").toString());
            ExamDetail examDetail = examDetailDao.selectById(exam_detail_id);
            System.out.println("aa==" + jsonObject.get("jdtscore").toString());
            examDetail.setJdtscore(jsonObject.get("jdtscore").toString());
            examDetailDao.update(examDetail);
            totalScore += Integer.valueOf(jsonObject.get("jdtscore").toString());
        }
        Exam newExam = examDao.selectById(exam.getId());
        newExam.setScore(newExam.getScore() + Double.valueOf(totalScore));
        newExam.setPgstatus("已批改");
        examDao.update(newExam);
        return 1;
    }

}


