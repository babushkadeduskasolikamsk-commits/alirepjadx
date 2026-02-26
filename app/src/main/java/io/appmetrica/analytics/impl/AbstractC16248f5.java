package io.appmetrica.analytics.impl;

import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.f5 */
/* loaded from: classes6.dex */
public abstract class AbstractC16248f5 {

    /* renamed from: a */
    public final C16348j5 f47645a;

    /* renamed from: b */
    public final String f47646b = "[ComponentMigrationToV113]";

    public AbstractC16248f5(C16348j5 c16348j5) {
        this.f47645a = c16348j5;
    }

    @NotNull
    /* renamed from: a */
    public final C16348j5 m54785a() {
        return this.f47645a;
    }

    @NotNull
    /* renamed from: b */
    public final String m54787b() {
        return this.f47646b;
    }

    /* renamed from: b */
    public abstract boolean mo54788b(int i11);

    /* renamed from: c */
    public abstract void mo54789c();

    /* renamed from: a */
    public final void m54786a(int i11) {
        if (mo54788b(i11)) {
            mo54789c();
        }
    }
}
