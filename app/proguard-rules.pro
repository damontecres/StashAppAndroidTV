-keepattributes SourceFile,LineNumberTable

-keep class com.github.damontecres.wholphin.mpv.MPVLib { *; }

-keep class com.github.damontecres.stashapp.api.type.StashDataFilter { *; }
-keep class * extends com.github.damontecres.stashapp.api.type.StashDataFilter {
    <init>(...);
    <fields>;
}
-keep class com.github.damontecres.stashapp.data.SortOption { *; }
-keep class * extends com.github.damontecres.stashapp.data.SortOption { *; }

-keep class * extends com.google.protobuf.GeneratedMessageLite { *; }
-keepclassmembers class * extends com.google.protobuf.GeneratedMessageLite {
  <fields>;
  <methods>;
}
-dontwarn com.google.protobuf.**

# TODO investigate using smaller scope
-keep class com.google.common.cache.** { *; }
