package com.p125uc.webview.export.internal.setup;

import android.webkit.ValueCallback;
import com.p125uc.webview.export.internal.setup.C13152ae;
import com.p125uc.webview.export.internal.setup.C13176bb;
import com.p125uc.webview.export.internal.utility.Log;

/* renamed from: com.uc.webview.export.internal.setup.bc */
/* loaded from: classes5.dex */
final class C13177bc implements ValueCallback<Object> {

    /* renamed from: a */
    final /* synthetic */ C13176bb.a f39261a;

    public C13177bc(C13176bb.a aVar) {
        this.f39261a = aVar;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        Log.m47241d("ThickSetupTask", "task observer : " + obj);
        if (obj instanceof UCSetupException) {
            if (AbstractC13195bu.m47077d() == C13152ae.d.f39132b) {
                throw ((UCSetupException) obj);
            }
            this.f39261a.f39296f.setException((UCSetupException) obj);
        } else if (obj instanceof C13152ae.c) {
            C13152ae.c cVar = (C13152ae.c) obj;
            if (cVar.f39126c == C13152ae.f.f39138c && C13152ae.b.CHECK_OLD_KERNEL.equals(cVar.f39124a)) {
                this.f39261a.mo47069b();
            }
        }
    }
}
