package androidx.navigation;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.navigation.d */
/* loaded from: classes3.dex */
public final class C2231d {

    /* renamed from: a */
    public final AbstractC2262q f8144a;

    /* renamed from: b */
    public final boolean f8145b;

    /* renamed from: c */
    public final boolean f8146c;

    /* renamed from: d */
    public final Object f8147d;

    /* renamed from: androidx.navigation.d$a */
    public static final class a {

        /* renamed from: a */
        public AbstractC2262q f8148a;

        /* renamed from: b */
        public boolean f8149b;

        /* renamed from: c */
        public Object f8150c;

        /* renamed from: d */
        public boolean f8151d;

        /* renamed from: a */
        public final C2231d m10748a() {
            AbstractC2262q abstractC2262qM10898c = this.f8148a;
            if (abstractC2262qM10898c == null) {
                abstractC2262qM10898c = AbstractC2262q.f8237c.m10898c(this.f8150c);
                Intrinsics.checkNotNull(abstractC2262qM10898c, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any?>");
            }
            return new C2231d(abstractC2262qM10898c, this.f8149b, this.f8150c, this.f8151d);
        }

        /* renamed from: b */
        public final a m10749b(Object obj) {
            this.f8150c = obj;
            this.f8151d = true;
            return this;
        }

        /* renamed from: c */
        public final a m10750c(boolean z11) {
            this.f8149b = z11;
            return this;
        }

        /* renamed from: d */
        public final a m10751d(AbstractC2262q type) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.f8148a = type;
            return this;
        }
    }

    public C2231d(AbstractC2262q type, boolean z11, Object obj, boolean z12) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (!type.m10852c() && z11) {
            throw new IllegalArgumentException((type.mo10851b() + " does not allow nullable values").toString());
        }
        if (!z11 && z12 && obj == null) {
            throw new IllegalArgumentException(("Argument with type " + type.mo10851b() + " has null value but is not nullable.").toString());
        }
        this.f8144a = type;
        this.f8145b = z11;
        this.f8147d = obj;
        this.f8146c = z12;
    }

    /* renamed from: a */
    public final AbstractC2262q m10743a() {
        return this.f8144a;
    }

    /* renamed from: b */
    public final boolean m10744b() {
        return this.f8146c;
    }

    /* renamed from: c */
    public final boolean m10745c() {
        return this.f8145b;
    }

    /* renamed from: d */
    public final void m10746d(String name, Bundle bundle) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (this.f8146c) {
            this.f8144a.mo10857h(bundle, name, this.f8147d);
        }
    }

    /* renamed from: e */
    public final boolean m10747e(String name, Bundle bundle) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (!this.f8145b && bundle.containsKey(name) && bundle.get(name) == null) {
            return false;
        }
        try {
            this.f8144a.mo10850a(bundle, name);
            return true;
        } catch (ClassCastException unused) {
            return false;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Intrinsics.areEqual(C2231d.class, obj.getClass())) {
            C2231d c2231d = (C2231d) obj;
            if (this.f8145b != c2231d.f8145b || this.f8146c != c2231d.f8146c || !Intrinsics.areEqual(this.f8144a, c2231d.f8144a)) {
                return false;
            }
            Object obj2 = this.f8147d;
            if (obj2 != null) {
                return Intrinsics.areEqual(obj2, c2231d.f8147d);
            }
            if (c2231d.f8147d == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = ((((this.f8144a.hashCode() * 31) + (this.f8145b ? 1 : 0)) * 31) + (this.f8146c ? 1 : 0)) * 31;
        Object obj = this.f8147d;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C2231d.class.getSimpleName());
        sb2.append(" Type: " + this.f8144a);
        sb2.append(" Nullable: " + this.f8145b);
        if (this.f8146c) {
            sb2.append(" DefaultValue: " + this.f8147d);
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        return string;
    }
}
