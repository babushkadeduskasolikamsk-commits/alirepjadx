package com.fusion.engine.image.glide;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.fusion.engine.utils.C8673q;
import kotlin.jvm.internal.Intrinsics;
import p279hw.C15211a;
import p279hw.C15214d;
import p279hw.InterfaceC15213c;
import p533qv.C20530e;
import p591rv.InterfaceC21305d;

/* renamed from: com.fusion.engine.image.glide.b */
/* loaded from: classes4.dex */
public final class C8643b extends C20530e {

    /* renamed from: i */
    public final C15214d f26805i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8643b(ImageView view, InterfaceC15213c imagePerformanceAnalytics, C15214d metrics) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(imagePerformanceAnalytics, "imagePerformanceAnalytics");
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        this.f26805i = metrics;
    }

    @Override // p533qv.AbstractC20531f, p533qv.InterfaceC20534i
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public void mo28297f(Drawable resource, InterfaceC21305d interfaceC21305d) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        super.mo28297f(resource, interfaceC21305d);
        boolean globalVisibleRect = ((ImageView) this.f60363a).getGlobalVisibleRect(new Rect());
        C8673q c8673q = C8673q.f26830a;
        Context context = ((ImageView) this.f60363a).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        double dM32822a = c8673q.m32822a(context);
        new C15211a(((ImageView) this.f60363a).getHeight() / dM32822a, ((ImageView) this.f60363a).getWidth() / dM32822a, resource.getIntrinsicHeight(), resource.getIntrinsicWidth(), globalVisibleRect ? (r1.width() / dM32822a) * (r1.height() / dM32822a) : 0.0d);
        throw null;
    }
}
