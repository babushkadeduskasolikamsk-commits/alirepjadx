package p723ww;

import android.view.View;
import com.p125uc.webview.export.extension.UCCore;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ww.a */
/* loaded from: classes4.dex */
public abstract class AbstractC22839a {

    /* renamed from: a */
    public static final int f67758a = View.MeasureSpec.makeMeasureSpec(0, UCCore.VERIFY_POLICY_QUICK);

    /* renamed from: a */
    public static final void m72468a(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        int i11 = f67758a;
        view.measure(i11, i11);
    }
}
