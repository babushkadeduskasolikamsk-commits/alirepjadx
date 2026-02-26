package d00;

import android.os.Looper;
import android.util.Log;

/* renamed from: d00.b */
/* loaded from: classes5.dex */
public abstract class AbstractC13877b {
    /* renamed from: a */
    public static void m49190a(String str) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        String strValueOf = String.valueOf(Thread.currentThread());
        String strValueOf2 = String.valueOf(Looper.getMainLooper().getThread());
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 56 + strValueOf2.length() + 1);
        sb2.append("checkMainThread: current thread ");
        sb2.append(strValueOf);
        sb2.append(" IS NOT the main thread ");
        sb2.append(strValueOf2);
        sb2.append("!");
        Log.e("Asserts", sb2.toString());
        throw new IllegalStateException(str);
    }

    /* renamed from: b */
    public static void m49191b(String str) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            return;
        }
        String strValueOf = String.valueOf(Thread.currentThread());
        String strValueOf2 = String.valueOf(Looper.getMainLooper().getThread());
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 55 + strValueOf2.length() + 1);
        sb2.append("checkNotMainThread: current thread ");
        sb2.append(strValueOf);
        sb2.append(" IS the main thread ");
        sb2.append(strValueOf2);
        sb2.append("!");
        Log.e("Asserts", sb2.toString());
        throw new IllegalStateException(str);
    }
}
