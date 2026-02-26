package p650ul;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import kotlin.jvm.internal.Intrinsics;
import p670v7.C22424e;

/* renamed from: ul.a */
/* loaded from: classes4.dex */
public abstract class AbstractC22262a {
    /* renamed from: a */
    public static final int[] m70920a(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return iArr;
    }

    /* renamed from: b */
    public static final int m70921b(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return m70920a(view)[1];
    }

    /* renamed from: c */
    public static final void m70922c(AppCompatImageView appCompatImageView, String str) {
        Intrinsics.checkNotNullParameter(appCompatImageView, "<this>");
        if (str == null) {
            return;
        }
        C22424e.m71564s().m71566B(appCompatImageView, RequestParams.m17213m().m17251f0(str));
    }
}
