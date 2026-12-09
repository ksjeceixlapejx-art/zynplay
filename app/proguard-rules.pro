# ZynPlay ProGuard rules
-keep class com.zynplay.app.model.** { *; }
-keep class com.zynplay.app.api.** { *; }
-keepattributes Signature
-keepattributes *Annotation*
-dontwarn okhttp3.**
-dontwarn retrofit2.**
