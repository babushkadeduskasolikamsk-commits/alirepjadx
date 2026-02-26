package p488p8;

import android.util.Log;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: p8.h */
/* loaded from: classes4.dex */
public abstract class AbstractC20103h {
    /* renamed from: a */
    public static final void m64472a(String message, Throwable th2) {
        Intrinsics.checkNotNullParameter(message, "message");
        Log.e("Mobile State", message);
    }

    /* renamed from: b */
    public static /* synthetic */ void m64473b(String str, Throwable th2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            th2 = null;
        }
        m64472a(str, th2);
    }
}
