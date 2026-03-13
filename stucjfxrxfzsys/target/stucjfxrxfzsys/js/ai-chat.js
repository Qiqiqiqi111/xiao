/**
 * AI Stream Chat Component
 * Updated for SiliconFlow (DeepSeek) via Backend Proxy
 */
class AIStreamChat {
    /**
     * Constructor
     * @param {Object} options Configuration options
     */
    constructor(options = {}) {
        // Use backend proxy by default
        this.apiUrl = options.apiUrl || AI_CONFIG.API_URL;
        this.token = options.token || ""; // Token handled by backend
        this.model = options.model || AI_CONFIG.MODEL;
        this.conversationId = options.conversationId || this._generateId();
        this.systemPrompt = options.systemPrompt || "You are a professional learning assistant, good at answering students' questions and providing clear and accurate explanations and guidance.";
        this.messageHistory = [];

        // Initialize system message
        if (this.systemPrompt) {
            this.messageHistory.push({
                role: "system",
                content: this.systemPrompt
            });
        }
    }

    /**
     * Generate Random ID
     * @private
     */
    _generateId() {
        return 'chat_' + Math.random().toString(36).substring(2, 12);
    }

    /**
     * Send Message
     * @param {String|Array} message User message content or full message history
     * @param {Function} onUpdate Callback for stream updates (simulated for now)
     * @param {Function} onComplete Callback for completion
     * @param {Function} onError Callback for errors
     */
    sendMessage(message, onUpdate, onComplete, onError) {
        // Handle message input (string or array)
        if (Array.isArray(message)) {
            // If message is an array, it's the full history passed from ai_assistant.html
            this.messageHistory = message;
        } else {
            // If message is a string, append it to history
            this.messageHistory.push({
                role: "user",
                content: message
            });
        }

        // Prepare request data
        const requestData = {
            messages: this.messageHistory
        };

        // Use fetch API
        fetch(this.apiUrl, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
                // No Authorization header needed for backend proxy
            },
            body: JSON.stringify(requestData)
        })
            .then(response => {
                if (!response.ok) {
                    throw new Error(`HTTP error! Status: ${response.status}`);
                }
                return response.json();
            })
            .then(data => {
                if (data.code === 0 && data.data) {
                    const content = data.data;

                    // Add assistant message to history
                    this.messageHistory.push({
                        role: "assistant",
                        content: content
                    });

                    // Simulate streaming for UI compatibility if needed, or just complete
                    if (onUpdate) {
                        onUpdate(content);
                    }
                    if (onComplete) {
                        onComplete(content);
                    }
                } else {
                    throw new Error(data.message || "Unknown error from AI service");
                }
            })
            .catch(error => {
                console.error("Chat Request Failed:", error);
                if (onError) {
                    onError(error.message || "Request failed, please check network or try again later.");
                }
            });
    }

    /**
     * Clear History
     */
    clearHistory() {
        this.messageHistory = [];

        if (this.systemPrompt) {
            this.messageHistory.push({
                role: "system",
                content: this.systemPrompt
            });
        }
    }

    /**
     * Get History
     */
    getHistory() {
        return this.messageHistory;
    }
}
