package com.google.firebase.encoders.proto;

import com.google.firebase.encoders.EncodingException;
import e40.C14146c;
import e40.InterfaceC14150g;

/* renamed from: com.google.firebase.encoders.proto.g */
/* loaded from: classes.dex */
public class C12095g implements InterfaceC14150g {

    /* renamed from: a */
    public boolean f36447a = false;

    /* renamed from: b */
    public boolean f36448b = false;

    /* renamed from: c */
    public C14146c f36449c;

    /* renamed from: d */
    public final C12092d f36450d;

    public C12095g(C12092d c12092d) {
        this.f36450d = c12092d;
    }

    @Override // e40.InterfaceC14150g
    /* renamed from: a */
    public InterfaceC14150g mo36307a(String str) {
        m43479b();
        this.f36450d.m43465o(this.f36449c, str, this.f36448b);
        return this;
    }

    @Override // e40.InterfaceC14150g
    public InterfaceC14150g add(boolean z11) {
        m43479b();
        this.f36450d.m43462l(this.f36449c, z11, this.f36448b);
        return this;
    }

    /* renamed from: b */
    public final void m43479b() {
        if (this.f36447a) {
            throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f36447a = true;
    }

    /* renamed from: c */
    public void m43480c(C14146c c14146c, boolean z11) {
        this.f36447a = false;
        this.f36449c = c14146c;
        this.f36448b = z11;
    }
}
