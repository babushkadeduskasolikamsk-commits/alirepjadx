package com.google.android.play.core.splitinstall;

import androidx.annotation.Nullable;
import java.util.concurrent.atomic.AtomicReference;
import t20.InterfaceC21679a0;
import t20.InterfaceC21681b0;

/* loaded from: classes.dex */
public enum zzo implements InterfaceC21679a0 {
    INSTANCE;

    private static final AtomicReference zzb = new AtomicReference(null);

    @Override // t20.InterfaceC21679a0
    @Nullable
    public final InterfaceC21681b0 zza() {
        return (InterfaceC21681b0) zzb.get();
    }

    public final void zzb(InterfaceC21681b0 interfaceC21681b0) {
        zzb.set(interfaceC21681b0);
    }
}
