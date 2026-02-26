package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;

/* renamed from: io.appmetrica.analytics.impl.g */
/* loaded from: classes6.dex */
public abstract class AbstractC16267g implements InterfaceC16697x4 {

    /* renamed from: a */
    public final Context f47702a;

    /* renamed from: b */
    public final C16133ag f47703b;

    public AbstractC16267g(@NonNull Context context, @NonNull C16133ag c16133ag) {
        this.f47702a = context.getApplicationContext();
        this.f47703b = c16133ag;
        c16133ag.m54581a(this);
        C16278ga.m54855h().m54866k().mo55502b(this);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16697x4
    /* renamed from: a */
    public final void mo53831a(@NonNull C15954T5 c15954t5, @NonNull C15639G4 c15639g4) {
        mo54533b(c15954t5, c15639g4);
    }

    @NonNull
    /* renamed from: b */
    public final C16133ag m54834b() {
        return this.f47703b;
    }

    /* renamed from: b */
    public abstract void mo54533b(@NonNull C15954T5 c15954t5, @NonNull C15639G4 c15639g4);

    @NonNull
    /* renamed from: c */
    public final Context m54835c() {
        return this.f47702a;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16697x4
    /* renamed from: a */
    public final void mo53830a() {
        this.f47703b.m54583b(this);
        C16278ga.f47728C.m54865j().mo55500a(this);
    }
}
