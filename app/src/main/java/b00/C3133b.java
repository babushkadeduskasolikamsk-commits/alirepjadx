package b00;

import com.google.android.gms.common.api.C8907a;
import d00.AbstractC13904k;

/* renamed from: b00.b */
/* loaded from: classes.dex */
public final class C3133b {

    /* renamed from: a */
    public final int f11365a;

    /* renamed from: b */
    public final C8907a f11366b;

    /* renamed from: c */
    public final C8907a.d f11367c;

    /* renamed from: d */
    public final String f11368d;

    public C3133b(C8907a c8907a, C8907a.d dVar, String str) {
        this.f11366b = c8907a;
        this.f11367c = dVar;
        this.f11368d = str;
        this.f11365a = AbstractC13904k.m49314b(c8907a, dVar, str);
    }

    /* renamed from: a */
    public static C3133b m14598a(C8907a c8907a, C8907a.d dVar, String str) {
        return new C3133b(c8907a, dVar, str);
    }

    /* renamed from: b */
    public final String m14599b() {
        return this.f11366b.m34018d();
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C3133b)) {
            return false;
        }
        C3133b c3133b = (C3133b) obj;
        return AbstractC13904k.m49313a(this.f11366b, c3133b.f11366b) && AbstractC13904k.m49313a(this.f11367c, c3133b.f11367c) && AbstractC13904k.m49313a(this.f11368d, c3133b.f11368d);
    }

    public final int hashCode() {
        return this.f11365a;
    }
}
