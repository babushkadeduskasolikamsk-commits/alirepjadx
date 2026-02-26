package com.p125uc.sandboxExport;

import android.os.IBinder;
import com.p125uc.sandboxExport.PreStartup;

/* renamed from: com.uc.sandboxExport.e */
/* loaded from: classes5.dex */
final class RunnableC13067e implements Runnable {

    /* renamed from: a */
    final /* synthetic */ IBinder f38767a;

    /* renamed from: b */
    final /* synthetic */ PreStartup.ServiceConnectionC13059a f38768b;

    public RunnableC13067e(PreStartup.ServiceConnectionC13059a serviceConnectionC13059a, IBinder iBinder) {
        this.f38768b = serviceConnectionC13059a;
        this.f38767a = iBinder;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PreStartup.ServiceConnectionC13059a.m46808a(this.f38768b, this.f38767a);
    }
}
