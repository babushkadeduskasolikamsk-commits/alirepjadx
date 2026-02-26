package com.fusion.engine.utils;

import android.content.Context;
import com.fusion.nodes.attribute.InterfaceC8816f;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import uy.AbstractC22301e;

/* renamed from: com.fusion.engine.utils.e */
/* loaded from: classes.dex */
public abstract class AbstractC8661e {
    /* renamed from: a */
    public static final int m32799a(Context context, double d11) {
        Intrinsics.checkNotNullParameter(context, "context");
        return MathKt.roundToInt(C8673q.f26830a.m32823b(context) * (d11 / 375));
    }

    /* renamed from: b */
    public static final int m32800b(Context context, double d11) {
        Intrinsics.checkNotNullParameter(context, "context");
        return MathKt.roundToInt(d11 * C8673q.f26830a.m32822a(context));
    }

    /* renamed from: c */
    public static final double m32801c(Context context, double d11) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (d11 * 375) / C8673q.f26830a.m32823b(context);
    }

    /* renamed from: d */
    public static final double m32802d(int i11, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return m32803e(context, i11);
    }

    /* renamed from: e */
    public static final double m32803e(Context context, double d11) {
        Intrinsics.checkNotNullParameter(context, "context");
        return d11 / C8673q.f26830a.m32822a(context);
    }

    /* renamed from: f */
    public static final int m32804f(AbstractC22301e.b bVar, Context context) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        if (bVar instanceof AbstractC22301e.b.a) {
            return m32799a(context, bVar.mo71177a());
        }
        if (bVar instanceof AbstractC22301e.b.C23849b) {
            return m32800b(context, bVar.mo71177a());
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: g */
    public static final int m32805g(AbstractC22301e abstractC22301e, Context context) {
        Intrinsics.checkNotNullParameter(abstractC22301e, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        if (abstractC22301e instanceof AbstractC22301e.b) {
            return m32804f((AbstractC22301e.b) abstractC22301e, context);
        }
        if (Intrinsics.areEqual(abstractC22301e, AbstractC22301e.c.a.f66333b)) {
            return -1;
        }
        if (Intrinsics.areEqual(abstractC22301e, AbstractC22301e.c.b.f66334b)) {
            return -2;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: h */
    public static final Integer m32806h(InterfaceC8816f interfaceC8816f, Context context) {
        Intrinsics.checkNotNullParameter(interfaceC8816f, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        AbstractC22301e abstractC22301e = (AbstractC22301e) interfaceC8816f.getValue();
        if (abstractC22301e != null) {
            return Integer.valueOf(m32805g(abstractC22301e, context));
        }
        return null;
    }
}
