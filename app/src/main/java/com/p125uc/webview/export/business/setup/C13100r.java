package com.p125uc.webview.export.business.setup;

import android.webkit.ValueCallback;
import com.p125uc.webview.export.business.C13082a;
import com.p125uc.webview.export.internal.setup.AbstractC13213l;
import com.p125uc.webview.export.internal.utility.C13264p;
import com.p125uc.webview.export.internal.utility.Log;
import java.io.IOException;

/* renamed from: com.uc.webview.export.business.setup.r */
/* loaded from: classes5.dex */
final class C13100r implements ValueCallback<AbstractC13213l> {

    /* renamed from: a */
    final /* synthetic */ String f38948a;

    /* renamed from: b */
    final /* synthetic */ String f38949b;

    /* renamed from: c */
    final /* synthetic */ C13098p f38950c;

    public C13100r(C13098p c13098p, String str, String str2) {
        this.f38950c = c13098p;
        this.f38948a = str;
        this.f38949b = str2;
    }

    @Override // android.webkit.ValueCallback
    public final /* synthetic */ void onReceiveValue(AbstractC13213l abstractC13213l) throws IOException {
        AbstractC13213l abstractC13213l2 = abstractC13213l;
        Log.m47241d(C13098p.f38942a, "setup callback.");
        abstractC13213l2.stop();
        this.f38950c.f38944b.m46862a(C13082a.c.f38892g);
        if (C13264p.m47393a((Boolean) this.f38950c.getOption("o_flag_odex_done"))) {
            C13098p.m46907a(this.f38948a, this.f38949b);
        }
        C13098p.m46906a(this.f38950c, abstractC13213l2);
    }
}
