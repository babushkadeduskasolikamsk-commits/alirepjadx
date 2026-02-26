package com.fusion;

import kotlinx.coroutines.AbstractC18431j;

/* loaded from: classes4.dex */
public final class FusionContext$updatePoint$1 implements InterfaceC8854o {

    /* renamed from: a */
    public boolean f26554a;

    /* renamed from: b */
    public final /* synthetic */ FusionContext f26555b;

    public FusionContext$updatePoint$1(FusionContext fusionContext) {
        this.f26555b = fusionContext;
    }

    @Override // com.fusion.InterfaceC8854o
    /* renamed from: a */
    public void mo32436a() {
        this.f26554a = false;
    }

    @Override // com.fusion.InterfaceC8854o
    /* renamed from: b */
    public void mo32437b(boolean z11) {
        if (z11) {
            AbstractC18431j.m59116d(this.f26555b.mo32424p(), null, null, new FusionContext$updatePoint$1$onCommit$1(this, this.f26555b, null), 3, null);
        } else {
            this.f26554a = false;
            this.f26555b.m32403I();
        }
    }

    /* renamed from: d */
    public final void m32438d() {
        if (this.f26554a) {
            return;
        }
        this.f26554a = true;
        C8775g.f27107e.m32935a(this);
    }
}
