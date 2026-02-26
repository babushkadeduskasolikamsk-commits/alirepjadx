package com.bumptech.glide.manager;

import android.content.Context;
import android.util.Log;
import androidx.core.content.ContextCompat;
import com.bumptech.glide.manager.InterfaceC8425b;

/* renamed from: com.bumptech.glide.manager.e */
/* loaded from: classes.dex */
public class C8428e implements InterfaceC8426c {
    @Override // com.bumptech.glide.manager.InterfaceC8426c
    /* renamed from: a */
    public InterfaceC8425b mo31760a(Context context, InterfaceC8425b.a aVar) {
        boolean z11 = ContextCompat.m6897a(context, "android.permission.ACCESS_NETWORK_STATE") == 0;
        Log.isLoggable("ConnectivityMonitor", 3);
        return z11 ? new C8427d(context, aVar) : new C8436m();
    }
}
