package z00;

import android.os.Handler;
import android.os.Looper;

/* renamed from: z00.f */
/* loaded from: classes.dex */
public class HandlerC23294f extends Handler {

    /* renamed from: a */
    public final Looper f69336a;

    public HandlerC23294f(Looper looper) {
        super(looper);
        this.f69336a = Looper.getMainLooper();
    }

    public HandlerC23294f(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        this.f69336a = Looper.getMainLooper();
    }
}
