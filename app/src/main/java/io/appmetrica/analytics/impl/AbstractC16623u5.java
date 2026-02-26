package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.networktasks.internal.ArgumentsMerger;
import io.appmetrica.analytics.networktasks.internal.BaseRequestConfig;

/* renamed from: io.appmetrica.analytics.impl.u5 */
/* loaded from: classes6.dex */
public abstract class AbstractC16623u5 implements InterfaceC15553Ci {

    /* renamed from: a */
    public BaseRequestConfig f48685a;

    /* renamed from: b */
    public final BaseRequestConfig.RequestConfigLoader f48686b;

    /* renamed from: c */
    public C15835O5 f48687c;

    public AbstractC16623u5(@NonNull BaseRequestConfig.RequestConfigLoader<Object, C15835O5> requestConfigLoader, @NonNull C16539ql c16539ql, @NonNull ArgumentsMerger<Object, Object> argumentsMerger) {
        this.f48686b = requestConfigLoader;
        C16278ga.m54855h().m54874s().m53742a(this);
        m55469a(new C15835O5(c16539ql, C16278ga.m54855h().m54874s(), C16278ga.m54855h().m54871p(), argumentsMerger));
    }

    /* renamed from: a */
    public final synchronized void m55469a(@NonNull C15835O5 c15835o5) {
        this.f48687c = c15835o5;
    }

    @NonNull
    @VisibleForTesting
    /* renamed from: b */
    public final synchronized ArgumentsMerger<Object, Object> m55471b() {
        return (ArgumentsMerger) this.f48687c.componentArguments;
    }

    @NonNull
    /* renamed from: c */
    public final synchronized C16539ql m55472c() {
        return this.f48687c.f46628a;
    }

    /* renamed from: d */
    public final void m55473d() {
        synchronized (this) {
            this.f48685a = null;
        }
    }

    /* renamed from: e */
    public final synchronized void m55474e() {
        this.f48685a = null;
    }

    /* renamed from: a */
    public synchronized void mo54204a(@NonNull Object obj) {
        if (!((ArgumentsMerger) this.f48687c.componentArguments).compareWithOtherArguments(obj)) {
            m55469a(new C15835O5(m55472c(), C16278ga.f47728C.m54874s(), C16278ga.f47728C.m54871p(), ((ArgumentsMerger) this.f48687c.componentArguments).mergeFrom(obj)));
            m55474e();
        }
    }

    /* renamed from: a */
    public final synchronized void m55470a(@NonNull C16539ql c16539ql) {
        m55469a(new C15835O5(c16539ql, C16278ga.f47728C.m54874s(), C16278ga.f47728C.m54871p(), m55471b()));
        m55474e();
    }

    @NonNull
    /* renamed from: a */
    public final synchronized BaseRequestConfig m55468a() {
        try {
            if (this.f48685a == null) {
                this.f48685a = this.f48686b.load(this.f48687c);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f48685a;
    }
}
