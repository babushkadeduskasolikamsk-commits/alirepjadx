package gf;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: gf.b */
/* loaded from: classes4.dex */
public abstract class AbstractC14825b {
    /* renamed from: b */
    public static final void m52025b(final Function0 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: gf.a
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC14825b.m52026c(block);
            }
        });
    }

    /* renamed from: c */
    public static final void m52026c(Function0 function0) {
        function0.invoke();
    }
}
