package io.appmetrica.analytics.impl;

import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreutils.internal.encryption.AESEncrypter;

/* renamed from: io.appmetrica.analytics.impl.b */
/* loaded from: classes6.dex */
public final class C16142b implements InterfaceC15543C8 {

    /* renamed from: a */
    public final AESEncrypter f47343a;

    public C16142b() {
        this(new C16116a(C16278ga.m54855h().m54861e()));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    @Override // io.appmetrica.analytics.impl.InterfaceC15543C8
    @androidx.annotation.NonNull
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final io.appmetrica.analytics.impl.C16676w8 mo53704a(@androidx.annotation.NonNull io.appmetrica.analytics.impl.C15954T5 r3) {
        /*
            r2 = this;
            java.lang.String r0 = r3.getValue()
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L1e
            java.lang.String r1 = "UTF-8"
            byte[] r0 = r0.getBytes(r1)     // Catch: java.lang.Throwable -> L1e
            io.appmetrica.analytics.coreutils.internal.encryption.AESEncrypter r1 = r2.f47343a     // Catch: java.lang.Throwable -> L1e
            byte[] r0 = r1.encrypt(r0)     // Catch: java.lang.Throwable -> L1e
            if (r0 == 0) goto L1e
            r1 = 0
            java.lang.String r0 = android.util.Base64.encodeToString(r0, r1)     // Catch: java.lang.Throwable -> L1e
            goto L1f
        L1e:
            r0 = 0
        L1f:
            r3.setValue(r0)
            io.appmetrica.analytics.impl.w8 r0 = new io.appmetrica.analytics.impl.w8
            io.appmetrica.analytics.impl.E8 r1 = io.appmetrica.analytics.impl.EnumC15593E8.AES_VALUE_ENCRYPTION
            r0.<init>(r3, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C16142b.mo53704a(io.appmetrica.analytics.impl.T5):io.appmetrica.analytics.impl.w8");
    }

    public C16142b(C16116a c16116a) {
        this(new AESEncrypter(AESEncrypter.DEFAULT_ALGORITHM, c16116a.m54543b(), c16116a.m54542a()));
    }

    public C16142b(AESEncrypter aESEncrypter) {
        this.f47343a = aESEncrypter;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15543C8
    @NonNull
    /* renamed from: a */
    public final byte[] mo53705a(@Nullable byte[] bArr) {
        byte[] bArr2 = new byte[0];
        if (bArr != null && bArr.length > 0) {
            try {
                return this.f47343a.decrypt(Base64.decode(bArr, 0));
            } catch (Throwable unused) {
            }
        }
        return bArr2;
    }

    @NonNull
    /* renamed from: a */
    public final EnumC15593E8 m54602a() {
        return EnumC15593E8.AES_VALUE_ENCRYPTION;
    }
}
