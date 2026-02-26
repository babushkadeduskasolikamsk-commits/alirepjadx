package com.p125uc.webview.export.internal.setup;

import android.webkit.ValueCallback;

/* renamed from: com.uc.webview.export.internal.setup.ab */
/* loaded from: classes5.dex */
final class C13149ab implements ValueCallback<AbstractC13213l> {

    /* renamed from: a */
    final /* synthetic */ String f39100a;

    /* renamed from: b */
    final /* synthetic */ C13216o f39101b;

    public C13149ab(C13216o c13216o, String str) {
        this.f39101b = c13216o;
        this.f39100a = str;
    }

    @Override // android.webkit.ValueCallback
    public final /* synthetic */ void onReceiveValue(AbstractC13213l abstractC13213l) {
        AbstractC13213l abstractC13213l2 = abstractC13213l;
        try {
            new C13170aw();
            C13170aw.m47057a(this.f39101b.getContext().getApplicationContext(), this.f39100a, ((C13199by) abstractC13213l2).f39299a);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
