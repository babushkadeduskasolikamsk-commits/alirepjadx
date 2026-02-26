package com.fusion.engine.utils;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import kotlin.jvm.internal.Intrinsics;
import uy.AbstractC22301e;
import uy.C22303g;

/* renamed from: com.fusion.engine.utils.t */
/* loaded from: classes.dex */
public abstract class AbstractC8676t {
    /* renamed from: a */
    public static final Activity m32850a(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }

    /* renamed from: b */
    public static final Fragment m32851b(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        try {
            return FragmentManager.m9687o0(view);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static final boolean m32852c(ViewGroup.LayoutParams layoutParams, int i11, int i12) {
        return layoutParams.width == i11 && layoutParams.height == i12;
    }

    /* renamed from: d */
    public static final Activity m32853d(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Activity activityM32850a = m32850a(view);
        if (activityM32850a != null) {
            return activityM32850a;
        }
        throw new IllegalArgumentException((view + " is not part of an activity").toString());
    }

    /* renamed from: e */
    public static final void m32854e(ViewGroup.MarginLayoutParams marginLayoutParams, C22303g c22303g, Context context) {
        AbstractC22301e.b bVarM71182a;
        AbstractC22301e.b bVarM71184c;
        AbstractC22301e.b bVarM71185d;
        AbstractC22301e.b bVarM71183b;
        Intrinsics.checkNotNullParameter(marginLayoutParams, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        int iM32804f = 0;
        int iM32804f2 = (c22303g == null || (bVarM71183b = c22303g.m71183b()) == null) ? 0 : AbstractC8661e.m32804f(bVarM71183b, context);
        int iM32804f3 = (c22303g == null || (bVarM71185d = c22303g.m71185d()) == null) ? 0 : AbstractC8661e.m32804f(bVarM71185d, context);
        int iM32804f4 = (c22303g == null || (bVarM71184c = c22303g.m71184c()) == null) ? 0 : AbstractC8661e.m32804f(bVarM71184c, context);
        if (c22303g != null && (bVarM71182a = c22303g.m71182a()) != null) {
            iM32804f = AbstractC8661e.m32804f(bVarM71182a, context);
        }
        marginLayoutParams.setMargins(iM32804f2, iM32804f3, iM32804f4, iM32804f);
    }

    /* renamed from: f */
    public static final void m32855f(View view, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        int iIntValue = num != null ? num.intValue() : -2;
        int iIntValue2 = num2 != null ? num2.intValue() : -2;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            view.setLayoutParams(new ViewGroup.MarginLayoutParams(iIntValue, iIntValue2));
        } else {
            if (m32852c(layoutParams, iIntValue, iIntValue2)) {
                return;
            }
            layoutParams.width = iIntValue;
            layoutParams.height = iIntValue2;
            view.setLayoutParams(layoutParams);
        }
    }

    /* renamed from: g */
    public static final void m32856g(View view, AbstractC22301e abstractC22301e, AbstractC22301e abstractC22301e2) {
        int iM32805g;
        Intrinsics.checkNotNullParameter(view, "<this>");
        int iM32805g2 = -2;
        if (abstractC22301e != null) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            iM32805g = AbstractC8661e.m32805g(abstractC22301e, context);
        } else {
            iM32805g = -2;
        }
        if (abstractC22301e2 != null) {
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            iM32805g2 = AbstractC8661e.m32805g(abstractC22301e2, context2);
        }
        m32855f(view, Integer.valueOf(iM32805g), Integer.valueOf(iM32805g2));
    }

    /* renamed from: h */
    public static final void m32857h(View view, AbstractC22301e.b bVar, AbstractC22301e.b bVar2, AbstractC22301e.b bVar3, AbstractC22301e.b bVar4) {
        int iM32804f;
        int iM32804f2;
        int iM32804f3;
        Intrinsics.checkNotNullParameter(view, "<this>");
        int iM32804f4 = 0;
        if (bVar != null) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            iM32804f = AbstractC8661e.m32804f(bVar, context);
        } else {
            iM32804f = 0;
        }
        if (bVar2 != null) {
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            iM32804f2 = AbstractC8661e.m32804f(bVar2, context2);
        } else {
            iM32804f2 = 0;
        }
        if (bVar3 != null) {
            Context context3 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            iM32804f3 = AbstractC8661e.m32804f(bVar3, context3);
        } else {
            iM32804f3 = 0;
        }
        if (bVar4 != null) {
            Context context4 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            iM32804f4 = AbstractC8661e.m32804f(bVar4, context4);
        }
        view.setPadding(iM32804f, iM32804f2, iM32804f3, iM32804f4);
    }

    /* renamed from: i */
    public static final void m32858i(View view, C22303g c22303g) {
        int iM32804f;
        int iM32804f2;
        int iM32804f3;
        AbstractC22301e.b bVarM71182a;
        AbstractC22301e.b bVarM71184c;
        AbstractC22301e.b bVarM71185d;
        AbstractC22301e.b bVarM71183b;
        Intrinsics.checkNotNullParameter(view, "<this>");
        int iM32804f4 = 0;
        if (c22303g == null || (bVarM71183b = c22303g.m71183b()) == null) {
            iM32804f = 0;
        } else {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            iM32804f = AbstractC8661e.m32804f(bVarM71183b, context);
        }
        if (c22303g == null || (bVarM71185d = c22303g.m71185d()) == null) {
            iM32804f2 = 0;
        } else {
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            iM32804f2 = AbstractC8661e.m32804f(bVarM71185d, context2);
        }
        if (c22303g == null || (bVarM71184c = c22303g.m71184c()) == null) {
            iM32804f3 = 0;
        } else {
            Context context3 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            iM32804f3 = AbstractC8661e.m32804f(bVarM71184c, context3);
        }
        if (c22303g != null && (bVarM71182a = c22303g.m71182a()) != null) {
            Context context4 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            iM32804f4 = AbstractC8661e.m32804f(bVarM71182a, context4);
        }
        view.setPadding(iM32804f, iM32804f2, iM32804f3, iM32804f4);
    }
}
