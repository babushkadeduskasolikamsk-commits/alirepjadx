package p736x8;

import android.util.Log;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: x8.h */
/* loaded from: classes4.dex */
public final class C22938h {

    /* renamed from: a */
    public static final C22938h f67907a = new C22938h();

    /* renamed from: a */
    public final int m72753a(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        return Log.d(tag, m72755c(msg));
    }

    /* renamed from: b */
    public final int m72754b(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        return Log.e(tag, m72755c(msg));
    }

    /* renamed from: c */
    public final String m72755c(String str) {
        return str;
    }
}
