package io;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.WindowInsetsCompat;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p598s2.C21374c;

/* renamed from: io.h */
/* loaded from: classes4.dex */
public abstract class AbstractC16832h {

    /* renamed from: a */
    public static final Function2 f49187a = new Function2() { // from class: io.f
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return AbstractC16832h.m55707f((View) obj, (WindowInsetsCompat) obj2);
        }
    };

    /* renamed from: b */
    public static final Function2 f49188b = new Function2() { // from class: io.g
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return AbstractC16832h.m55704c((View) obj, (WindowInsetsCompat) obj2);
        }
    };

    /* renamed from: c */
    public static final WindowInsetsCompat m55704c(View view, WindowInsetsCompat windowInsets) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(windowInsets, "windowInsets");
        C21374c c21374cM7460f = windowInsets.m7460f(WindowInsetsCompat.Type.m7478b());
        Intrinsics.checkNotNullExpressionValue(c21374cM7460f, "getInsets(...)");
        C21374c c21374cM7460f2 = windowInsets.m7460f(WindowInsetsCompat.Type.m7483g());
        Intrinsics.checkNotNullExpressionValue(c21374cM7460f2, "getInsets(...)");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = c21374cM7460f.f63319d;
        marginLayoutParams.topMargin = 0;
        view.setLayoutParams(marginLayoutParams);
        view.setPadding(view.getPaddingLeft(), c21374cM7460f2.f63317b, view.getPaddingRight(), view.getPaddingBottom());
        return WindowInsetsCompat.f6353b;
    }

    /* renamed from: d */
    public static final Function2 m55705d() {
        return f49188b;
    }

    /* renamed from: e */
    public static final Function2 m55706e() {
        return f49187a;
    }

    /* renamed from: f */
    public static final WindowInsetsCompat m55707f(View view, WindowInsetsCompat windowInsets) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(windowInsets, "windowInsets");
        C21374c c21374cM7460f = windowInsets.m7460f(WindowInsetsCompat.Type.m7478b());
        Intrinsics.checkNotNullExpressionValue(c21374cM7460f, "getInsets(...)");
        C21374c c21374cM7460f2 = windowInsets.m7460f(WindowInsetsCompat.Type.m7482f());
        Intrinsics.checkNotNullExpressionValue(c21374cM7460f2, "getInsets(...)");
        C21374c c21374cM7460f3 = windowInsets.m7460f(WindowInsetsCompat.Type.m7481e());
        Intrinsics.checkNotNullExpressionValue(c21374cM7460f3, "getInsets(...)");
        int i11 = c21374cM7460f.f63319d;
        if (i11 <= 0) {
            i11 = c21374cM7460f3.f63319d;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = i11;
        view.setLayoutParams(marginLayoutParams);
        view.setPadding(view.getPaddingLeft(), c21374cM7460f2.f63317b, view.getPaddingRight(), view.getPaddingBottom());
        return WindowInsetsCompat.f6353b;
    }
}
