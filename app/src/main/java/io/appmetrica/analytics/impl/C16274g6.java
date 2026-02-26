package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.VisibleForTesting;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: io.appmetrica.analytics.impl.g6 */
/* loaded from: classes6.dex */
public final class C16274g6 extends C16484og {

    /* renamed from: f */
    public final Context f47715f;

    /* renamed from: g */
    public final C16061Xg f47716g;

    /* renamed from: h */
    public final C15936Sb f47717h;

    /* renamed from: i */
    public final C16524q6 f47718i;

    public C16274g6(@NotNull Context context, @NotNull C16318i0 c16318i0, @Nullable InterfaceC16338ik interfaceC16338ik, @NotNull C16061Xg c16061Xg) {
        super(c16318i0, interfaceC16338ik, c16061Xg);
        this.f47715f = context;
        this.f47716g = c16061Xg;
        this.f47717h = C16647v4.m55487h().m55496i();
        this.f47718i = new C16524q6(context);
    }

    @VisibleForTesting
    /* renamed from: a */
    public final void m54841a(@NotNull C16061Xg c16061Xg) {
        if (c16061Xg.f47091a.f46873g != 0) {
            this.f47718i.m55249a(c16061Xg);
            return;
        }
        Intent intentM53810a = AbstractC15629Fj.m53810a(this.f47715f);
        C15954T5 c15954t5 = c16061Xg.f47091a;
        EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
        c15954t5.f46870d = 5890;
        intentM53810a.putExtras(c15954t5.m54273d(c16061Xg.f47095e.m54887c()));
        try {
            this.f47715f.startService(intentM53810a);
        } catch (Throwable unused) {
            this.f47718i.m55249a(c16061Xg);
        }
    }

    @Override // io.appmetrica.analytics.impl.AbstractCallableC16109Zg
    /* renamed from: c */
    public final boolean mo54538c() {
        m54841a(this.f47716g);
        return false;
    }

    @Override // io.appmetrica.analytics.impl.AbstractCallableC16109Zg, java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        mo54534a();
        return Unit.INSTANCE;
    }

    @Override // io.appmetrica.analytics.impl.AbstractCallableC16109Zg
    /* renamed from: a */
    public final synchronized void mo54534a() {
        try {
            if (this.f47258c) {
                return;
            }
            this.f47258c = true;
            if (this.f47717h.m54229a("AppMetrica")) {
                this.f47718i.m55249a(this.f47716g);
            } else {
                this.f47256a.m54946c();
                this.f47258c = false;
                super.mo54534a();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
