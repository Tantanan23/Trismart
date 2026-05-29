# Add project specific ProGuard rules here.
-keep class com.trismart.app.data.models.** { *; }
-keep class com.trismart.app.network.** { *; }
-keepattributes Signature
-keepattributes *Annotation*
-dontwarn okhttp3.**
-dontwarn retrofit2.**
