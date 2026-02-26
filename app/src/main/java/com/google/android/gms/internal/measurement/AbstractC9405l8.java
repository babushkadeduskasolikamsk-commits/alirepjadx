package com.google.android.gms.internal.measurement;

import android.os.Binder;

/* renamed from: com.google.android.gms.internal.measurement.l8 */
/* loaded from: classes5.dex */
public abstract /* synthetic */ class AbstractC9405l8 {
    /* renamed from: a */
    public static Object m35145a(InterfaceC9388k8 interfaceC9388k8) {
        try {
            return interfaceC9388k8.zza();
        } catch (SecurityException unused) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                return interfaceC9388k8.zza();
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }
    }
}
