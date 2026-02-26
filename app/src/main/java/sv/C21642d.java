package sv;

import java.security.MessageDigest;
import p197ev.InterfaceC14298b;
import tv.AbstractC21945k;

/* renamed from: sv.d */
/* loaded from: classes.dex */
public final class C21642d implements InterfaceC14298b {

    /* renamed from: b */
    public final Object f64015b;

    public C21642d(Object obj) {
        this.f64015b = AbstractC21945k.m70053d(obj);
    }

    @Override // p197ev.InterfaceC14298b
    public boolean equals(Object obj) {
        if (obj instanceof C21642d) {
            return this.f64015b.equals(((C21642d) obj).f64015b);
        }
        return false;
    }

    @Override // p197ev.InterfaceC14298b
    public int hashCode() {
        return this.f64015b.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.f64015b + '}';
    }

    @Override // p197ev.InterfaceC14298b
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(this.f64015b.toString().getBytes(InterfaceC14298b.f42224a));
    }
}
