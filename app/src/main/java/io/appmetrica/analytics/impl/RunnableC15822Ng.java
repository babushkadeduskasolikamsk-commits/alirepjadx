package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Bundle;

/* renamed from: io.appmetrica.analytics.impl.Ng */
/* loaded from: classes6.dex */
public final class RunnableC15822Ng implements Runnable {

    /* renamed from: a */
    public final Context f46599a;

    /* renamed from: b */
    public final C15954T5 f46600b;

    /* renamed from: c */
    public final Bundle f46601c;

    /* renamed from: d */
    public final C16622u4 f46602d;

    public RunnableC15822Ng(Context context, C15954T5 c15954t5, Bundle bundle, C16622u4 c16622u4) {
        this.f46599a = context;
        this.f46600b = c15954t5;
        this.f46601c = bundle;
        this.f46602d = c16622u4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C16297h4 c16297h4M54910a = C16297h4.m54910a(this.f46599a, this.f46601c);
        if (c16297h4M54910a == null) {
            return;
        }
        C16422m4 c16422m4M55097a = C16422m4.m55097a(c16297h4M54910a);
        C15578Di c15578DiM54874s = C16278ga.f47728C.m54874s();
        c15578DiM54874s.m53744a(c16297h4M54910a.f47799b.getAppVersion(), c16297h4M54910a.f47799b.getAppBuildNumber());
        c15578DiM54874s.m53743a(c16297h4M54910a.f47799b.getDeviceType());
        C15639G4 c15639g4 = new C15639G4(c16297h4M54910a);
        this.f46602d.m55466a(c16422m4M55097a, c15639g4).mo53831a(this.f46600b, c15639g4);
    }
}
