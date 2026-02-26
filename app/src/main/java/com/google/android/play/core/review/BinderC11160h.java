package com.google.android.play.core.review;

import android.app.PendingIntent;
import android.os.Bundle;
import i10.C15270j;
import r20.C20633i;

/* renamed from: com.google.android.play.core.review.h */
/* loaded from: classes5.dex */
public final class BinderC11160h extends AbstractBinderC11159g {

    /* renamed from: i */
    public final String f34837i;

    public BinderC11160h(C11161i c11161i, C15270j c15270j, String str) {
        super(c11161i, new C20633i("OnRequestInstallCallback"), c15270j);
        this.f34837i = str;
    }

    @Override // com.google.android.play.core.review.AbstractBinderC11159g, r20.InterfaceC20632h
    /* renamed from: a */
    public final void mo40429a(Bundle bundle) {
        super.mo40429a(bundle);
        this.f34835g.m53171e(new zza((PendingIntent) bundle.get("confirmation_intent"), bundle.getBoolean("is_review_no_op")));
    }
}
