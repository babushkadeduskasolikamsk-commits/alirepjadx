package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import io.appmetrica.analytics.coreutils.internal.encryption.AESEncrypter;

/* renamed from: io.appmetrica.analytics.impl.Yl */
/* loaded from: classes6.dex */
public final class C16090Yl extends AbstractC16190cm {
    @Override // io.appmetrica.analytics.impl.AbstractC16190cm
    /* renamed from: a */
    public final ProtobufStateStorage mo54359a(Context context, IBinaryDataHelper iBinaryDataHelper) {
        byte[] bArrM53809a;
        byte[] bArrM53809a2;
        C15537C2 c15537c2 = new C15537C2();
        try {
            bArrM53809a = AbstractC15628Fi.m53809a(context.getPackageName());
        } catch (Throwable unused) {
            bArrM53809a = new byte[16];
        }
        try {
            bArrM53809a2 = AbstractC15628Fi.m53809a(new StringBuilder(context.getPackageName()).reverse().toString());
        } catch (Throwable unused2) {
            bArrM53809a2 = new byte[16];
        }
        return new C16308hf("auto_inapp_collecting_info_data", iBinaryDataHelper, new C16701x8(c15537c2, new AESEncrypter(AESEncrypter.DEFAULT_ALGORITHM, bArrM53809a, bArrM53809a2)), new C16745z2(new C16371k3()));
    }

    @Override // io.appmetrica.analytics.impl.AbstractC16190cm
    /* renamed from: c */
    public final IBinaryDataHelper mo54360c(Context context) {
        C16596t3 c16596t3;
        C16099Z6 c16099z6M54513a = C16099Z6.m54513a(context);
        synchronized (c16099z6M54513a) {
            try {
                if (c16099z6M54513a.f47227k == null) {
                    c16099z6M54513a.f47227k = new C16596t3(c16099z6M54513a.m54521e());
                }
                c16596t3 = c16099z6M54513a.f47227k;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c16596t3;
    }

    @Override // io.appmetrica.analytics.impl.AbstractC16190cm
    /* renamed from: d */
    public final IBinaryDataHelper mo54361d(Context context) {
        IBinaryDataHelper iBinaryDataHelperM54521e;
        C16099Z6 c16099z6M54513a = C16099Z6.m54513a(context);
        synchronized (c16099z6M54513a) {
            iBinaryDataHelperM54521e = c16099z6M54513a.m54521e();
        }
        return iBinaryDataHelperM54521e;
    }
}
