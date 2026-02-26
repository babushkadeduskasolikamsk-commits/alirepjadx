package p218ff;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ff.b */
/* loaded from: classes.dex */
public abstract class AbstractC14479b {
    /* renamed from: b */
    public static final void m50964b(final Function0 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: ff.a
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC14479b.m50965c(block);
            }
        });
    }

    /* renamed from: c */
    public static final void m50965c(Function0 function0) {
        function0.invoke();
    }
}
