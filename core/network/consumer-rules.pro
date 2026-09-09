# ProGuard rules propagated to consumers of :core:network.

# Retrofit / OkHttp
-keepattributes Signature, InnerClasses, EnclosingMethod
-keepattributes RuntimeVisibleAnnotations, RuntimeVisibleParameterAnnotations
-dontwarn okhttp3.**
-dontwarn okio.**
-dontwarn retrofit2.**

# API interfaces are resolved via reflection.
-if interface * { @retrofit2.http.* <methods>; }
-keep,allowobfuscation interface <1>
