package com.fusion.engine.utils;

import android.view.View;
import androidx.core.view.C1665a;
import androidx.core.view.ViewCompat;
import kotlin.jvm.internal.Intrinsics;
import p007a3.C0105y;

/* renamed from: com.fusion.engine.utils.o */
/* loaded from: classes4.dex */
public abstract class AbstractC8671o {

    /* renamed from: com.fusion.engine.utils.o$a */
    public static final class a extends C1665a {

        /* renamed from: d */
        public final /* synthetic */ String f26829d;

        public a(String str) {
            this.f26829d = str;
        }

        @Override // androidx.core.view.C1665a
        /* renamed from: g */
        public void mo7531g(View host, C0105y info) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(info, "info");
            super.mo7531g(host, info);
            info.m297T0(this.f26829d);
        }
    }

    /* renamed from: a */
    public static final String m32819a(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return view.createAccessibilityNodeInfo().getViewIdResourceName();
    }

    /* renamed from: b */
    public static final void m32820b(View view, String str) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewCompat.m7196A0(view, new a(str));
    }
}
