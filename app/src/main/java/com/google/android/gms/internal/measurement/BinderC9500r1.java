package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.google.android.gms.internal.measurement.r1 */
/* loaded from: classes5.dex */
public final class BinderC9500r1 extends AbstractBinderC9583w1 {

    /* renamed from: a */
    public final AtomicReference f29292a = new AtomicReference();

    /* renamed from: g */
    public boolean f29293g;

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0003, code lost:
    
        r3 = r3.get("r");
     */
    /* renamed from: E2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object m35473E2(android.os.Bundle r3, java.lang.Class r4) {
        /*
            r0 = 0
            if (r3 == 0) goto L2c
            java.lang.String r1 = "r"
            java.lang.Object r3 = r3.get(r1)
            if (r3 == 0) goto L2c
            java.lang.Object r3 = r4.cast(r3)     // Catch: java.lang.ClassCastException -> L10
            return r3
        L10:
            r0 = move-exception
            java.lang.String r4 = r4.getCanonicalName()
            java.lang.Class r3 = r3.getClass()
            java.lang.String r3 = r3.getCanonicalName()
            r1 = 2
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r2 = 0
            r1[r2] = r4
            r4 = 1
            r1[r4] = r3
            java.lang.String r3 = "Unexpected object type. Expected, Received: %s, %s"
            java.lang.String.format(r3, r1)
            throw r0
        L2c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.BinderC9500r1.m35473E2(android.os.Bundle, java.lang.Class):java.lang.Object");
    }

    /* renamed from: B2 */
    public final String m35474B2(long j11) {
        return (String) m35473E2(m35476D2(j11), String.class);
    }

    /* renamed from: C2 */
    public final Long m35475C2(long j11) {
        return (Long) m35473E2(m35476D2(j11), Long.class);
    }

    /* renamed from: D2 */
    public final Bundle m35476D2(long j11) {
        Bundle bundle;
        AtomicReference atomicReference = this.f29292a;
        synchronized (atomicReference) {
            if (!this.f29293g) {
                try {
                    atomicReference.wait(j11);
                } catch (InterruptedException unused) {
                    return null;
                }
            }
            bundle = (Bundle) this.f29292a.get();
        }
        return bundle;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9599x1
    /* renamed from: a */
    public final void mo35477a(Bundle bundle) {
        AtomicReference atomicReference = this.f29292a;
        synchronized (atomicReference) {
            try {
                try {
                    atomicReference.set(bundle);
                    this.f29293g = true;
                } finally {
                    this.f29292a.notify();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
