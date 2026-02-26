package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreutils.internal.services.PackageManagerUtils;
import io.appmetrica.analytics.coreutils.internal.time.TimePassedChecker;

/* renamed from: io.appmetrica.analytics.impl.ec */
/* loaded from: classes6.dex */
public final class C16230ec extends C16348j5 implements InterfaceC15620Fa, InterfaceC15595Ea {

    /* renamed from: A */
    public final C16546r3 f47605A;

    /* renamed from: x */
    public final C15749Kf f47606x;

    /* renamed from: y */
    public final C15845Of f47607y;

    /* renamed from: z */
    public final C15616F6 f47608z;

    public C16230ec(@NonNull Context context, @NonNull C16539ql c16539ql, @NonNull C16173c5 c16173c5, @NonNull C15614F4 c15614f4, @NonNull C15749Kf c15749Kf, @NonNull C15616F6 c15616f6, @NonNull AbstractC16298h5 abstractC16298h5) {
        this(context, c16173c5, c16539ql, c15614f4, new C16243f0(), new TimePassedChecker(), new C16255fc(context, c16173c5, c15614f4, abstractC16298h5, c16539ql, new C16104Zb(c15616f6), C16278ga.m54855h().m54876u().m53644d(), PackageManagerUtils.getAppVersionCodeInt(context), C16278ga.m54855h().m54876u(), C16278ga.m54855h().m54864i()), c15749Kf, c15616f6);
    }

    @Override // io.appmetrica.analytics.impl.C16348j5
    /* renamed from: C */
    public final void mo54760C() {
        this.f47606x.m53950a(this.f47607y);
    }

    /* renamed from: D */
    public final boolean m54761D() {
        boolean zOptBoolean;
        C16741yn c16741yn = this.f47973v;
        synchronized (c16741yn) {
            zOptBoolean = c16741yn.f48915a.m55623a().optBoolean("referrer_handled", false);
        }
        return zOptBoolean;
    }

    @Override // io.appmetrica.analytics.impl.C16348j5, io.appmetrica.analytics.impl.InterfaceC15695Ia, io.appmetrica.analytics.impl.InterfaceC16703xa
    /* renamed from: a */
    public final synchronized void mo53884a(@NonNull C15614F4 c15614f4) {
        super.mo53884a(c15614f4);
        this.f47608z.m53797a(c15614f4.f46092i);
    }

    @Override // io.appmetrica.analytics.impl.C16348j5, io.appmetrica.analytics.impl.InterfaceC16703xa
    @NonNull
    /* renamed from: c */
    public final EnumC15906R5 mo54118c() {
        return EnumC15906R5.f46763b;
    }

    @Override // io.appmetrica.analytics.impl.C16348j5, io.appmetrica.analytics.impl.InterfaceC15695Ia, io.appmetrica.analytics.impl.InterfaceC16113Zk
    /* renamed from: a */
    public final void mo53887a(@NonNull C16539ql c16539ql) {
        synchronized (this) {
            this.f47963l.m55470a(c16539ql);
            this.f47968q.m55206b();
        }
        this.f47605A.mo53935a(c16539ql);
    }

    public C16230ec(Context context, C16173c5 c16173c5, C16539ql c16539ql, C15614F4 c15614f4, C16243f0 c16243f0, TimePassedChecker timePassedChecker, C16255fc c16255fc, C15749Kf c15749Kf, C15616F6 c15616f6) {
        super(context, c16173c5, c16243f0, timePassedChecker, c16255fc);
        this.f47606x = c15749Kf;
        C16005V8 c16005v8M54997j = m54997j();
        c16005v8M54997j.m54347a(EnumC15935Sa.EVENT_TYPE_REGULAR, new C16284gg(c16005v8M54997j.m54348b()));
        this.f47607y = c16255fc.m54812b(this);
        this.f47608z = c15616f6;
        C16546r3 c16546r3M54811a = c16255fc.m54811a(this);
        this.f47605A = c16546r3M54811a;
        c16546r3M54811a.m55301a(c16539ql, c15614f4.f46096m);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15595Ea
    /* renamed from: a */
    public final void mo53770a() {
        C16741yn c16741yn = this.f47973v;
        synchronized (c16741yn) {
            C16766zn c16766zn = c16741yn.f48915a;
            c16766zn.m55624a(c16766zn.m55623a().put("referrer_handled", true));
        }
    }
}
