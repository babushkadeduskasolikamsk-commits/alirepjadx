package com.google.android.play.core.appupdate;

import android.os.Bundle;
import i10.C15270j;
import n20.AbstractBinderC19354l;
import n20.C19358p;

/* renamed from: com.google.android.play.core.appupdate.r */
/* loaded from: classes5.dex */
public abstract class AbstractBinderC11143r extends AbstractBinderC19354l {

    /* renamed from: a */
    public final C19358p f34804a;

    /* renamed from: g */
    public final C15270j f34805g;

    /* renamed from: h */
    public final /* synthetic */ C11145t f34806h;

    public AbstractBinderC11143r(C11145t c11145t, C19358p c19358p, C15270j c15270j) {
        this.f34806h = c11145t;
        this.f34804a = c19358p;
        this.f34805g = c15270j;
    }

    @Override // n20.InterfaceC19355m
    /* renamed from: I1 */
    public void mo40407I1(Bundle bundle) {
        this.f34806h.f34811a.m62080u(this.f34805g);
        this.f34804a.m62098c("onRequestInfo", new Object[0]);
    }

    @Override // n20.InterfaceC19355m
    /* renamed from: a */
    public void mo40408a(Bundle bundle) {
        this.f34806h.f34811a.m62080u(this.f34805g);
        this.f34804a.m62098c("onCompleteUpdate", new Object[0]);
    }
}
