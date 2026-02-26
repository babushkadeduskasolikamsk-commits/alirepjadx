package y00;

import android.os.Handler;
import android.os.Looper;

/* renamed from: y00.i */
/* loaded from: classes5.dex */
public class HandlerC23096i extends Handler {

    /* renamed from: a */
    public final Looper f68473a;

    public HandlerC23096i(Looper looper) {
        super(looper);
        this.f68473a = Looper.getMainLooper();
    }

    public HandlerC23096i(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        this.f68473a = Looper.getMainLooper();
    }
}
