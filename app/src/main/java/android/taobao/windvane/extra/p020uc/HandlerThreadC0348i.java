package android.taobao.windvane.extra.p020uc;

import android.os.Handler;
import android.os.HandlerThread;

/* renamed from: android.taobao.windvane.extra.uc.i */
/* loaded from: classes3.dex */
public class HandlerThreadC0348i extends HandlerThread {

    /* renamed from: a */
    public Handler f909a;

    public HandlerThreadC0348i(String str, Handler.Callback callback) {
        super(str);
        start();
        this.f909a = new Handler(getLooper(), callback);
    }

    /* renamed from: a */
    public Handler m1058a() {
        return this.f909a;
    }

    @Override // android.os.HandlerThread
    public boolean quit() {
        Handler handler = this.f909a;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        return super.quit();
    }
}
