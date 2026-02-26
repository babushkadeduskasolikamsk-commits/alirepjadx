package com.google.common.hash;

import java.nio.charset.Charset;

/* renamed from: com.google.common.hash.c */
/* loaded from: classes5.dex */
public abstract class AbstractC11664c implements InterfaceC11667f {
    @Override // com.google.common.hash.InterfaceC11667f
    /* renamed from: h */
    public InterfaceC11667f mo41603h(Object obj, Funnel funnel) {
        funnel.funnel(obj, this);
        return this;
    }

    @Override // com.google.common.hash.InterfaceC11667f
    /* renamed from: i */
    public abstract InterfaceC11667f mo41590i(byte[] bArr, int i11, int i12);

    @Override // com.google.common.hash.InterfaceC11672k
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public InterfaceC11667f mo41598g(byte[] bArr) {
        return mo41590i(bArr, 0, bArr.length);
    }

    /* renamed from: k */
    public abstract InterfaceC11667f mo41591k(char c11);

    @Override // com.google.common.hash.InterfaceC11672k
    /* renamed from: b */
    public InterfaceC11667f mo41602b(CharSequence charSequence) {
        int length = charSequence.length();
        for (int i11 = 0; i11 < length; i11++) {
            mo41591k(charSequence.charAt(i11));
        }
        return this;
    }

    @Override // com.google.common.hash.InterfaceC11672k
    /* renamed from: e */
    public InterfaceC11667f mo41588e(CharSequence charSequence, Charset charset) {
        return mo41598g(charSequence.toString().getBytes(charset));
    }
}
