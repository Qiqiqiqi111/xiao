/**
 * AI学习分析页面交互逻辑
 */
$(document).ready(function() {
    // 加载考试列表
    loadExams();
    
    // 选择考试事件
    $("#examSelect").change(function() {
        const examId = $(this).val();
        if (examId) {
            loadExamDetails(examId);
            $("#analysisContent").hide();
            $("#examInfo").show();
        } else {
            $("#examInfo").hide();
            $("#analysisContent").hide();
        }
    });
    
    // 分析按钮点击事件
    $("#scoreAnalysisBtn").click(function() {
        performAnalysis("全卷分析");
    });
    
    $("#weakPointsBtn").click(function() {
        performAnalysis("知识点分析");
    });
    
    $("#wrongQuestionsBtn").click(function() {
        performAnalysis("错题分析");
    });
    
    // 自定义分析提交
    $("#submitCustomQuestion").click(function() {
        const question = $("#customQuestion").val().trim();
        if (!question) {
            showMessage("请输入问题内容", "error");
            return;
        }
        
        $("#customAnalysisLoading").show();
        $("#customAnalysisResult").empty();
        
        SparkAPI.customQuestion(question, function(error, result) {
            $("#customAnalysisLoading").hide();
            if (error) {
                showMessage(error, "error");
                return;
            }
            
            $("#customAnalysisResult").html(formatAnalysisResult(result));
        });
    });
});

/**
 * 加载考试列表
 */
function loadExams() {
    $.ajax({
        url: 'api/exams/student',
        type: 'GET',
        success: function(response) {
            if (response && response.code === 0) {
                const exams = response.data || [];
                $("#examSelect").empty();
                $("#examSelect").append('<option value="">请选择考试...</option>');
                
                exams.forEach(exam => {
                    $("#examSelect").append(`<option value="${exam.id}">${exam.name}</option>`);
                });
                
                if (exams.length === 0) {
                    showMessage("暂无考试记录", "info");
                }
            } else {
                showMessage("加载考试列表失败", "error");
            }
        },
        error: function() {
            showMessage("网络错误，请稍后再试", "error");
        }
    });
}

/**
 * 加载考试详情
 * @param {string} examId - 考试ID
 */
function loadExamDetails(examId) {
    $.ajax({
        url: `api/exams/${examId}/details`,
        type: 'GET',
        success: function(response) {
            if (response && response.code === 0) {
                const exam = response.data;
                $("#examName").text(exam.name);
                $("#examSubject").text(exam.subject);
                $("#examScore").text(exam.score + '/' + exam.totalScore);
                $("#examDate").text(new Date(exam.examDate).toLocaleDateString());
                
                // 保存考试内容到页面数据中，供分析使用
                $("#examInfo").data("examContent", JSON.stringify(exam));
            } else {
                showMessage("加载考试详情失败", "error");
            }
        },
        error: function() {
            showMessage("网络错误，请稍后再试", "error");
        }
    });
}

/**
 * 执行分析
 * @param {string} analysisType - 分析类型
 */
function performAnalysis(analysisType) {
    const examContent = $("#examInfo").data("examContent");
    
    if (!examContent) {
        showMessage("请先选择考试", "warning");
        return;
    }
    
    $("#analysisTitle").text(analysisType);
    $("#analysisLoading").show();
    $("#analysisResult").empty();
    $("#analysisContent").show();
    
    SparkAPI.analyzeExam({
        analysisType: analysisType,
        examContent: examContent
    }, function(error, result) {
        $("#analysisLoading").hide();
        if (error) {
            showMessage(error, "error");
            return;
        }
        
        $("#analysisResult").html(formatAnalysisResult(result));
    });
}

/**
 * 格式化分析结果，将纯文本转换为有结构的HTML
 * @param {string} text - AI返回的文本
 * @returns {string} 格式化后的HTML
 */
function formatAnalysisResult(text) {
    // 替换换行符为<br>
    let formatted = text.replace(/\n/g, '<br>');
    
    // 将标题格式化
    formatted = formatted.replace(/^(#+)\s*(.*?)$/gm, function(match, hashes, content) {
        const level = hashes.length;
        return `<h${level + 2} class="analysis-heading">${content}</h${level + 2}>`;
    });
    
    // 将列表项格式化
    formatted = formatted.replace(/^\s*[*-]\s*(.*?)$/gm, '<li>$1</li>');
    formatted = formatted.replace(/<li>.*?<\/li>/gs, '<ul>$&</ul>');
    
    // 将数字列表格式化
    formatted = formatted.replace(/^\s*(\d+)\.\s*(.*?)$/gm, '<li>$2</li>');
    formatted = formatted.replace(/<li>.*?<\/li>/gs, '<ol>$&</ol>');
    
    // 移除重复的列表标签
    formatted = formatted.replace(/<\/ul><ul>/g, '');
    formatted = formatted.replace(/<\/ol><ol>/g, '');
    
    return formatted;
}

/**
 * 显示消息提示
 * @param {string} message - 消息内容
 * @param {string} type - 消息类型 (success, info, warning, error)
 */
function showMessage(message, type) {
    const alertClass = type === 'error' ? 'alert-danger' :
                      type === 'warning' ? 'alert-warning' :
                      type === 'success' ? 'alert-success' : 'alert-info';
    
    const alertHtml = `
        <div class="alert ${alertClass} alert-dismissible fade show" role="alert">
            ${message}
            <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
        </div>
    `;
    
    $("#messageContainer").html(alertHtml);
    
    // 5秒后自动关闭
    setTimeout(function() {
        $(".alert").alert('close');
    }, 5000);
} 