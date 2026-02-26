package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.InterfaceC9599x1;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.m9 */
/* loaded from: classes.dex */
public final class RunnableC10563m9 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC9599x1 f31935a;

    /* renamed from: b */
    public final /* synthetic */ C10580na f31936b;

    public RunnableC10563m9(C10580na c10580na, InterfaceC9599x1 interfaceC9599x1) {
        this.f31935a = interfaceC9599x1;
        Objects.requireNonNull(c10580na);
        this.f31936b = c10580na;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r8 = this;
            com.google.android.gms.measurement.internal.na r0 = r8.f31936b
            com.google.android.gms.measurement.internal.e7 r1 = r0.f31753a
            com.google.android.gms.measurement.internal.gd r1 = r1.m36907z()
            com.google.android.gms.measurement.internal.e7 r1 = r1.f31753a
            com.google.android.gms.measurement.internal.i6 r2 = r1.m36905x()
            com.google.android.gms.measurement.internal.l8 r2 = r2.m37087w()
            com.google.android.gms.measurement.internal.zzjj r3 = com.google.android.gms.measurement.internal.zzjj.ANALYTICS_STORAGE
            boolean r2 = r2.m37203o(r3)
            r3 = 0
            if (r2 != 0) goto L2a
            com.google.android.gms.measurement.internal.u5 r1 = r1.mo36887a()
            com.google.android.gms.measurement.internal.s5 r1 = r1.m37585t()
            java.lang.String r2 = "Analytics storage consent denied; will not get session id"
            r1.m37556a(r2)
        L28:
            r1 = r3
            goto L5b
        L2a:
            com.google.android.gms.measurement.internal.i6 r2 = r1.m36905x()
            n00.f r4 = r1.mo36891e()
            long r4 = r4.currentTimeMillis()
            boolean r2 = r2.m37077A(r4)
            if (r2 != 0) goto L28
            com.google.android.gms.measurement.internal.i6 r2 = r1.m36905x()
            com.google.android.gms.measurement.internal.f6 r2 = r2.f31801r
            long r4 = r2.m36933a()
            r6 = 0
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 != 0) goto L4d
            goto L28
        L4d:
            com.google.android.gms.measurement.internal.i6 r1 = r1.m36905x()
            com.google.android.gms.measurement.internal.f6 r1 = r1.f31801r
            long r1 = r1.m36933a()
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
        L5b:
            if (r1 == 0) goto L6d
            com.google.android.gms.measurement.internal.e7 r0 = r0.f31753a
            com.google.android.gms.internal.measurement.x1 r2 = r8.f31935a
            com.google.android.gms.measurement.internal.pe r0 = r0.m36874C()
            long r3 = r1.longValue()
            r0.m37428b0(r2, r3)
            return
        L6d:
            com.google.android.gms.internal.measurement.x1 r0 = r8.f31935a     // Catch: android.os.RemoteException -> L73
            r0.mo35477a(r3)     // Catch: android.os.RemoteException -> L73
            return
        L73:
            r0 = move-exception
            com.google.android.gms.measurement.internal.na r1 = r8.f31936b
            com.google.android.gms.measurement.internal.e7 r1 = r1.f31753a
            com.google.android.gms.measurement.internal.u5 r1 = r1.mo36887a()
            com.google.android.gms.measurement.internal.s5 r1 = r1.m37580o()
            java.lang.String r2 = "getSessionId failed with exception"
            r1.m37557b(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.RunnableC10563m9.run():void");
    }
}
