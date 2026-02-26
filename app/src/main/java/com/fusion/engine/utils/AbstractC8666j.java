package com.fusion.engine.utils;

import android.content.Context;
import android.graphics.Typeface;
import com.fusion.nodes.standard.FontStyle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.fusion.engine.utils.j */
/* loaded from: classes.dex */
public abstract class AbstractC8666j {

    /* renamed from: com.fusion.engine.utils.j$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f26827a;

        static {
            int[] iArr = new int[FontStyle.values().length];
            try {
                iArr[FontStyle.Regular.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FontStyle.SemiBold.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FontStyle.Medium.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f26827a = iArr;
        }
    }

    /* renamed from: a */
    public static final Typeface m32813a(FontStyle fontStyle, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (fontStyle == null) {
            fontStyle = FontStyle.Regular;
        }
        int i11 = a.f26827a[fontStyle.ordinal()];
        return C8665i.f26824a.m32811b(context, fontStyle, i11 != 1 ? i11 != 2 ? i11 != 3 ? null : "525" : "625" : "450");
    }
}
