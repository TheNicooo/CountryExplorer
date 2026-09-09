# Reglas ProGuard que se propagan a los consumidores de :core:network.

# Retrofit / OkHttp
-keepattributes Signature, InnerClasses, EnclosingMethod
-keepattributes RuntimeVisibleAnnotations, RuntimeVisibleParameterAnnotations
-dontwarn okhttp3.**
-dontwarn okio.**
-dontwarn retrofit2.**

# Las interfaces de API se resuelven por reflexión.
-if interface * { @retrofit2.http.* <methods>; }
-keep,allowobfuscation interface <1>