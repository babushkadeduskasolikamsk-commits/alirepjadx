package com.p125uc.webview.export.internal.setup;

import android.webkit.ValueCallback;
import com.p125uc.webview.export.internal.setup.C13152ae;
import com.p125uc.webview.export.internal.setup.C13182bh;
import com.p125uc.webview.export.internal.utility.Log;

/* renamed from: com.uc.webview.export.internal.setup.bi */
/* loaded from: classes5.dex */
final class C13183bi implements ValueCallback<Object> {

    /* renamed from: a */
    final /* synthetic */ C13182bh.a f39277a;

    public C13183bi(C13182bh.a aVar) {
        this.f39277a = aVar;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        Log.m47241d("ThinSetupTask", "task observer : " + obj);
        if (obj instanceof UCSetupException) {
            if (AbstractC13195bu.m47077d() == C13152ae.d.f39132b) {
                throw ((UCSetupException) obj);
            }
            this.f39277a.f39296f.setException((UCSetupException) obj);
        } else if (obj instanceof C13152ae.c) {
            C13152ae.c cVar = (C13152ae.c) obj;
            if (cVar.f39126c == C13152ae.f.f39138c) {
                if (C13152ae.b.LOAD_SDK_SHELL.equals(cVar.f39124a)) {
                    C13182bh.a.m47070a(this.f39277a);
                    C13182bh.a.m47071b(this.f39277a);
                    C13182bh.a.m47072c(this.f39277a);
                } else if (C13152ae.b.VERIFY_CORE_JAR.equals(cVar.f39124a)) {
                    this.f39277a.mo47069b();
                }
            }
        }
    }
}
