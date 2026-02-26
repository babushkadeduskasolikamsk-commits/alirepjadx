package androidx.view;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.activity.r */
/* loaded from: classes.dex */
public final class C0454r {

    /* renamed from: a */
    public final Executor f1210a;

    /* renamed from: b */
    public final Function0 f1211b;

    /* renamed from: c */
    public final Object f1212c;

    /* renamed from: d */
    public int f1213d;

    /* renamed from: e */
    public boolean f1214e;

    /* renamed from: f */
    public boolean f1215f;

    /* renamed from: g */
    public final List f1216g;

    /* renamed from: h */
    public final Runnable f1217h;

    public C0454r(Executor executor, Function0 reportFullyDrawn) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(reportFullyDrawn, "reportFullyDrawn");
        this.f1210a = executor;
        this.f1211b = reportFullyDrawn;
        this.f1212c = new Object();
        this.f1216g = new ArrayList();
        this.f1217h = new Runnable() { // from class: androidx.activity.q
            @Override // java.lang.Runnable
            public final void run() {
                C0454r.m1217g(this.f1209a);
            }
        };
    }

    /* renamed from: g */
    public static final void m1217g(C0454r this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        synchronized (this$0.f1212c) {
            try {
                this$0.f1214e = false;
                if (this$0.f1213d == 0 && !this$0.f1215f) {
                    this$0.f1211b.invoke();
                    this$0.m1219c();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    public final void m1218b() {
        synchronized (this.f1212c) {
            try {
                if (!this.f1215f) {
                    this.f1213d++;
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: c */
    public final void m1219c() {
        synchronized (this.f1212c) {
            try {
                this.f1215f = true;
                Iterator it = this.f1216g.iterator();
                while (it.hasNext()) {
                    ((Function0) it.next()).invoke();
                }
                this.f1216g.clear();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: d */
    public final boolean m1220d() {
        boolean z11;
        synchronized (this.f1212c) {
            z11 = this.f1215f;
        }
        return z11;
    }

    /* renamed from: e */
    public final void m1221e() {
        if (this.f1214e || this.f1213d != 0) {
            return;
        }
        this.f1214e = true;
        this.f1210a.execute(this.f1217h);
    }

    /* renamed from: f */
    public final void m1222f() {
        int i11;
        synchronized (this.f1212c) {
            try {
                if (!this.f1215f && (i11 = this.f1213d) > 0) {
                    this.f1213d = i11 - 1;
                    m1221e();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
