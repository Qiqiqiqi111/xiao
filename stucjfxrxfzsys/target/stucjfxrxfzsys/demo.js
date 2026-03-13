/**
 * 讯飞星火API测试脚本
 * 
 * 使用方法：
 * 1. 在浏览器控制台中粘贴此代码
 * 2. 调用testSparkAPI()函数进行测试
 */

// 确保jQuery已加载
if (typeof $ === 'undefined') {
    console.error('请先加载jQuery库！');
}

/**
 * 测试讯飞星火API
 * @param {string} prompt 可选的测试提示词，默认为简单问候
 */
function testSparkAPI(prompt = "你好，请介绍一下自己") {
    console.log('开始测试讯飞星火API...');
    console.log('测试提问:', prompt);
    
    // API地址（通过后端代理）
    const apiUrl = "stucjfxrxfzsys/proxy/spark";
    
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
    
    console.log('发送请求...');
    console.time('API响应时间');
    
    // 发送请求
    $.ajax({
        url: apiUrl,
        type: "POST",
        headers: headers,
        data: JSON.stringify(data),
        success: function(response) {
            console.timeEnd('API响应时间');
            console.log('请求成功！');
            
            // 由于通过代理，响应可能是字符串形式
            let responseData = response;
            if (typeof response === 'string') {
                try {
                    responseData = JSON.parse(response);
                } catch (e) {
                    console.error("解析响应失败:", e);
                    return;
                }
            }
            
            // 检查响应是否包含所需内容
            if (responseData.choices && responseData.choices.length > 0) {
                const content = responseData.choices[0].message.content;
                console.log('AI回复:');
                console.log(content);
                
                // 输出token使用情况
                if (responseData.usage) {
                    console.log("\nToken使用情况:");
                    console.log("输入tokens: " + responseData.usage.prompt_tokens);
                    console.log("输出tokens: " + responseData.usage.completion_tokens);
                    console.log("总tokens: " + responseData.usage.total_tokens);
                }
            } else {
                console.error("无法获取响应内容");
                console.error("完整响应:", responseData);
            }
        },
        error: function(xhr, status, error) {
            console.timeEnd('API响应时间');
            console.error("请求失败: " + error);
            console.error("错误状态: " + status);
            console.error("错误信息: " + xhr.responseText);
        }
    });
}

// 简单的HTML测试页面
function createTestPage() {
    // 创建HTML内容
    const html = `
    <div style="max-width: 800px; margin: 20px auto; padding: 20px; border: 1px solid #ddd; border-radius: 5px; font-family: Arial, sans-serif;">
        <h1>讯飞星火API测试</h1>
        <div style="margin-bottom: 20px;">
            <textarea id="promptInput" style="width: 100%; height: 100px; padding: 10px; border: 1px solid #ccc; border-radius: 5px; font-size: 16px;" placeholder="输入您的问题...">你好，请介绍一下自己是谁，你能做什么？</textarea>
        </div>
        <div style="margin-bottom: 20px;">
            <button id="testButton" style="padding: 10px 20px; background-color: #4CAF50; color: white; border: none; border-radius: 5px; cursor: pointer; font-size: 16px;">发送请求</button>
        </div>
        <div>
            <h2>响应结果:</h2>
            <div id="loadingIndicator" style="display: none;">
                <p>正在请求中，请稍候...</p>
            </div>
            <pre id="resultOutput" style="width: 100%; min-height: 300px; padding: 10px; border: 1px solid #ccc; border-radius: 5px; background-color: #f9f9f9; white-space: pre-wrap; font-size: 14px;"></pre>
        </div>
    </div>
    `;
    
    // 替换页面内容
    document.body.innerHTML = html;
    
    // 绑定点击事件
    document.getElementById('testButton').addEventListener('click', function() {
        const prompt = document.getElementById('promptInput').value.trim();
        if (!prompt) {
            alert('请输入问题！');
            return;
        }
        
        // 显示加载指示器
        document.getElementById('loadingIndicator').style.display = 'block';
        document.getElementById('resultOutput').textContent = '';
        
        // API地址（通过后端代理）
        const apiUrl = "stucjfxrxfzsys/proxy/spark";
        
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
            "stream": false
        };
        
        // 设置请求头
        const headers = {
            "Content-Type": "application/json"
            // Authorization头现在由后端代理设置
        };
        
        // 发送请求
        $.ajax({
            url: apiUrl,
            type: "POST",
            headers: headers,
            data: JSON.stringify(data),
            success: function(response) {
                // 隐藏加载指示器
                document.getElementById('loadingIndicator').style.display = 'none';
                
                // 由于通过代理，响应可能是字符串形式
                let responseData = response;
                if (typeof response === 'string') {
                    try {
                        responseData = JSON.parse(response);
                    } catch (e) {
                        document.getElementById('resultOutput').textContent = "解析响应失败: " + e.message;
                        return;
                    }
                }
                
                // 检查响应是否包含所需内容
                if (responseData.choices && responseData.choices.length > 0) {
                    const content = responseData.choices[0].message.content;
                    let result = content;
                    
                    // 添加token使用信息
                    if (responseData.usage) {
                        result += "\n\n--- Token使用情况 ---\n";
                        result += "输入tokens: " + responseData.usage.prompt_tokens + "\n";
                        result += "输出tokens: " + responseData.usage.completion_tokens + "\n";
                        result += "总tokens: " + responseData.usage.total_tokens;
                    }
                    
                    document.getElementById('resultOutput').textContent = result;
                } else {
                    document.getElementById('resultOutput').textContent = "无法获取响应内容:\n" + JSON.stringify(responseData, null, 2);
                }
            },
            error: function(xhr, status, error) {
                // 隐藏加载指示器
                document.getElementById('loadingIndicator').style.display = 'none';
                document.getElementById('resultOutput').textContent = "请求失败: " + error + "\n" + xhr.responseText;
            }
        });
    });
}

// 如果在HTML页面中直接运行，则创建测试UI
if (typeof document !== 'undefined') {
    $(document).ready(function() {
        createTestPage();
    });
} 