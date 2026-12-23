#include <jni.h>
#include <string>

extern "C"
JNIEXPORT jboolean JNICALL
Java_com_yahya_ai_LocalAI_loadModel(
        JNIEnv* env,
        jobject,
        jstring modelPath,
        jint contextSize) {

    return JNI_FALSE;
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_yahya_ai_LocalAI_generateResponse(
        JNIEnv* env,
        jobject,
        jstring prompt,
        jint maxTokens) {

    std::string response =
        "مرحباً! أنا يحيى، مدرسك السوداني. محرك الذكاء الاصطناعي قيد التجهيز.";

    return env->NewStringUTF(response.c_str());
}

extern "C"
JNIEXPORT void JNICALL
Java_com_yahya_ai_LocalAI_releaseModel(
        JNIEnv* env,
        jobject) {
}
