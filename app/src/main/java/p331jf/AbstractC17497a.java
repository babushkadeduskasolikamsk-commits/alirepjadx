package p331jf;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Debug;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* renamed from: jf.a */
/* loaded from: classes.dex */
public abstract class AbstractC17497a {
    /* renamed from: a */
    public static final ActivityManager m57196a(Context context) {
        Object systemService = context.getSystemService("activity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        return (ActivityManager) systemService;
    }

    /* renamed from: b */
    public static final float m57197b() {
        return m57202g(Runtime.getRuntime().totalMemory()) - m57202g(Runtime.getRuntime().freeMemory());
    }

    /* renamed from: c */
    public static final float m57198c() {
        Debug.getMemoryInfo(new Debug.MemoryInfo());
        return r0.getTotalPss() / 1024.0f;
    }

    /* renamed from: d */
    public static final float m57199d(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return m57202g(m57201f(context).availMem);
    }

    /* renamed from: e */
    public static final float m57200e(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return m57202g(m57201f(context).totalMem);
    }

    /* renamed from: f */
    public static final ActivityManager.MemoryInfo m57201f(Context context) {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        m57196a(context).getMemoryInfo(memoryInfo);
        return memoryInfo;
    }

    /* renamed from: g */
    public static final float m57202g(long j11) {
        return MathKt.roundToInt((j11 / 1048576.0f) * 100.0f) / 100.0f;
    }
}
