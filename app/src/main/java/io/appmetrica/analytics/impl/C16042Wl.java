package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import io.appmetrica.analytics.coreutils.internal.encryption.AESEncrypter;

/* renamed from: io.appmetrica.analytics.impl.Wl */
/* loaded from: classes6.dex */
public final class C16042Wl extends AbstractC16190cm {
    @Override // io.appmetrica.analytics.impl.AbstractC16190cm
    /* renamed from: a */
    public final ProtobufStateStorage mo54359a(Context context, IBinaryDataHelper iBinaryDataHelper) {
        byte[] bArrM53809a;
        byte[] bArrM53809a2;
        C16220e2 c16220e2 = new C16220e2();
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
        return new C16308hf("app_permissions_state", iBinaryDataHelper, new C16701x8(c16220e2, new AESEncrypter(AESEncrypter.DEFAULT_ALGORITHM, bArrM53809a, bArrM53809a2)), new C16119a2(new C15760L2()));
    }

    @Override // io.appmetrica.analytics.impl.AbstractC16190cm
    /* renamed from: c */
    public final IBinaryDataHelper mo54360c(Context context) {
        C16596t3 c16596t3;
        C16099Z6 c16099z6M54513a = C16099Z6.m54513a(context);
        synchronized (c16099z6M54513a) {
            try {
                if (c16099z6M54513a.f47225i == null) {
                    c16099z6M54513a.f47225i = new C16596t3(c16099z6M54513a.m54523g());
                }
                c16596t3 = c16099z6M54513a.f47225i;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c16596t3;
    }

    @Override // io.appmetrica.analytics.impl.AbstractC16190cm
    /* renamed from: d */
    public final IBinaryDataHelper mo54361d(Context context) {
        IBinaryDataHelper iBinaryDataHelperM54523g;
        C16099Z6 c16099z6M54513a = C16099Z6.m54513a(context);
        synchronized (c16099z6M54513a) {
            iBinaryDataHelperM54523g = c16099z6M54513a.m54523g();
        }
        return iBinaryDataHelperM54523g;
    }
}
