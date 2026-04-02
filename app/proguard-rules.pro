# Media3 / ExoPlayer
-keep class androidx.media3.** { *; }
-dontwarn androidx.media3.**

# Rhino JS Engine
-keep class org.mozilla.javascript.** { *; }
-dontwarn org.mozilla.javascript.**

# JS bridge methods used by Rhino from addon scripts
-keep class com.mediacenter.tv.data.addon.AddonManager$AddonHttpBridge {
    public <init>(okhttp3.OkHttpClient, com.google.gson.Gson);
    public java.lang.String httpGet(java.lang.String, java.lang.String);
    public java.lang.String httpPost(java.lang.String, java.lang.String, java.lang.String);
}
-keep class com.mediacenter.tv.data.addon.AddonManager$AddonLogBridge {
    public <init>();
    public void log(java.lang.String);
}

# Gson
-keepattributes Signature
-keepattributes *Annotation*
-dontwarn sun.misc.**
-keep class com.google.gson.** { *; }
-keep class * implements com.google.gson.TypeAdapterFactory
-keep class * implements com.google.gson.JsonSerializer
-keep class * implements com.google.gson.JsonDeserializer
-keepclassmembers,allowobfuscation class * {
    @com.google.gson.annotations.SerializedName <fields>;
}

# Daten-Modelle (Addon-Parsing)
-keep class com.mediacenter.tv.data.addon.model.** { *; }
-keep class com.mediacenter.tv.data.download.** { *; }
-keep class com.mediacenter.tv.data.media.** { *; }

# Retrofit
-dontwarn retrofit2.**
-keep class retrofit2.** { *; }

# OkHttp
-dontwarn okhttp3.**
-dontwarn okio.**
-keep class okhttp3.** { *; }

# Hilt
-keep class dagger.hilt.** { *; }
-keep @dagger.hilt.android.lifecycle.HiltViewModel class * { *; }

# Room
-keep class * extends androidx.room.RoomDatabase
-keep @androidx.room.Entity class * { *; }
