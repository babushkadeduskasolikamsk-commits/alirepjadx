package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import com.adjust.sdk.Constants;

/* renamed from: io.appmetrica.analytics.impl.Sf */
/* loaded from: classes6.dex */
public final class ResultReceiverC15940Sf extends ResultReceiver {

    /* renamed from: a */
    public final InterfaceC15550Cf f46855a;

    public ResultReceiverC15940Sf(Handler handler, InterfaceC15550Cf interfaceC15550Cf) {
        super(handler);
        this.f46855a = interfaceC15550Cf;
    }

    /* renamed from: a */
    public static void m54235a(ResultReceiver resultReceiver, C15797Mf c15797Mf) {
        if (resultReceiver != null) {
            Bundle bundle = new Bundle();
            bundle.putByteArray(Constants.REFERRER, c15797Mf == null ? null : c15797Mf.m54019a());
            resultReceiver.send(1, bundle);
        }
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i11, Bundle bundle) {
        if (i11 == 1) {
            C15797Mf c15797Mf = null;
            try {
                byte[] byteArray = bundle.getByteArray(Constants.REFERRER);
                if (byteArray != null && byteArray.length != 0) {
                    c15797Mf = new C15797Mf(byteArray);
                }
            } catch (Throwable unused) {
            }
            this.f46855a.mo53712a(c15797Mf);
        }
    }
}
