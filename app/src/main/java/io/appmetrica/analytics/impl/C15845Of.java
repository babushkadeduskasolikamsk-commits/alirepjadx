package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* renamed from: io.appmetrica.analytics.impl.Of */
/* loaded from: classes6.dex */
public class C15845Of {

    /* renamed from: a */
    public final InterfaceC15645Ga f46634a;

    /* renamed from: b */
    public final InterfaceC15725Jf f46635b;

    /* renamed from: c */
    public final InterfaceC15595Ea f46636c;

    public C15845Of(InterfaceC15645Ga interfaceC15645Ga, InterfaceC15725Jf interfaceC15725Jf, InterfaceC15595Ea interfaceC15595Ea) {
        this.f46634a = interfaceC15645Ga;
        this.f46635b = interfaceC15725Jf;
        this.f46636c = interfaceC15595Ea;
    }

    /* renamed from: a */
    public final void m54126a(@Nullable C15797Mf c15797Mf) {
        if (this.f46634a.mo53784a(c15797Mf)) {
            this.f46635b.mo53931a(c15797Mf);
            this.f46636c.mo53770a();
        }
    }

    @NonNull
    @VisibleForTesting
    /* renamed from: b */
    public final InterfaceC15725Jf m54127b() {
        return this.f46635b;
    }

    @NonNull
    @VisibleForTesting
    /* renamed from: c */
    public final InterfaceC15595Ea m54128c() {
        return this.f46636c;
    }

    @NonNull
    @VisibleForTesting
    /* renamed from: a */
    public final InterfaceC15645Ga m54125a() {
        return this.f46634a;
    }
}
