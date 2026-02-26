package com.fusion.engine.image.glide;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.InterfaceC8447f;
import kotlin.jvm.internal.Intrinsics;
import p533qv.InterfaceC20534i;

/* renamed from: com.fusion.engine.image.glide.d */
/* loaded from: classes.dex */
public final class C8645d implements InterfaceC8447f {

    /* renamed from: a */
    public final ColorStateList f26807a;

    public C8645d(ColorStateList colorStateList) {
        this.f26807a = colorStateList;
    }

    @Override // com.bumptech.glide.request.InterfaceC8447f
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public boolean mo17584j(Drawable resource, Object model, InterfaceC20534i target, DataSource dataSource, boolean z11) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        resource.setTintList(this.f26807a);
        return false;
    }

    @Override // com.bumptech.glide.request.InterfaceC8447f
    /* renamed from: c */
    public boolean mo17583c(GlideException glideException, Object obj, InterfaceC20534i target, boolean z11) {
        Intrinsics.checkNotNullParameter(target, "target");
        return false;
    }
}
