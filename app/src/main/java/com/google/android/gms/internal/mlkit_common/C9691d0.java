package com.google.android.gms.internal.mlkit_common;

import com.google.firebase.encoders.EncodingException;
import e40.C14146c;
import e40.InterfaceC14150g;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* renamed from: com.google.android.gms.internal.mlkit_common.d0 */
/* loaded from: classes5.dex */
public final class C9691d0 implements InterfaceC14150g {

    /* renamed from: a */
    public boolean f29624a = false;

    /* renamed from: b */
    public boolean f29625b = false;

    /* renamed from: c */
    public C14146c f29626c;

    /* renamed from: d */
    public final C10006z f29627d;

    public C9691d0(C10006z c10006z) {
        this.f29627d = c10006z;
    }

    @Override // e40.InterfaceC14150g
    /* renamed from: a */
    public final InterfaceC14150g mo36307a(String str) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        m36309c();
        this.f29627d.m36460h(this.f29626c, str, this.f29625b);
        return this;
    }

    @Override // e40.InterfaceC14150g
    public final InterfaceC14150g add(boolean z11) throws IOException {
        m36309c();
        this.f29627d.m36461i(this.f29626c, z11 ? 1 : 0, this.f29625b);
        return this;
    }

    /* renamed from: b */
    public final void m36308b(C14146c c14146c, boolean z11) {
        this.f29624a = false;
        this.f29626c = c14146c;
        this.f29625b = z11;
    }

    /* renamed from: c */
    public final void m36309c() {
        if (this.f29624a) {
            throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f29624a = true;
    }
}
