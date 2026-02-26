package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.ICrashTransformer;

/* renamed from: io.appmetrica.analytics.impl.dh */
/* loaded from: classes6.dex */
public final class C16210dh extends AbstractC16424m6 {

    /* renamed from: d */
    public final C16019Vm f47544d;

    public C16210dh(@NonNull Context context, @NonNull C16019Vm c16019Vm, @NonNull InterfaceC16399l6 interfaceC16399l6, @Nullable ICrashTransformer iCrashTransformer) {
        this(c16019Vm, interfaceC16399l6, iCrashTransformer, new C15644G9(context));
    }

    @NonNull
    @VisibleForTesting
    /* renamed from: c */
    public final C16019Vm m54721c() {
        return this.f47544d;
    }

    public C16210dh(C16019Vm c16019Vm, InterfaceC16399l6 interfaceC16399l6, ICrashTransformer iCrashTransformer, C15644G9 c15644g9) {
        super(interfaceC16399l6, iCrashTransformer, c15644g9);
        this.f47544d = c16019Vm;
    }
}
