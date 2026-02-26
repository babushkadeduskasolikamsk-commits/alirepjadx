package com.bumptech.glide.load.engine;

import java.security.MessageDigest;
import p197ev.InterfaceC14298b;

/* renamed from: com.bumptech.glide.load.engine.c */
/* loaded from: classes.dex */
public final class C8349c implements InterfaceC14298b {

    /* renamed from: b */
    public final InterfaceC14298b f25742b;

    /* renamed from: c */
    public final InterfaceC14298b f25743c;

    public C8349c(InterfaceC14298b interfaceC14298b, InterfaceC14298b interfaceC14298b2) {
        this.f25742b = interfaceC14298b;
        this.f25743c = interfaceC14298b2;
    }

    @Override // p197ev.InterfaceC14298b
    public boolean equals(Object obj) {
        if (obj instanceof C8349c) {
            C8349c c8349c = (C8349c) obj;
            if (this.f25742b.equals(c8349c.f25742b) && this.f25743c.equals(c8349c.f25743c)) {
                return true;
            }
        }
        return false;
    }

    @Override // p197ev.InterfaceC14298b
    public int hashCode() {
        return (this.f25742b.hashCode() * 31) + this.f25743c.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.f25742b + ", signature=" + this.f25743c + '}';
    }

    @Override // p197ev.InterfaceC14298b
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        this.f25742b.updateDiskCacheKey(messageDigest);
        this.f25743c.updateDiskCacheKey(messageDigest);
    }
}
