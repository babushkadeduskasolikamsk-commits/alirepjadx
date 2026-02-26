package com.google.android.gms.internal.mlkit_vision_common;

import com.google.firebase.encoders.EncodingException;
import e40.C14146c;
import e40.InterfaceC14150g;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* renamed from: com.google.android.gms.internal.mlkit_vision_common.m */
/* loaded from: classes5.dex */
public final class C10178m implements InterfaceC14150g {

    /* renamed from: a */
    public boolean f30762a = false;

    /* renamed from: b */
    public boolean f30763b = false;

    /* renamed from: c */
    public C14146c f30764c;

    /* renamed from: d */
    public final C10126i f30765d;

    public C10178m(C10126i c10126i) {
        this.f30765d = c10126i;
    }

    /* renamed from: c */
    private final void m36564c() {
        if (this.f30762a) {
            throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f30762a = true;
    }

    @Override // e40.InterfaceC14150g
    /* renamed from: a */
    public final InterfaceC14150g mo36307a(String str) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        m36564c();
        this.f30765d.m36556h(this.f30764c, str, this.f30763b);
        return this;
    }

    @Override // e40.InterfaceC14150g
    public final InterfaceC14150g add(boolean z11) throws IOException {
        m36564c();
        this.f30765d.m36557i(this.f30764c, z11 ? 1 : 0, this.f30763b);
        return this;
    }

    /* renamed from: b */
    public final void m36565b(C14146c c14146c, boolean z11) {
        this.f30762a = false;
        this.f30764c = c14146c;
        this.f30763b = z11;
    }
}
