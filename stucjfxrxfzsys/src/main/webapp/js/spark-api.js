/**
 * SparkAPI - 讯飞星火AI接口封装
 * 提供与星火大模型交互的方法
 */
const SparkAPI = {
    /**
     * 分析考试
     * @param {Object} params - 分析参数
     * @param {string} params.analysisType - 分析类型：全卷分析/知识点分析/错题分析
     * @param {string} params.examContent - 考试内容
     * @param {Function} callback - 回调函数，处理AI返回的结果
     */
    analyzeExam: function(params, callback) {
        const { analysisType, examContent } = params;
        
        let prompt = "";
        if (analysisType === "错题分析") {
            prompt = `请帮我分析以下错题，找出我的错误原因，并给出改进建议：\n${examContent}`;
        } else if (analysisType === "全卷分析") {
            prompt = `请对我的整份试卷进行分析，包括优点、不足和提高建议：\n${examContent}`;
        } else if (analysisType === "知识点分析") {
            prompt = `请分析以下试卷中涉及的主要知识点，并简述每个知识点的重要性：\n${examContent}`;
        } else {
            prompt = `请分析以下考试内容：\n${examContent}`;
        }
        
        $.ajax({
            url: 'api/sparkAI',
            type: 'POST',
            dataType: 'json',
            contentType: 'application/json',
            data: JSON.stringify({
                prompt: prompt
            }),
            success: function(response) {
                if (response && response.code === 0) {
                    callback(null, response.data);
                } else {
                    callback(response.message || '分析失败，请稍后再试', null);
                }
            },
            error: function(xhr, status, error) {
                callback('网络错误，请检查网络连接后重试', null);
            }
        });
    },
    
    /**
     * 自定义问题
     * @param {string} question - 用户自定义问题
     * @param {Function} callback - 回调函数，处理AI返回的结果
     */
    customQuestion: function(question, callback) {
        $.ajax({
            url: 'api/sparkAI',
            type: 'POST',
            dataType: 'json',
            contentType: 'application/json',
            data: JSON.stringify({
                prompt: question
            }),
            success: function(response) {
                if (response && response.code === 0) {
                    callback(null, response.data);
                } else {
                    callback(response.message || '回答失败，请稍后再试', null);
                }
            },
            error: function(xhr, status, error) {
                callback('网络错误，请检查网络连接后重试', null);
            }
        });
    }
}; 