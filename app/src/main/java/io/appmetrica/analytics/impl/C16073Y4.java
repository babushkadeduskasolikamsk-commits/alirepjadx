package io.appmetrica.analytics.impl;

import java.util.Arrays;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.Y4 */
/* loaded from: classes6.dex */
public final class C16073Y4 implements InterfaceC16051X6 {

    /* renamed from: a */
    public final String f47125a;

    /* renamed from: b */
    public final String f47126b;

    public C16073Y4(@NotNull C16173c5 c16173c5) {
        this.f47125a = String.format("component_%s.db", Arrays.copyOf(new Object[]{c16173c5.mo54654c() ? "main" : c16173c5.m54652a()}, 1));
        this.f47126b = "db_metrica_" + c16173c5;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16051X6
    @NotNull
    /* renamed from: a */
    public final String mo53725a() {
        return this.f47126b;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16051X6
    @NotNull
    /* renamed from: b */
    public final String mo53726b() {
        return this.f47125a;
    }
}
