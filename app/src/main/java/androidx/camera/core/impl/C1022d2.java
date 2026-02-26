package androidx.camera.core.impl;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p315j$.util.Objects;

/* renamed from: androidx.camera.core.impl.d2 */
/* loaded from: classes3.dex */
public class C1022d2 {

    /* renamed from: a */
    public final boolean f3646a;

    /* renamed from: b */
    public final Set f3647b;

    /* renamed from: c */
    public final Set f3648c;

    /* renamed from: androidx.camera.core.impl.d2$b */
    public static class b {

        /* renamed from: a */
        public boolean f3649a = true;

        /* renamed from: b */
        public Set f3650b;

        /* renamed from: c */
        public Set f3651c;

        /* renamed from: a */
        public C1022d2 m4066a() {
            return new C1022d2(this.f3649a, this.f3650b, this.f3651c);
        }

        /* renamed from: b */
        public b m4067b(Set set) {
            this.f3651c = new HashSet(set);
            return this;
        }

        /* renamed from: c */
        public b m4068c(Set set) {
            this.f3650b = new HashSet(set);
            return this;
        }

        /* renamed from: d */
        public b m4069d(boolean z11) {
            this.f3649a = z11;
            return this;
        }
    }

    /* renamed from: b */
    public static C1022d2 m4064b() {
        return new b().m4069d(true).m4066a();
    }

    /* renamed from: a */
    public boolean m4065a(Class cls, boolean z11) {
        if (this.f3647b.contains(cls)) {
            return true;
        }
        return !this.f3648c.contains(cls) && this.f3646a && z11;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C1022d2)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C1022d2 c1022d2 = (C1022d2) obj;
        return this.f3646a == c1022d2.f3646a && Objects.equals(this.f3647b, c1022d2.f3647b) && Objects.equals(this.f3648c, c1022d2.f3648c);
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f3646a), this.f3647b, this.f3648c);
    }

    public String toString() {
        return "QuirkSettings{enabledWhenDeviceHasQuirk=" + this.f3646a + ", forceEnabledQuirks=" + this.f3647b + ", forceDisabledQuirks=" + this.f3648c + '}';
    }

    public C1022d2(boolean z11, Set set, Set set2) {
        this.f3646a = z11;
        this.f3647b = set == null ? Collections.EMPTY_SET : new HashSet(set);
        this.f3648c = set2 == null ? Collections.EMPTY_SET : new HashSet(set2);
    }
}
