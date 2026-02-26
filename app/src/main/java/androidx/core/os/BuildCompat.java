package androidx.core.os;

import android.os.Build;
import android.os.ext.SdkExtensions;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.RequiresOptIn;
import kotlin.annotation.AnnotationRetention;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.DurationKt;

/* loaded from: classes3.dex */
public final class BuildCompat {

    /* renamed from: a */
    public static final BuildCompat f6212a = new BuildCompat();

    /* renamed from: b */
    public static final int f6213b;

    /* renamed from: c */
    public static final int f6214c;

    /* renamed from: d */
    public static final int f6215d;

    /* renamed from: e */
    public static final int f6216e;

    @Metadata(m57990d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, m57991d2 = {"Landroidx/core/os/BuildCompat$PrereleaseSdkCheck;", "", "core_release"}, m57992k = 1, m57993mv = {1, 8, 0}, m57995xi = 48)
    @RequiresOptIn
    @Retention(RetentionPolicy.CLASS)
    @kotlin.annotation.Retention(AnnotationRetention.BINARY)
    public @interface PrereleaseSdkCheck {
    }

    /* renamed from: androidx.core.os.BuildCompat$a */
    public static final class C1582a {

        /* renamed from: a */
        public static final C1582a f6217a = new C1582a();

        /* renamed from: a */
        public final int m7057a(int i11) {
            return SdkExtensions.getExtensionVersion(i11);
        }
    }

    static {
        int i11 = Build.VERSION.SDK_INT;
        f6213b = i11 >= 30 ? C1582a.f6217a.m7057a(30) : 0;
        f6214c = i11 >= 30 ? C1582a.f6217a.m7057a(31) : 0;
        f6215d = i11 >= 30 ? C1582a.f6217a.m7057a(33) : 0;
        f6216e = i11 >= 30 ? C1582a.f6217a.m7057a(DurationKt.NANOS_IN_MILLIS) : 0;
    }

    /* renamed from: a */
    public static final boolean m7055a(String codename, String buildCodename) {
        Intrinsics.checkNotNullParameter(codename, "codename");
        Intrinsics.checkNotNullParameter(buildCodename, "buildCodename");
        if (Intrinsics.areEqual("REL", buildCodename)) {
            return false;
        }
        Locale locale = Locale.ROOT;
        String upperCase = buildCodename.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        String upperCase2 = codename.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase2, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        return upperCase.compareTo(upperCase2) >= 0;
    }

    /* renamed from: b */
    public static final boolean m7056b() {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 31) {
            return true;
        }
        if (i11 < 30) {
            return false;
        }
        String CODENAME = Build.VERSION.CODENAME;
        Intrinsics.checkNotNullExpressionValue(CODENAME, "CODENAME");
        return m7055a("S", CODENAME);
    }
}
