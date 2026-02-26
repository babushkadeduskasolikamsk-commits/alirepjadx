package com.google.firebase.remoteconfig;

import java.util.Set;

/* renamed from: com.google.firebase.remoteconfig.a */
/* loaded from: classes.dex */
public final class C12239a extends AbstractC12240b {

    /* renamed from: a */
    public final Set f36743a;

    public C12239a(Set set) {
        if (set == null) {
            throw new NullPointerException("Null updatedKeys");
        }
        this.f36743a = set;
    }

    @Override // com.google.firebase.remoteconfig.AbstractC12240b
    /* renamed from: b */
    public Set mo44141b() {
        return this.f36743a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC12240b) {
            return this.f36743a.equals(((AbstractC12240b) obj).mo44141b());
        }
        return false;
    }

    public int hashCode() {
        return this.f36743a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "ConfigUpdate{updatedKeys=" + this.f36743a + "}";
    }
}
