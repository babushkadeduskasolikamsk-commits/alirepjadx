package com.google.android.play.core.review;

import android.os.Bundle;
import android.os.RemoteException;
import i10.C15270j;
import r20.AbstractRunnableC20634j;

/* renamed from: com.google.android.play.core.review.f */
/* loaded from: classes5.dex */
public final class C11158f extends AbstractRunnableC20634j {

    /* renamed from: b */
    public final /* synthetic */ C15270j f34832b;

    /* renamed from: c */
    public final /* synthetic */ C11161i f34833c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11158f(C11161i c11161i, C15270j c15270j, C15270j c15270j2) {
        super(c15270j);
        this.f34833c = c11161i;
        this.f34832b = c15270j2;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, r20.f] */
    @Override // r20.AbstractRunnableC20634j
    /* renamed from: a */
    public final void mo40428a() {
        try {
            ?? M66043e = this.f34833c.f34839a.m66043e();
            String str = this.f34833c.f34840b;
            Bundle bundleM40433a = AbstractC11162j.m40433a();
            C11161i c11161i = this.f34833c;
            M66043e.mo66019X1(str, bundleM40433a, new BinderC11160h(c11161i, this.f34832b, c11161i.f34840b));
        } catch (RemoteException e11) {
            C11161i.f34838c.m66024c(e11, "error requesting in-app review for %s", this.f34833c.f34840b);
            this.f34832b.m53170d(new RuntimeException(e11));
        }
    }
}
