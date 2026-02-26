package p767y2;

import android.os.Handler;
import android.os.Looper;

/* renamed from: y2.a */
/* loaded from: classes3.dex */
public abstract class AbstractC23107a {
    /* renamed from: a */
    public static Handler m73101a() {
        return Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
    }
}
