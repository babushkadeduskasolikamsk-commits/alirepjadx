package androidx.camera.core.impl;

import androidx.camera.core.impl.Config;

/* renamed from: androidx.camera.core.impl.d */
/* loaded from: classes3.dex */
public final class C1019d extends Config.AbstractC0993a {

    /* renamed from: a */
    public final String f3639a;

    /* renamed from: b */
    public final Class f3640b;

    /* renamed from: c */
    public final Object f3641c;

    public C1019d(String str, Class cls, Object obj) {
        if (str == null) {
            throw new NullPointerException("Null id");
        }
        this.f3639a = str;
        if (cls == null) {
            throw new NullPointerException("Null valueClass");
        }
        this.f3640b = cls;
        this.f3641c = obj;
    }

    @Override // androidx.camera.core.impl.Config.AbstractC0993a
    /* renamed from: c */
    public String mo3902c() {
        return this.f3639a;
    }

    @Override // androidx.camera.core.impl.Config.AbstractC0993a
    /* renamed from: d */
    public Object mo3903d() {
        return this.f3641c;
    }

    @Override // androidx.camera.core.impl.Config.AbstractC0993a
    /* renamed from: e */
    public Class mo3904e() {
        return this.f3640b;
    }

    public boolean equals(Object obj) {
        Object obj2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof Config.AbstractC0993a) {
            Config.AbstractC0993a abstractC0993a = (Config.AbstractC0993a) obj;
            if (this.f3639a.equals(abstractC0993a.mo3902c()) && this.f3640b.equals(abstractC0993a.mo3904e()) && ((obj2 = this.f3641c) != null ? obj2.equals(abstractC0993a.mo3903d()) : abstractC0993a.mo3903d() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.f3639a.hashCode() ^ 1000003) * 1000003) ^ this.f3640b.hashCode()) * 1000003;
        Object obj = this.f3641c;
        return iHashCode ^ (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        return "Option{id=" + this.f3639a + ", valueClass=" + this.f3640b + ", token=" + this.f3641c + "}";
    }
}
