package io.appmetrica.analytics.impl;

import android.content.Context;
import java.io.File;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.oe */
/* loaded from: classes6.dex */
public final class C16482oe implements InterfaceC15716J6 {

    /* renamed from: a */
    public final InterfaceC16334ig f48300a;

    public C16482oe(@NotNull InterfaceC16334ig interfaceC16334ig) {
        this.f48300a = interfaceC16334ig;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15716J6
    @NotNull
    /* renamed from: a */
    public final File mo53920a(@NotNull Context context, @NotNull String str) {
        return context.getDatabasePath(this.f48300a.mo53827a(str));
    }
}
