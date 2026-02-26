package w40;

/* renamed from: w40.b */
/* loaded from: classes.dex */
public abstract class AbstractC22674b {
    /* renamed from: a */
    public static String m72224a(String str, String str2, String str3) {
        return String.format("%s/troubleshooting/trace/DURATION_TRACE/%s?utm_source=%s&utm_medium=%s", m72227d(str, str2), str3, "perf-android-sdk", "android-ide");
    }

    /* renamed from: b */
    public static String m72225b(String str, String str2) {
        return String.format("%s/trends?utm_source=%s&utm_medium=%s", m72227d(str, str2), "perf-android-sdk", "android-ide");
    }

    /* renamed from: c */
    public static String m72226c(String str, String str2, String str3) {
        return String.format("%s/troubleshooting/trace/SCREEN_TRACE/%s?utm_source=%s&utm_medium=%s", m72227d(str, str2), str3, "perf-android-sdk", "android-ide");
    }

    /* renamed from: d */
    public static String m72227d(String str, String str2) {
        return String.format("%s/project/%s/performance/app/android:%s", "https://console.firebase.google.com", str, str2);
    }
}
