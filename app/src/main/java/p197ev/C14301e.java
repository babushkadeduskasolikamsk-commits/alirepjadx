package p197ev;

import androidx.collection.C1377a;
import java.security.MessageDigest;
import tv.C21936b;

/* renamed from: ev.e */
/* loaded from: classes.dex */
public final class C14301e implements InterfaceC14298b {

    /* renamed from: b */
    public final C1377a f42231b = new C21936b();

    /* renamed from: f */
    public static void m50447f(C14300d c14300d, Object obj, MessageDigest messageDigest) {
        c14300d.m50446g(obj, messageDigest);
    }

    /* renamed from: b */
    public Object m50448b(C14300d c14300d) {
        return this.f42231b.containsKey(c14300d) ? this.f42231b.get(c14300d) : c14300d.m50444c();
    }

    /* renamed from: c */
    public void m50449c(C14301e c14301e) {
        this.f42231b.mo5519g(c14301e.f42231b);
    }

    /* renamed from: d */
    public C14301e m50450d(C14300d c14300d) {
        this.f42231b.remove(c14300d);
        return this;
    }

    /* renamed from: e */
    public C14301e m50451e(C14300d c14300d, Object obj) {
        this.f42231b.put(c14300d, obj);
        return this;
    }

    @Override // p197ev.InterfaceC14298b
    public boolean equals(Object obj) {
        if (obj instanceof C14301e) {
            return this.f42231b.equals(((C14301e) obj).f42231b);
        }
        return false;
    }

    @Override // p197ev.InterfaceC14298b
    public int hashCode() {
        return this.f42231b.hashCode();
    }

    public String toString() {
        return "Options{values=" + this.f42231b + '}';
    }

    @Override // p197ev.InterfaceC14298b
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        for (int i11 = 0; i11 < this.f42231b.size(); i11++) {
            m50447f((C14300d) this.f42231b.m5518f(i11), this.f42231b.m5522j(i11), messageDigest);
        }
    }
}
