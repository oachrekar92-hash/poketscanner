# iText 7 rules
-keep class com.itextpdf.** { *; }
-keep interface com.itextpdf.** { *; }
-dontwarn com.itextpdf.**
-dontwarn org.slf4j.**
-dontwarn javax.annotation.**
-dontwarn org.bouncycastle.**

# Glide rules
-keep public class * extends com.bumptech.glide.module.AppGlideModule
-keep public class * extends com.bumptech.glide.module.LibraryGlideModule
-keep class com.bumptech.glide.GeneratedAppGlideModuleImpl { *; }
-keep @com.bumptech.glide.annotation.GlideModule class * { *; }
-keep class com.bumptech.glide.load.resource.bitmap.VideoDecoder { *; }

# Navigation component rules
-keepnames class * extends androidx.navigation.NavArgs
-keep class * implements androidx.navigation.NavArgs {
    public <init>(...);
}

# ML Kit rules
-keep class com.google.mlkit.** { *; }
-keep class com.google.android.gms.internal.mlkit_** { *; }
