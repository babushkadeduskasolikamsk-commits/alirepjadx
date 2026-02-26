package ru.p590ok.tracer.lite.crash.report;

import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: ru.ok.tracer.lite.crash.report.b */
/* loaded from: classes6.dex */
public final class C21295b {

    /* renamed from: a */
    public final long f63215a;

    /* renamed from: b */
    public int f63216b;

    /* renamed from: c */
    public final ArrayDeque f63217c;

    public C21295b() {
        this.f63215a = Build.VERSION.SDK_INT >= 24 ? Process.getStartElapsedRealtime() : SystemClock.elapsedRealtime();
        this.f63217c = new ArrayDeque();
    }

    /* renamed from: a */
    public final List m68477a() {
        List list;
        synchronized (this.f63217c) {
            list = CollectionsKt.toList(this.f63217c);
        }
        return list;
    }

    /* renamed from: b */
    public final void m68478b(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        String strTake = StringsKt.take(msg, 65506);
        C21294a c21294a = new C21294a(SystemClock.elapsedRealtime() - this.f63215a, strTake);
        synchronized (this.f63217c) {
            try {
                this.f63217c.addLast(c21294a);
                this.f63216b += strTake.length() + 30;
                while (this.f63216b > 65536) {
                    this.f63217c.removeFirst();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
