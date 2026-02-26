package com.google.android.play.core.appupdate;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import o20.InterfaceC19559a;

/* renamed from: com.google.android.play.core.appupdate.k */
/* loaded from: classes5.dex */
public final class C11136k implements InterfaceC11126b {

    /* renamed from: a */
    public final C11145t f34790a;

    /* renamed from: b */
    public final C11134i f34791b;

    /* renamed from: c */
    public final Context f34792c;

    /* renamed from: d */
    public final Handler f34793d = new Handler(Looper.getMainLooper());

    public C11136k(C11145t c11145t, C11134i c11134i, Context context) {
        this.f34790a = c11145t;
        this.f34791b = c11134i;
        this.f34792c = context;
    }

    @Override // com.google.android.play.core.appupdate.InterfaceC11126b
    /* renamed from: a */
    public final boolean mo40391a(C11124a c11124a, int i11, InterfaceC19559a interfaceC19559a, int i12) {
        return m40403c(c11124a, interfaceC19559a, AbstractC11129d.m40394c(i11), i12);
    }

    @Override // com.google.android.play.core.appupdate.InterfaceC11126b
    /* renamed from: b */
    public final Task mo40392b() {
        return this.f34790a.m40417c(this.f34792c.getPackageName());
    }

    /* renamed from: c */
    public final boolean m40403c(C11124a c11124a, InterfaceC19559a interfaceC19559a, AbstractC11129d abstractC11129d, int i11) {
        if (c11124a == null || interfaceC19559a == null || abstractC11129d == null || !c11124a.m40385a(abstractC11129d) || c11124a.m40389f()) {
            return false;
        }
        c11124a.m40388e();
        interfaceC19559a.mo22357a(c11124a.m40387c(abstractC11129d).getIntentSender(), i11, null, 0, 0, 0, null);
        return true;
    }
}
