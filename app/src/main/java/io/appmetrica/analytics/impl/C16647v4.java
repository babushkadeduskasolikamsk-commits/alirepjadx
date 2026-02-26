package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;

/* renamed from: io.appmetrica.analytics.impl.v4 */
/* loaded from: classes6.dex */
public final class C16647v4 {

    /* renamed from: k */
    public static volatile C16647v4 f48745k;

    /* renamed from: a */
    public final C15936Sb f48746a;

    /* renamed from: b */
    public final C15567D7 f48747b;

    /* renamed from: c */
    public final C16472o4 f48748c;

    /* renamed from: d */
    public final C15759L1 f48749d;

    /* renamed from: e */
    public final C16517q f48750e;

    /* renamed from: f */
    public final C16288gk f48751f;

    /* renamed from: g */
    public final C15715J5 f48752g;

    /* renamed from: h */
    public final C16417m f48753h;

    /* renamed from: i */
    public final C16474o6 f48754i;

    /* renamed from: j */
    public C16081Yc f48755j;

    public C16647v4(C15936Sb c15936Sb, C16517q c16517q, C16472o4 c16472o4) {
        this(c15936Sb, c16517q, c16472o4, new C16417m(c16517q, c16472o4.m55175a()));
    }

    /* renamed from: h */
    public static C16647v4 m55487h() {
        if (f48745k == null) {
            synchronized (C16647v4.class) {
                try {
                    if (f48745k == null) {
                        f48745k = new C16647v4(new C15936Sb(), new C16517q(), new C16472o4());
                    }
                } finally {
                }
            }
        }
        return f48745k;
    }

    /* renamed from: a */
    public final C16417m m55489a() {
        return this.f48753h;
    }

    /* renamed from: b */
    public final C16517q m55490b() {
        return this.f48750e;
    }

    /* renamed from: c */
    public final ICommonExecutor m55491c() {
        return this.f48748c.m55175a();
    }

    /* renamed from: d */
    public final C15759L1 m55492d() {
        return this.f48749d;
    }

    /* renamed from: e */
    public final C16472o4 m55493e() {
        return this.f48748c;
    }

    /* renamed from: f */
    public final C15715J5 m55494f() {
        return this.f48752g;
    }

    /* renamed from: g */
    public final C15567D7 m55495g() {
        return this.f48747b;
    }

    /* renamed from: i */
    public final C15936Sb m55496i() {
        return this.f48746a;
    }

    /* renamed from: j */
    public final C15936Sb m55497j() {
        return this.f48746a;
    }

    /* renamed from: k */
    public final C16288gk m55498k() {
        return this.f48751f;
    }

    /* renamed from: a */
    public final synchronized C16081Yc m55488a(Context context) {
        try {
            if (this.f48755j == null) {
                this.f48755j = new C16081Yc(context, new C16416ln());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f48755j;
    }

    public C16647v4(C15936Sb c15936Sb, C16517q c16517q, C16472o4 c16472o4, C16417m c16417m) {
        this(c15936Sb, new C15567D7(), c16472o4, c16417m, new C15759L1(), c16517q, new C16288gk(c16517q, c16472o4.m55175a(), c16417m), new C15715J5(c16517q), new C16474o6());
    }

    public C16647v4(C15936Sb c15936Sb, C15567D7 c15567d7, C16472o4 c16472o4, C16417m c16417m, C15759L1 c15759l1, C16517q c16517q, C16288gk c16288gk, C15715J5 c15715j5, C16474o6 c16474o6) {
        this.f48746a = c15936Sb;
        this.f48747b = c15567d7;
        this.f48748c = c16472o4;
        this.f48753h = c16417m;
        this.f48749d = c15759l1;
        this.f48750e = c16517q;
        this.f48751f = c16288gk;
        this.f48752g = c15715j5;
        this.f48754i = c16474o6;
    }
}
