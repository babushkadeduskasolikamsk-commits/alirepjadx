package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: io.appmetrica.analytics.impl.t9 */
/* loaded from: classes6.dex */
public final class C16602t9 {

    /* renamed from: a */
    public final ReentrantLock f48615a;

    /* renamed from: b */
    public final C15934S9 f48616b;

    public C16602t9(Context context, String str) {
        this(new ReentrantLock(), new C15934S9(context, str));
    }

    /* renamed from: a */
    public final void m55424a() {
        this.f48615a.lock();
        this.f48616b.m54224a();
    }

    /* renamed from: b */
    public final void m55425b() {
        this.f48616b.m54225b();
        this.f48615a.unlock();
    }

    /* renamed from: c */
    public final void m55426c() {
        C15934S9 c15934s9 = this.f48616b;
        synchronized (c15934s9) {
            c15934s9.m54225b();
            c15934s9.f46807a.delete();
        }
        this.f48615a.unlock();
    }

    public C16602t9(ReentrantLock reentrantLock, C15934S9 c15934s9) {
        this.f48615a = reentrantLock;
        this.f48616b = c15934s9;
    }
}
