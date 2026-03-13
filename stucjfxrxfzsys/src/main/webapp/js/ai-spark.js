/**
 * 讯飞星火API调用工具
 * 用于调用讯飞星火API（通过后端代理解决CORS问题）
 */
const SparkAPI = {
    // API地址（通过后端代理）
    apiUrl: "stucjfxrxfzsys/proxy/spark",
    
    // API Bearer Token - 现在由后端代理设置，前端不再需要
    // bearerToken: "OQjGcEMrlonDszBJzqcD:EwGCgHGeHhzMQZWughAn",
    
    /**
     * 调用讯飞星火API
     * @param {string} prompt 提问内容
     * @param {function} callback 回调函数，参数为生成的回复内容
     * @param {function} errorCallback 错误回调函数，参数为错误信息
     */
    call: function(prompt, callback, errorCallback) {
        // 构建请求数据
        const data = {
            "max_tokens": 2048,
            "top_k": 6,
            "temperature": 0.7,
            "messages": [
                {
                    "role": "user",
                    "content": prompt
                }
            ],
            "model": "x1",
            "stream": false,
            "tools": [
                {
                    "web_search": {
                        "search_mode": "normal",
                        "enable": false
                    },
                    "type": "web_search"
                }
            ]
        };
        
        // 设置请求头
        const headers = {
            "Content-Type": "application/json"
            // Authorization头现在由后端代理设置
        };
        
        // 发送请求
        $.ajax({
            url: this.apiUrl,
            type: "POST",
            headers: headers,
            data: JSON.stringify(data),
            success: function(response) {
                // 检查响应是否包含所需内容
                // 由于通过代理，响应可能是字符串形式
                let responseData = response;
                if (typeof response === 'string') {
                    try {
                        responseData = JSON.parse(response);
                    } catch (e) {
                        console.error("解析响应失败:", e);
                        errorCallback("解析响应失败");
                        return;
                    }
                }
                
                if (responseData.choices && responseData.choices.length > 0) {
                    const content = responseData.choices[0].message.content;
                    callback(content);
                    
                    // 输出token使用情况到控制台（调试用）
                    if (responseData.usage) {
                        console.log("Token使用情况:");
                        console.log("输入tokens: " + responseData.usage.prompt_tokens);
                        console.log("输出tokens: " + responseData.usage.completion_tokens);
                        console.log("总tokens: " + responseData.usage.total_tokens);
                    }
                } else {
                    errorCallback("无法获取响应内容");
                    console.error("完整响应:", responseData);
                }
            },
            error: function(xhr, status, error) {
                errorCallback("请求失败: " + error);
                console.error("错误状态: " + status);
                console.error("错误信息: " + xhr.responseText);
            }
        });
    },
    
    /**
     * 分析考试结果
     * @param {object} exam 考试对象
     * @param {number} analysisType 分析类型：1-成绩分析，2-薄弱知识点分析，3-学习方法推荐
     * @param {function} callback 回调函数
     */
    analyzeExam: function(exam, analysisType, callback) {
        let prompt = "";
        
        switch(analysisType) {
            case 1: // 成绩分析
                prompt = `作为一名教育分析专家，请根据以下考试数据进行详细的成绩分析。
                
考试名称: ${exam.paperTitle}
学生分数: ${exam.score}
总分: ${exam.totalScore}
考试日期: ${exam.examdate}

请提供以下分析：
1. 总体成绩评价
2. 与平均水平的对比（假设平均分为总分的70%）
3. 成绩的优势和不足
4. 针对性的改进建议

请使用Markdown格式输出，尽量使用图表、列表等方式让信息更直观。`;
                break;
                
            case 2: // 薄弱知识点分析
                prompt = `作为一名教育诊断专家，请分析以下考试数据，找出学生的薄弱知识点。
                
考试名称: ${exam.paperTitle}
学生分数: ${exam.score}
总分: ${exam.totalScore}

请提供以下分析：
1. 识别学生的主要薄弱知识点
2. 错误题目的模式分析
3. 对每个薄弱知识点的详细解释
4. 针对每个薄弱知识点的改进建议

请使用Markdown格式输出，尽量使用图表、列表等方式让信息更直观。`;
                break;
                
            case 3: // 学习方法推荐
                prompt = `作为一名学习策略专家，请根据以下考试数据为学生提供个性化的学习方法建议。
                
考试名称: ${exam.paperTitle}
学生分数: ${exam.score}
总分: ${exam.totalScore}

请提供以下学习建议：
1. 针对学生表现的总体学习策略
2. 针对不同类型错题的专项学习方法
3. 如何有效提高薄弱知识点的掌握
4. 时间管理和复习计划建议
5. 推荐的学习资源和工具

请使用Markdown格式输出，尽量使用图表、列表等方式让信息更直观。`;
                break;
                
            default:
                prompt = `请分析学生在"${exam.paperTitle}"考试中${exam.score}分的表现，并给出改进建议。`;
        }
        
        this.call(prompt, callback, function(error) {
            callback("AI分析失败: " + error);
        });
    },
    
    /**
     * 自定义问题
     * @param {string} question 用户提问
     * @param {function} callback 回调函数
     */
    customQuestion: function(question, callback) {
        const prompt = `作为一名智能学习助手，请回答学生提出的以下问题：

${question}

请给出详细、有帮助的回答，尽量使用实际例子和具体建议。使用Markdown格式输出，以提高可读性。`;
        
        this.call(prompt, callback, function(error) {
            callback("处理问题失败: " + error);
        });
    }
}; 