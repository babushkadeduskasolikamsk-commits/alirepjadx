package androidx.window.layout;

import android.app.Activity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.window.layout.a */
/* loaded from: classes3.dex */
public final class C2891a {

    /* renamed from: a */
    public static final C2891a f10489a = new C2891a();

    /* renamed from: a */
    public final boolean m13644a(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return activity.isInMultiWindowMode();
    }
}
