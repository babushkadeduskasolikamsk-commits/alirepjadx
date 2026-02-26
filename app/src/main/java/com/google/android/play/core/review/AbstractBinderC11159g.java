package com.google.android.play.core.review;

import android.os.Bundle;
import i10.C15270j;
import r20.AbstractBinderC20631g;
import r20.C20633i;
import r20.C20644t;

/* renamed from: com.google.android.play.core.review.g */
/* loaded from: classes5.dex */
public abstract class AbstractBinderC11159g extends AbstractBinderC20631g {

    /* renamed from: a */
    public final C20633i f34834a;

    /* renamed from: g */
    public final C15270j f34835g;

    /* renamed from: h */
    public final /* synthetic */ C11161i f34836h;

    public AbstractBinderC11159g(C11161i c11161i, C20633i c20633i, C15270j c15270j) {
        this.f34836h = c11161i;
        this.f34834a = c20633i;
        this.f34835g = c15270j;
    }

    @Override // r20.InterfaceC20632h
    /* renamed from: a */
    public void mo40429a(Bundle bundle) {
        C20644t c20644t = this.f34836h.f34839a;
        if (c20644t != null) {
            c20644t.m66046r(this.f34835g);
        }
        this.f34834a.m66025d("onGetLaunchReviewFlowInfo", new Object[0]);
    }
}
