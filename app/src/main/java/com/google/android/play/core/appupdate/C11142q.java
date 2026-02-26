package com.google.android.play.core.appupdate;

import android.os.RemoteException;
import i10.C15270j;
import n20.AbstractRunnableC19359q;

/* renamed from: com.google.android.play.core.appupdate.q */
/* loaded from: classes5.dex */
public final class C11142q extends AbstractRunnableC19359q {

    /* renamed from: b */
    public final /* synthetic */ String f34801b;

    /* renamed from: c */
    public final /* synthetic */ C15270j f34802c;

    /* renamed from: d */
    public final /* synthetic */ C11145t f34803d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11142q(C11145t c11145t, C15270j c15270j, String str, C15270j c15270j2) {
        super(c15270j);
        this.f34803d = c11145t;
        this.f34801b = str;
        this.f34802c = c15270j2;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, n20.k] */
    @Override // n20.AbstractRunnableC19359q
    /* renamed from: a */
    public final void mo40406a() {
        try {
            ?? M62077e = this.f34803d.f34811a.m62077e();
            C11145t c11145t = this.f34803d;
            M62077e.mo62092L(c11145t.f34812b, C11145t.m40410b(c11145t, this.f34801b), new BinderC11144s(this.f34803d, this.f34802c, this.f34801b));
        } catch (RemoteException e11) {
            C11145t.f34809e.m62097b(e11, "requestUpdateInfo(%s)", this.f34801b);
            this.f34802c.m53170d(new RuntimeException(e11));
        }
    }
}
