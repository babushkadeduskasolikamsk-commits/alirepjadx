package com.aliexpress.aer.login.p077ui;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.ui.m */
/* loaded from: classes4.dex */
public final class C6454m {

    /* renamed from: a */
    public final Function0 f21071a;

    /* renamed from: b */
    public boolean f21072b;

    public C6454m(Function0 track) {
        Intrinsics.checkNotNullParameter(track, "track");
        this.f21071a = track;
    }

    /* renamed from: a */
    public final void m25206a(boolean z11) {
        if (z11 || !this.f21072b) {
            this.f21071a.invoke();
            this.f21072b = true;
        }
    }
}
