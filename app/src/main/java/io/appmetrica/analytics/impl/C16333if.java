package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import android.util.Base64;
import io.appmetrica.analytics.protobuf.nano.MessageNano;

/* renamed from: io.appmetrica.analytics.impl.if */
/* loaded from: classes6.dex */
public final class C16333if implements InterfaceC16591sn {
    @Override // io.appmetrica.analytics.impl.InterfaceC16591sn
    /* renamed from: a */
    public final byte[] mo53700a(C15718J8 c15718j8, C15798Mg c15798Mg) {
        if (!TextUtils.isEmpty(c15718j8.f46319b)) {
            try {
                byte[] bArrDecode = Base64.decode(c15718j8.f46319b, 0);
                C15797Mf c15797Mf = (bArrDecode == null || bArrDecode.length == 0) ? null : new C15797Mf(bArrDecode);
                C16583sf c16583sf = new C16583sf();
                String str = c15797Mf.f46517a;
                c16583sf.f48577a = str == null ? new byte[0] : str.getBytes();
                c16583sf.f48579c = c15797Mf.f46518b;
                c16583sf.f48578b = c15797Mf.f46519c;
                int iOrdinal = c15797Mf.f46520d.ordinal();
                int i11 = 1;
                if (iOrdinal != 1) {
                    i11 = 2;
                    if (iOrdinal != 2) {
                        i11 = 0;
                    }
                }
                c16583sf.f48580d = i11;
                return MessageNano.toByteArray(c16583sf);
            } catch (Throwable unused) {
            }
        }
        return new byte[0];
    }
}
