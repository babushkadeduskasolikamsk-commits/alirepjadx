package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.List;
import java.util.logging.Logger;

/* renamed from: com.google.android.gms.internal.measurement.i9 */
/* loaded from: classes5.dex */
public abstract class AbstractC9356i9 implements InterfaceC9408lb {
    protected int zza = 0;

    /* renamed from: g */
    public static void m35035g(Iterable iterable, List list) {
        AbstractC9339h9.m34989l(iterable, list);
    }

    /* renamed from: b */
    public final byte[] m35036b() {
        try {
            int iMo35147a = mo35147a();
            byte[] bArr = new byte[iMo35147a];
            Logger logger = AbstractC9607x9.f29379b;
            C9591w9 c9591w9 = new C9591w9(bArr, 0, iMo35147a);
            mo35149d(c9591w9);
            c9591w9.m36167e();
            return bArr;
        } catch (IOException e11) {
            String name = getClass().getName();
            StringBuilder sb2 = new StringBuilder(name.length() + 72);
            sb2.append("Serializing ");
            sb2.append(name);
            sb2.append(" to a byte array threw an IOException (should never happen).");
            throw new RuntimeException(sb2.toString(), e11);
        }
    }

    /* renamed from: f */
    public abstract int mo35037f(InterfaceC9593wb interfaceC9593wb);
}
