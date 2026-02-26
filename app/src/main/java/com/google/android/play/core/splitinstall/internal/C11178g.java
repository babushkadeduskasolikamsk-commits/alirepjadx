package com.google.android.play.core.splitinstall.internal;

import android.content.Context;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.concurrent.Executor;
import s20.C21385a;
import s20.C21390f;
import s20.C21404t;
import t20.InterfaceC21681b0;
import t20.InterfaceC21721z;

/* renamed from: com.google.android.play.core.splitinstall.internal.g */
/* loaded from: classes.dex */
public final class C11178g implements InterfaceC21681b0 {

    /* renamed from: a */
    public final Context f34869a;

    /* renamed from: b */
    public final C21390f f34870b;

    /* renamed from: c */
    public final C11182i f34871c;

    /* renamed from: d */
    public final Executor f34872d;

    /* renamed from: e */
    public final C21404t f34873e;

    public C11178g(Context context, Executor executor, C11182i c11182i, C21390f c21390f, C21404t c21404t) {
        this.f34869a = context;
        this.f34870b = c21390f;
        this.f34871c = c11182i;
        this.f34872d = executor;
        this.f34873e = c21404t;
    }

    /* renamed from: c */
    public static /* bridge */ /* synthetic */ void m40461c(C11178g c11178g, List list, InterfaceC21721z interfaceC21721z) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        Integer numM40464e = c11178g.m40464e(list);
        if (numM40464e == null) {
            return;
        }
        if (numM40464e.intValue() == 0) {
            interfaceC21721z.mo69509c();
        } else {
            interfaceC21721z.mo69508a(numM40464e.intValue());
        }
    }

    /* renamed from: d */
    public static /* bridge */ /* synthetic */ void m40462d(C11178g c11178g, InterfaceC21721z interfaceC21721z) {
        try {
            if (C21385a.m68671f(AbstractC11183i0.m40484a(c11178g.f34869a))) {
                interfaceC21721z.zza();
            } else {
                Log.e("SplitCompat", "Emulating splits failed.");
                interfaceC21721z.mo69508a(-12);
            }
        } catch (Exception e11) {
            Log.e("SplitCompat", "Error emulating splits.", e11);
            interfaceC21721z.mo69508a(-12);
        }
    }

    @Override // t20.InterfaceC21681b0
    /* renamed from: a */
    public final void mo40463a(List list, InterfaceC21721z interfaceC21721z) {
        if (!C21385a.m68672g()) {
            throw new IllegalStateException("Ingestion should only be called in SplitCompat mode.");
        }
        this.f34872d.execute(new RunnableC11176f(this, list, interfaceC21721z));
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x0140 A[Catch: Exception -> 0x013b, TRY_LEAVE, TryCatch #7 {Exception -> 0x013b, blocks: (B:3:0x0004, B:95:0x0140, B:93:0x013d, B:90:0x0137, B:87:0x0132, B:5:0x0016, B:11:0x0022, B:12:0x0026, B:14:0x002d, B:52:0x00b1, B:61:0x00c2, B:60:0x00bf, B:62:0x00c3, B:64:0x00cf, B:66:0x00d7, B:68:0x00df, B:69:0x00ed, B:71:0x00f1, B:84:0x0128, B:74:0x0103, B:78:0x010d, B:80:0x0115, B:82:0x011c, B:83:0x0122), top: B:112:0x0004, inners: #8, #11 }] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Integer m40464e(java.util.List r14) throws java.lang.IllegalAccessException, java.io.IOException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 334
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.play.core.splitinstall.internal.C11178g.m40464e(java.util.List):java.lang.Integer");
    }
}
