package com.p125uc.sandboxExport;

import android.os.HandlerThread;
import com.p125uc.sandboxExport.PreStartup;

/* renamed from: com.uc.sandboxExport.g */
/* loaded from: classes5.dex */
final class HandlerThreadC13069g extends HandlerThread {

    /* renamed from: a */
    final /* synthetic */ PreStartup.C13060b f38770a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerThreadC13069g(PreStartup.C13060b c13060b, String str) {
        super(str, 0);
        this.f38770a = c13060b;
    }

    @Override // android.os.HandlerThread
    public final void onLooperPrepared() {
        synchronized (this.f38770a.f38742a) {
            this.f38770a.f38742a.notify();
        }
    }
}
