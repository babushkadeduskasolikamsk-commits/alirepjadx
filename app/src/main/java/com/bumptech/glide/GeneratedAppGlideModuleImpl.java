package com.bumptech.glide;

import android.content.Context;
import android.util.Log;
import com.alibaba.aliexpress.painter.image.plugin.glide.PainterGlideModule;
import java.util.Collections;
import java.util.Set;

/* loaded from: classes.dex */
final class GeneratedAppGlideModuleImpl extends GeneratedAppGlideModule {

    /* renamed from: a */
    public final PainterGlideModule f25480a = new PainterGlideModule();

    public GeneratedAppGlideModuleImpl(Context context) {
        Log.isLoggable("Glide", 3);
    }

    @Override // p474ov.AbstractC19978c
    /* renamed from: a */
    public void mo31179a(Context context, ComponentCallbacks2C8299c componentCallbacks2C8299c, Registry registry) {
        this.f25480a.mo31179a(context, componentCallbacks2C8299c, registry);
    }

    @Override // p474ov.AbstractC19976a
    /* renamed from: b */
    public void mo17212b(Context context, C8300d c8300d) {
        this.f25480a.mo17212b(context, c8300d);
    }

    @Override // p474ov.AbstractC19976a
    /* renamed from: c */
    public boolean mo31180c() {
        return this.f25480a.mo31180c();
    }

    @Override // com.bumptech.glide.GeneratedAppGlideModule
    /* renamed from: d */
    public Set mo31177d() {
        return Collections.EMPTY_SET;
    }

    @Override // com.bumptech.glide.GeneratedAppGlideModule
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public C8297a mo31178e() {
        return new C8297a();
    }
}
