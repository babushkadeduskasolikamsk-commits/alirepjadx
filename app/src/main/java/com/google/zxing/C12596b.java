package com.google.zxing;

import r50.C20666b;

/* renamed from: com.google.zxing.b */
/* loaded from: classes5.dex */
public final class C12596b {

    /* renamed from: a */
    public final AbstractC12595a f37744a;

    /* renamed from: b */
    public C20666b f37745b;

    public C12596b(AbstractC12595a abstractC12595a) {
        if (abstractC12595a == null) {
            throw new IllegalArgumentException("Binarizer must be non-null.");
        }
        this.f37744a = abstractC12595a;
    }

    /* renamed from: a */
    public C20666b m45736a() {
        if (this.f37745b == null) {
            this.f37745b = this.f37744a.mo45734a();
        }
        return this.f37745b;
    }

    public String toString() {
        try {
            return m45736a().toString();
        } catch (NotFoundException unused) {
            return "";
        }
    }
}
