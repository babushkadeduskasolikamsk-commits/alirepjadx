package com.p125uc.sandboxExport;

import android.content.ServiceConnection;
import com.p125uc.sandboxExport.PreStartup;

/* renamed from: com.uc.sandboxExport.d */
/* loaded from: classes5.dex */
final class RunnableC13066d implements Runnable {

    /* renamed from: a */
    final /* synthetic */ PreStartup.ServiceConnectionC13059a f38766a;

    public RunnableC13066d(PreStartup.ServiceConnectionC13059a serviceConnectionC13059a) {
        this.f38766a = serviceConnectionC13059a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PreStartup.ServiceConnectionC13059a serviceConnectionC13059a = this.f38766a;
        ServiceConnection serviceConnection = serviceConnectionC13059a.f38739h;
        if (serviceConnection != null) {
            serviceConnection.onServiceConnected(serviceConnectionC13059a.f38737f, serviceConnectionC13059a.f38738g);
        }
    }
}
