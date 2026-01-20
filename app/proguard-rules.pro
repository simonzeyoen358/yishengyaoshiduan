# 保留应用类
-keep class com.medical.pharmacy.MedicalPharmacyApp { *; }

# 保留数据模型类
-keep class com.medical.pharmacy.data.model.** { *; }

# 保留Room数据库相关类
-keep class * extends androidx.room.RoomDatabase
-keep @androidx.room.Entity class *
-dontwarn androidx.room.paging.**

# 保留Hilt相关类
-keep class dagger.hilt.** { *; }
-keep class javax.inject.** { *; }
-keep class * extends dagger.hilt.android.internal.managers.ViewComponentManager { *; }

# 保留Gson相关类
-keepattributes Signature
-keepattributes *Annotation*
-keep class com.google.gson.** { *; }
-keep class * implements com.google.gson.TypeAdapterFactory
-keep class * implements com.google.gson.JsonSerializer
-keep class * implements com.google.gson.JsonDeserializer

# 保留Retrofit相关类
-keepattributes Signature
-keepattributes Exceptions
-dontwarn retrofit2.**
-keep class retrofit2.** { *; }
-keepclasseswithmembers class * {
    @retrofit2.http.* <methods>;
}

# 保留OkHttp相关类
-dontwarn okhttp3.**
-dontwarn okio.**
-dontwarn javax.annotation.**
-dontwarn org.conscrypt.**
-keepnames class okhttp3.internal.publicsuffix.PublicSuffixDatabase

# 保留Glide相关类
-keep public class * implements com.bumptech.glide.module.GlideModule
-keep class * extends com.bumptech.glide.module.AppGlideModule {
 <init>(...);
}
-keep public enum com.bumptech.glide.load.ImageHeaderParser$** {
  **[] $VALUES;
  public *;
}
-keep class com.bumptech.glide.load.data.ParcelFileDescriptorRewinder$InternalRewinder {
  *** rewind();
}

# 保留Navigation相关类
-keepnames class androidx.navigation.fragment.NavHostFragment
-keepnames class * extends android.os.Parcelable
-keepnames class * extends java.io.Serializable

# 保留ViewModel相关类
-keep class * extends androidx.lifecycle.ViewModel {
    <init>(...);
}
-keep class * extends androidx.lifecycle.AndroidViewModel {
    <init>(android.app.Application);
}

# 保留LiveData相关类
-keep class * extends androidx.lifecycle.LiveData {
    <init>(...);
}

# 保留枚举类
-keepclassmembers enum * {
    public static **[] values();
    public static ** valueOf(java.lang.String);
}

# 保留Parcelable实现类
-keep class * implements android.os.Parcelable {
  public static final android.os.Parcelable$Creator *;
}

# 保留Serializable实现类
-keepnames class * implements java.io.Serializable

# 保留native方法
-keepclasseswithmembernames class * {
    native <methods>;
}

# 保留View相关类
-keep public class * extends android.view.View {
    public <init>(android.content.Context);
    public <init>(android.content.Context, android.util.AttributeSet);
    public <init>(android.content.Context, android.util.AttributeSet, int);
    void set*(...);
    *** get*();
}

# 保留Fragment相关类
-keep public class * extends android.app.Fragment {
    public <init>();
    public <init>(android.os.Bundle);
}

-keep public class * extends androidx.fragment.app.Fragment {
    public <init>();
    public <init>(android.os.Bundle);
}

# 保留Activity相关类
-keep public class * extends android.app.Activity {
    public <init>();
    public void onCreate(android.os.Bundle);
}

-keep public class * extends androidx.appcompat.app.AppCompatActivity {
    public <init>();
    public void onCreate(android.os.Bundle);
}

# 保留自定义View
-keep public class * extends android.view.View {
    *** get*();
    void set*(***);
}

# 保留资源ID
-keep public class * extends android.app.Activity {
   public void *(android.view.View);
}

# 保留注解
-keepattributes *Annotation*
-keep class * extends java.lang.annotation.Annotation { *; }

# 移除日志输出
-assumenosideeffects class android.util.Log {
    public static *** d(...);
    public static *** v(...);
}

# 优化字符串
-optimizations !code/simplification/arithmetic,!code/simplification/cast,!field/*,!class/merging/*
-optimizationpasses 5
-allowaccessmodification

# 移除未使用的代码
-dontwarn **
-ignorewarnings


