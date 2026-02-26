package com.fusion.engine.image.glide;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.InterfaceC8447f;
import kotlin.jvm.internal.Intrinsics;
import p279hw.C15212b;
import p279hw.C15214d;
import p279hw.InterfaceC15213c;
import p533qv.InterfaceC20534i;

/* renamed from: com.fusion.engine.image.glide.c */
/* loaded from: classes4.dex */
public final class C8644c implements InterfaceC8447f {

    /* renamed from: a */
    public final C15214d f26806a;

    public C8644c(InterfaceC15213c imagePerformanceAnalytics, C15214d metrics) {
        Intrinsics.checkNotNullParameter(imagePerformanceAnalytics, "imagePerformanceAnalytics");
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        this.f26806a = metrics;
    }

    @Override // com.bumptech.glide.request.InterfaceC8447f
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public boolean mo17584j(Drawable resource, Object model, InterfaceC20534i interfaceC20534i, DataSource dataSource, boolean z11) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        new C15212b(resource.getIntrinsicHeight(), resource.getIntrinsicWidth(), dataSource == DataSource.DATA_DISK_CACHE || dataSource == DataSource.RESOURCE_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE);
        throw null;
    }

    @Override // com.bumptech.glide.request.InterfaceC8447f
    /* renamed from: c */
    public boolean mo17583c(GlideException glideException, Object obj, InterfaceC20534i target, boolean z11) {
        Intrinsics.checkNotNullParameter(target, "target");
        throw null;
    }
}
