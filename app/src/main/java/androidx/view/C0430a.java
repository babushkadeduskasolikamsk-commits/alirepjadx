package androidx.view;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.activity.a */
/* loaded from: classes3.dex */
public final class C0430a {

    /* renamed from: a */
    public static final C0430a f1191a = new C0430a();

    /* renamed from: a */
    public final boolean m1196a(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return view.isAttachedToWindow();
    }
}
