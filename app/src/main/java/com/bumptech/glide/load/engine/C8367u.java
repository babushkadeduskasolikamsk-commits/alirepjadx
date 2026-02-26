package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8337b;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import p197ev.C14301e;
import p197ev.InterfaceC14298b;
import p197ev.InterfaceC14304h;
import tv.AbstractC21946l;
import tv.C21942h;

/* renamed from: com.bumptech.glide.load.engine.u */
/* loaded from: classes.dex */
public final class C8367u implements InterfaceC14298b {

    /* renamed from: j */
    public static final C21942h f25871j = new C21942h(50);

    /* renamed from: b */
    public final InterfaceC8337b f25872b;

    /* renamed from: c */
    public final InterfaceC14298b f25873c;

    /* renamed from: d */
    public final InterfaceC14298b f25874d;

    /* renamed from: e */
    public final int f25875e;

    /* renamed from: f */
    public final int f25876f;

    /* renamed from: g */
    public final Class f25877g;

    /* renamed from: h */
    public final C14301e f25878h;

    /* renamed from: i */
    public final InterfaceC14304h f25879i;

    public C8367u(InterfaceC8337b interfaceC8337b, InterfaceC14298b interfaceC14298b, InterfaceC14298b interfaceC14298b2, int i11, int i12, InterfaceC14304h interfaceC14304h, Class cls, C14301e c14301e) {
        this.f25872b = interfaceC8337b;
        this.f25873c = interfaceC14298b;
        this.f25874d = interfaceC14298b2;
        this.f25875e = i11;
        this.f25876f = i12;
        this.f25879i = interfaceC14304h;
        this.f25877g = cls;
        this.f25878h = c14301e;
    }

    /* renamed from: b */
    public final byte[] m31606b() {
        C21942h c21942h = f25871j;
        byte[] bArr = (byte[]) c21942h.get(this.f25877g);
        if (bArr != null) {
            return bArr;
        }
        byte[] bytes = this.f25877g.getName().getBytes(InterfaceC14298b.f42224a);
        c21942h.put(this.f25877g, bytes);
        return bytes;
    }

    @Override // p197ev.InterfaceC14298b
    public boolean equals(Object obj) {
        if (obj instanceof C8367u) {
            C8367u c8367u = (C8367u) obj;
            if (this.f25876f == c8367u.f25876f && this.f25875e == c8367u.f25875e && AbstractC21946l.m70059e(this.f25879i, c8367u.f25879i) && this.f25877g.equals(c8367u.f25877g) && this.f25873c.equals(c8367u.f25873c) && this.f25874d.equals(c8367u.f25874d) && this.f25878h.equals(c8367u.f25878h)) {
                return true;
            }
        }
        return false;
    }

    @Override // p197ev.InterfaceC14298b
    public int hashCode() {
        int iHashCode = (((((this.f25873c.hashCode() * 31) + this.f25874d.hashCode()) * 31) + this.f25875e) * 31) + this.f25876f;
        InterfaceC14304h interfaceC14304h = this.f25879i;
        if (interfaceC14304h != null) {
            iHashCode = (iHashCode * 31) + interfaceC14304h.hashCode();
        }
        return (((iHashCode * 31) + this.f25877g.hashCode()) * 31) + this.f25878h.hashCode();
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f25873c + ", signature=" + this.f25874d + ", width=" + this.f25875e + ", height=" + this.f25876f + ", decodedResourceClass=" + this.f25877g + ", transformation='" + this.f25879i + "', options=" + this.f25878h + '}';
    }

    @Override // p197ev.InterfaceC14298b
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.f25872b.mo31450c(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.f25875e).putInt(this.f25876f).array();
        this.f25874d.updateDiskCacheKey(messageDigest);
        this.f25873c.updateDiskCacheKey(messageDigest);
        messageDigest.update(bArr);
        InterfaceC14304h interfaceC14304h = this.f25879i;
        if (interfaceC14304h != null) {
            interfaceC14304h.updateDiskCacheKey(messageDigest);
        }
        this.f25878h.updateDiskCacheKey(messageDigest);
        messageDigest.update(m31606b());
        this.f25872b.put(bArr);
    }
}
