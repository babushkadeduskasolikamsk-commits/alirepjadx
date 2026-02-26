package io.appmetrica.analytics.impl;

import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.Fc */
/* loaded from: classes6.dex */
public final class C15622Fc extends AbstractC15951T2 {

    /* renamed from: b */
    public final String f46102b;

    public C15622Fc(@NotNull String str, @NotNull InterfaceC15580Dk interfaceC15580Dk) {
        super(interfaceC15580Dk);
        this.f46102b = str;
    }

    @Override // io.appmetrica.analytics.impl.AbstractC15951T2
    @NotNull
    /* renamed from: a */
    public final String mo53802a(@NotNull String str) {
        return str + '-' + this.f46102b;
    }
}
