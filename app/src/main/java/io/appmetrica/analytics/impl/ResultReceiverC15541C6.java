package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;

/* renamed from: io.appmetrica.analytics.impl.C6 */
/* loaded from: classes6.dex */
public final class ResultReceiverC15541C6 extends ResultReceiver {

    /* renamed from: a */
    public final InterfaceC15516B6 f45961a;

    public ResultReceiverC15541C6(Handler handler, InterfaceC15516B6 interfaceC15516B6) {
        super(handler);
        this.f45961a = interfaceC15516B6;
    }

    /* renamed from: a */
    public static void m53703a(ResultReceiver resultReceiver, C16497p4 c16497p4) {
        if (resultReceiver != null) {
            Bundle bundle = new Bundle();
            c16497p4.m55219b(bundle);
            resultReceiver.send(1, bundle);
        }
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i11, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        this.f45961a.mo53660a(i11, bundle);
    }

    /* renamed from: a */
    public static void m53702a(ResultReceiver resultReceiver, EnumC15945Sk enumC15945Sk, C16497p4 c16497p4) {
        if (resultReceiver != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("startup_error_key_code", enumC15945Sk.f46862a);
            c16497p4.m55219b(bundle);
            resultReceiver.send(2, bundle);
        }
    }
}
