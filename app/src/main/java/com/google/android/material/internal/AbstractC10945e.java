package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.os.Build;
import android.view.Window;
import androidx.core.view.AbstractC1691m0;
import com.p125uc.webview.export.extension.UCExtension;
import p598s2.AbstractC21373b;
import t10.AbstractC21671a;

/* renamed from: com.google.android.material.internal.e */
/* loaded from: classes5.dex */
public abstract class AbstractC10945e {
    /* renamed from: a */
    public static void m39108a(Window window, boolean z11, Integer num, Integer num2) {
        boolean z12 = num == null || num.intValue() == 0;
        boolean z13 = num2 == null || num2.intValue() == 0;
        if (z12 || z13) {
            int iM69417b = AbstractC21671a.m69417b(window.getContext(), R.attr.colorBackground, UCExtension.EXTEND_INPUT_TYPE_MASK);
            if (z12) {
                num = Integer.valueOf(iM69417b);
            }
            if (z13) {
                num2 = Integer.valueOf(iM69417b);
            }
        }
        AbstractC1691m0.m7661b(window, !z11);
        int iM39110c = m39110c(window.getContext(), z11);
        int iM39109b = m39109b(window.getContext(), z11);
        window.setStatusBarColor(iM39110c);
        window.setNavigationBarColor(iM39109b);
        m39113f(window, m39111d(iM39110c, AbstractC21671a.m69424i(num.intValue())));
        m39112e(window, m39111d(iM39109b, AbstractC21671a.m69424i(num2.intValue())));
    }

    /* renamed from: b */
    public static int m39109b(Context context, boolean z11) {
        if (z11 && Build.VERSION.SDK_INT < 27) {
            return AbstractC21373b.m68586k(AbstractC21671a.m69417b(context, R.attr.navigationBarColor, UCExtension.EXTEND_INPUT_TYPE_MASK), 128);
        }
        if (z11) {
            return 0;
        }
        return AbstractC21671a.m69417b(context, R.attr.navigationBarColor, UCExtension.EXTEND_INPUT_TYPE_MASK);
    }

    /* renamed from: c */
    public static int m39110c(Context context, boolean z11) {
        if (z11 && Build.VERSION.SDK_INT < 23) {
            return AbstractC21373b.m68586k(AbstractC21671a.m69417b(context, R.attr.statusBarColor, UCExtension.EXTEND_INPUT_TYPE_MASK), 128);
        }
        if (z11) {
            return 0;
        }
        return AbstractC21671a.m69417b(context, R.attr.statusBarColor, UCExtension.EXTEND_INPUT_TYPE_MASK);
    }

    /* renamed from: d */
    public static boolean m39111d(int i11, boolean z11) {
        if (AbstractC21671a.m69424i(i11)) {
            return true;
        }
        return i11 == 0 && z11;
    }

    /* renamed from: e */
    public static void m39112e(Window window, boolean z11) {
        AbstractC1691m0.m7660a(window, window.getDecorView()).m7709d(z11);
    }

    /* renamed from: f */
    public static void m39113f(Window window, boolean z11) {
        AbstractC1691m0.m7660a(window, window.getDecorView()).m7710e(z11);
    }
}
