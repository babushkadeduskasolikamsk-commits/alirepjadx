package com.google.android.gms.common.api.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import b00.AbstractC3172k1;

/* loaded from: classes5.dex */
public final class zabs extends BroadcastReceiver {

    /* renamed from: a */
    public Context f28199a;

    /* renamed from: b */
    public final AbstractC3172k1 f28200b;

    public zabs(AbstractC3172k1 abstractC3172k1) {
        this.f28200b = abstractC3172k1;
    }

    /* renamed from: a */
    public final void m34089a(Context context) {
        this.f28199a = context;
    }

    /* renamed from: b */
    public final synchronized void m34090b() {
        try {
            Context context = this.f28199a;
            if (context != null) {
                context.unregisterReceiver(this);
            }
            this.f28199a = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
            this.f28200b.mo14742a();
            m34090b();
        }
    }
}
