package com.aliexpress.aer.delivery.address.util;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.delivery.address.util.g */
/* loaded from: classes4.dex */
public abstract class AbstractC5486g {

    /* renamed from: com.aliexpress.aer.delivery.address.util.g$a */
    public static final class a extends ViewOutlineProvider {

        /* renamed from: a */
        public final /* synthetic */ float f18807a;

        public a(float f11) {
            this.f18807a = f11;
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (outline != null) {
                outline.setRoundRect(0, 0, view != null ? view.getWidth() : 0, view != null ? view.getHeight() : 0, this.f18807a);
            }
        }
    }

    /* renamed from: a */
    public static final void m22111a(View view, float f11) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setOutlineProvider(new a(f11));
        view.setClipToOutline(true);
    }
}
