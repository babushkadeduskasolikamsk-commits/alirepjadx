package com.bumptech.glide.load.engine;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* renamed from: com.bumptech.glide.load.engine.v */
/* loaded from: classes.dex */
public class C8368v {

    /* renamed from: a */
    public boolean f25880a;

    /* renamed from: b */
    public final Handler f25881b = new Handler(Looper.getMainLooper(), new a());

    /* renamed from: com.bumptech.glide.load.engine.v$a */
    public static final class a implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((InterfaceC8365s) message.obj).mo31592l();
            return true;
        }
    }

    /* renamed from: a */
    public synchronized void m31607a(InterfaceC8365s interfaceC8365s, boolean z11) {
        try {
            if (this.f25880a || z11) {
                this.f25881b.obtainMessage(1, interfaceC8365s).sendToTarget();
            } else {
                this.f25880a = true;
                interfaceC8365s.mo31592l();
                this.f25880a = false;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
