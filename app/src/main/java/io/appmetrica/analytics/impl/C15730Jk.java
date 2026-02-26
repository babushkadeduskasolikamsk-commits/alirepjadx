package io.appmetrica.analytics.impl;

import android.content.Context;
import javax.net.ssl.SSLSocketFactory;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: io.appmetrica.analytics.impl.Jk */
/* loaded from: classes6.dex */
public final class C15730Jk implements InterfaceC16146b3 {

    /* renamed from: a */
    public final Context f46365a;

    public C15730Jk(@NotNull Context context) {
        this.f46365a = context;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16146b3, io.appmetrica.analytics.impl.InterfaceC16664vl
    /* renamed from: a */
    public final void mo53935a(@NotNull C16539ql c16539ql) {
    }

    @Override // io.appmetrica.analytics.coreapi.internal.p303io.SslSocketFactoryProvider
    @Nullable
    public final SSLSocketFactory getSslSocketFactory() {
        return null;
    }

    @NotNull
    /* renamed from: a */
    public final Context m53934a() {
        return this.f46365a;
    }
}
