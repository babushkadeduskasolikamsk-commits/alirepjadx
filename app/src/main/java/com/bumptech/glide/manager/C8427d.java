package com.bumptech.glide.manager;

import android.content.Context;
import com.bumptech.glide.manager.InterfaceC8425b;

/* renamed from: com.bumptech.glide.manager.d */
/* loaded from: classes.dex */
public final class C8427d implements InterfaceC8425b {

    /* renamed from: a */
    public final Context f25993a;

    /* renamed from: b */
    public final InterfaceC8425b.a f25994b;

    public C8427d(Context context, InterfaceC8425b.a aVar) {
        this.f25993a = context.getApplicationContext();
        this.f25994b = aVar;
    }

    /* renamed from: b */
    public final void m31761b() {
        C8440q.m31787a(this.f25993a).m31790d(this.f25994b);
    }

    /* renamed from: c */
    public final void m31762c() {
        C8440q.m31787a(this.f25993a).m31791e(this.f25994b);
    }

    @Override // com.bumptech.glide.manager.InterfaceC8434k
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.manager.InterfaceC8434k
    public void onStart() {
        m31761b();
    }

    @Override // com.bumptech.glide.manager.InterfaceC8434k
    public void onStop() {
        m31762c();
    }
}
