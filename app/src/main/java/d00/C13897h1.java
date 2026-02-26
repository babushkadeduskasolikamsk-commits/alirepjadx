package d00;

import android.content.ComponentName;

/* renamed from: d00.h1 */
/* loaded from: classes.dex */
public final class C13897h1 {

    /* renamed from: a */
    public final String f41309a;

    /* renamed from: b */
    public final String f41310b;

    /* renamed from: c */
    public final ComponentName f41311c;

    /* renamed from: d */
    public final int f41312d;

    /* renamed from: e */
    public final boolean f41313e;

    public C13897h1(ComponentName componentName, int i11) {
        this.f41309a = null;
        this.f41310b = null;
        AbstractC13910m.m49335l(componentName);
        this.f41311c = componentName;
        this.f41312d = 4225;
        this.f41313e = false;
    }

    /* renamed from: a */
    public final String m49295a() {
        return this.f41309a;
    }

    /* renamed from: b */
    public final String m49296b() {
        return this.f41310b;
    }

    /* renamed from: c */
    public final ComponentName m49297c() {
        return this.f41311c;
    }

    /* renamed from: d */
    public final boolean m49298d() {
        return this.f41313e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13897h1)) {
            return false;
        }
        C13897h1 c13897h1 = (C13897h1) obj;
        return AbstractC13904k.m49313a(this.f41309a, c13897h1.f41309a) && AbstractC13904k.m49313a(this.f41310b, c13897h1.f41310b) && AbstractC13904k.m49313a(this.f41311c, c13897h1.f41311c) && this.f41313e == c13897h1.f41313e;
    }

    public final int hashCode() {
        return AbstractC13904k.m49314b(this.f41309a, this.f41310b, this.f41311c, 4225, Boolean.valueOf(this.f41313e));
    }

    public final String toString() {
        String str = this.f41309a;
        if (str != null) {
            return str;
        }
        ComponentName componentName = this.f41311c;
        AbstractC13910m.m49335l(componentName);
        return componentName.flattenToString();
    }

    public C13897h1(String str, String str2, int i11, boolean z11) {
        AbstractC13910m.m49329f(str);
        this.f41309a = str;
        AbstractC13910m.m49329f(str2);
        this.f41310b = str2;
        this.f41311c = null;
        this.f41312d = 4225;
        this.f41313e = z11;
    }
}
