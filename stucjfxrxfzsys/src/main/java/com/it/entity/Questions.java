package com.it.entity;


import java.io.Serializable;
import java.util.List;

import lombok.Data;

/**
 * (Questions)实体类
 *
 * @author makejava
 * @since 11-26 22:56:12
 */
@Data
public class Questions implements Serializable {
    private static final long serialVersionUID = -23949737046369020L;
    /**
     * 序号
     */
    private Integer id;
    /**
     * 试题标题
     */
    private String title;
    /**
     * 题目类型 1：单选 2：多选 3：判断
     */
    private Integer type;
    /**
     * 分值
     */
    private Double score;
    /**
     * 标题答案
     */
    private String answer;
    /**
     * 课程ID
     */
    private Integer courseid;
    /**
     * 出题老师ID
     */
    private Integer teacherid;
    /**
     * 题型解析
     */
    private String jx;

    private int delstatus;

    private Courses courses;

    private Sysuser teacher;
    private String zsdid;
    private Courseszsd courseszsd;
    private int flag;

    private String optionsA;
    private String optionsB;
    private String optionsC;
    private String optionsD;
    private String answera;
    private String answerb;
    private String answerc;
    private String answerd;

    private String typeStr;

    private List<QuestionsDetail> questionsDetailList;

    private String filename;

    private String isRadom;//是否随机取题

    private int qnum;//取题数量

    private String nycd;
    private String passagesid;

    private Passages passages;

    private String iskgt;

    private String isteapub; //老师发布

    private int iserro;
    private String stflag;//试题标记

    private int paperid;

    public String getIsteapub() {
        return isteapub;
    }

    public void setIsteapub(String isteapub) {
        this.isteapub = isteapub;
    }

    public int getIserro() {
        return iserro;
    }

    public void setIserro(int iserro) {
        this.iserro = iserro;
    }

    public String getStflag() {
        return stflag;
    }

    public void setStflag(String stflag) {
        this.stflag = stflag;
    }

    public String getTypeStr() {
        if (type != null) {
            if (this.type == 1) {
                typeStr = "单选题";
            } else if (this.type == 2) {
                typeStr = "多选题";
            } else if (this.type == 3) {
                typeStr = "判断题";
            } else if (this.type == 4) {
                typeStr = "简答题";
            } else if (this.type == 5) {
                typeStr = "填空题";
            }
        }

        return typeStr;
    }

    public void setTypeStr(String typeStr) {
        this.typeStr = typeStr;
    }

    private String array;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public Double getScore() {
        return score;
    }

    public void setScore(Double score) {
        this.score = score;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public Integer getCourseid() {
        return courseid;
    }

    public void setCourseid(Integer courseid) {
        this.courseid = courseid;
    }

    public Integer getTeacherid() {
        return teacherid;
    }

    public void setTeacherid(Integer teacherid) {
        this.teacherid = teacherid;
    }

    public String getJx() {
        return jx;
    }

    public void setJx(String jx) {
        this.jx = jx;
    }

    public int getDelstatus() {
        return delstatus;
    }

    public void setDelstatus(int delstatus) {
        this.delstatus = delstatus;
    }

    public Courses getCourses() {
        return courses;
    }

    public void setCourses(Courses courses) {
        this.courses = courses;
    }

    public Sysuser getTeacher() {
        return teacher;
    }

    public void setTeacher(Sysuser teacher) {
        this.teacher = teacher;
    }

    public String getZsdid() {
        return zsdid;
    }

    public void setZsdid(String zsdid) {
        this.zsdid = zsdid;
    }

    public Courseszsd getCourseszsd() {
        return courseszsd;
    }

    public void setCourseszsd(Courseszsd courseszsd) {
        this.courseszsd = courseszsd;
    }

    public int getFlag() {
        return flag;
    }

    public void setFlag(int flag) {
        this.flag = flag;
    }

    public String getOptionsA() {
        return optionsA;
    }

    public void setOptionsA(String optionsA) {
        this.optionsA = optionsA;
    }

    public String getOptionsB() {
        return optionsB;
    }

    public void setOptionsB(String optionsB) {
        this.optionsB = optionsB;
    }

    public String getOptionsC() {
        return optionsC;
    }

    public void setOptionsC(String optionsC) {
        this.optionsC = optionsC;
    }

    public String getOptionsD() {
        return optionsD;
    }

    public void setOptionsD(String optionsD) {
        this.optionsD = optionsD;
    }

    public String getAnswera() {
        return answera;
    }

    public void setAnswera(String answera) {
        this.answera = answera;
    }

    public String getAnswerb() {
        return answerb;
    }

    public void setAnswerb(String answerb) {
        this.answerb = answerb;
    }

    public String getAnswerc() {
        return answerc;
    }

    public void setAnswerc(String answerc) {
        this.answerc = answerc;
    }

    public String getAnswerd() {
        return answerd;
    }

    public void setAnswerd(String answerd) {
        this.answerd = answerd;
    }

    public List<QuestionsDetail> getQuestionsDetailList() {
        return questionsDetailList;
    }

    public void setQuestionsDetailList(List<QuestionsDetail> questionsDetailList) {
        this.questionsDetailList = questionsDetailList;
    }

    public String getFilename() {
        return filename;
    }

    public void setFilename(String filename) {
        this.filename = filename;
    }

    public String getIsRadom() {
        return isRadom;
    }

    public void setIsRadom(String isRadom) {
        this.isRadom = isRadom;
    }

    public int getQnum() {
        return qnum;
    }

    public void setQnum(int qnum) {
        this.qnum = qnum;
    }

    public String getNycd() {
        return nycd;
    }

    public void setNycd(String nycd) {
        this.nycd = nycd;
    }

    public String getPassagesid() {
        return passagesid;
    }

    public void setPassagesid(String passagesid) {
        this.passagesid = passagesid;
    }

    public Passages getPassages() {
        return passages;
    }

    public void setPassages(Passages passages) {
        this.passages = passages;
    }

    public String getIskgt() {
        return iskgt;
    }

    public void setIskgt(String iskgt) {
        this.iskgt = iskgt;
    }

    public String getArray() {
        return array;
    }

    public void setArray(String array) {
        this.array = array;
    }
}
