package bi0;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: bi0.a */
/* loaded from: classes6.dex */
public abstract class AbstractC3408a {
    /* renamed from: a */
    public static final String m15251a(String applicationId, String libraryPackageName, String tracerSdkVersion) {
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        Intrinsics.checkNotNullParameter(libraryPackageName, "libraryPackageName");
        Intrinsics.checkNotNullParameter(tracerSdkVersion, "tracerSdkVersion");
        String str = "TracerSDK/" + tracerSdkVersion + " Lib/" + libraryPackageName + " App/" + applicationId + " " + m15252b();
        Intrinsics.checkNotNullExpressionValue(str, "StringBuilder().apply(builderAction).toString()");
        return str;
    }

    /* renamed from: b */
    public static final String m15252b() {
        String property = System.getProperty("http.agent");
        return property != null ? property : "Dalvik/Unknown (Linux; U; Android Unknown; Device Unknown Build/Unknown)";
    }
}
