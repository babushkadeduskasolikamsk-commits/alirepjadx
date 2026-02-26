package com.google.android.gms.internal.fido;

import java.io.IOException;

/* renamed from: com.google.android.gms.internal.fido.v */
/* loaded from: classes5.dex */
public abstract class AbstractC9155v {

    /* renamed from: a */
    public static final AbstractC9155v f28852a = new C9153t("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", '=');

    /* renamed from: b */
    public static final AbstractC9155v f28853b = new C9153t("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", '=');

    /* renamed from: c */
    public static final AbstractC9155v f28854c = new C9154u("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", '=');

    /* renamed from: d */
    public static final AbstractC9155v f28855d = new C9154u("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", '=');

    /* renamed from: e */
    public static final AbstractC9155v f28856e = new C9152s("base16()", "0123456789ABCDEF");

    /* renamed from: c */
    public static AbstractC9155v m34660c() {
        return f28856e;
    }

    /* renamed from: a */
    public abstract void mo34657a(Appendable appendable, byte[] bArr, int i11, int i12);

    /* renamed from: b */
    public abstract int mo34658b(int i11);

    /* renamed from: d */
    public final String m34661d(byte[] bArr, int i11, int i12) {
        AbstractC9143j.m34649e(0, i12, bArr.length);
        StringBuilder sb2 = new StringBuilder(mo34658b(i12));
        try {
            mo34657a(sb2, bArr, 0, i12);
            return sb2.toString();
        } catch (IOException e11) {
            throw new AssertionError(e11);
        }
    }
}
