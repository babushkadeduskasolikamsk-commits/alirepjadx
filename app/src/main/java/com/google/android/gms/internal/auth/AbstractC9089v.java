package com.google.android.gms.internal.auth;

import android.os.Binder;

/* renamed from: com.google.android.gms.internal.auth.v */
/* loaded from: classes5.dex */
public abstract /* synthetic */ class AbstractC9089v {
    /* renamed from: a */
    public static Object m34585a(InterfaceC9094w interfaceC9094w) {
        try {
            return interfaceC9094w.zza();
        } catch (SecurityException unused) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                return interfaceC9094w.zza();
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }
    }
}
