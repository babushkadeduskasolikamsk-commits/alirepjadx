package androidx.camera.camera2.internal.compat;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import androidx.camera.camera2.internal.compat.C0751m0;

/* renamed from: androidx.camera.camera2.internal.compat.n0 */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC0753n0 {
    /* renamed from: a */
    public static C0751m0.b m2840a(Context context, Handler handler) {
        int i11 = Build.VERSION.SDK_INT;
        return i11 >= 30 ? new C0762q0(context) : i11 >= 29 ? new C0757p0(context) : i11 >= 28 ? C0755o0.m2841h(context) : C0765r0.m2991g(context, handler);
    }
}
