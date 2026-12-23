package com.yahya.ai

class LocalAI {

    companion object {
        private const val TAG = "YAHYA_AI"

        init {
            System.loadLibrary("yahya_llama")
        }
    }

    private var modelLoaded = false

    // تحميل نموذج الذكاء الاصطناعي
    external fun loadModel(
        modelPath: String,
        contextSize: Int
    ): Boolean

    // إرسال سؤال إلى يحيى
    external fun generateResponse(
        prompt: String,
        maxTokens: Int
    ): String

    // إغلاق النموذج وتحرير الذاكرة
    external fun releaseModel()

    fun initialize(modelPath: String): Boolean {
        return try {
            modelLoaded = loadModel(modelPath, 2048)
            modelLoaded
        } catch (e: Exception) {
            false
        }
    }

    fun ask(question: String): String {
        if (!modelLoaded) {
            return "محرك يحيى غير جاهز. يرجى تحميل النموذج أولاً."
        }

        return try {
            generateResponse(question, 512)
        } catch (e: Exception) {
            "حدث خطأ أثناء معالجة السؤال."
        }
    }

    fun close() {
        if (modelLoaded) {
            releaseModel()
            modelLoaded = false
        }
    }
}
