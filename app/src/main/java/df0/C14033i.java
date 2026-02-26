package df0;

/* renamed from: df0.i */
/* loaded from: classes6.dex */
public class C14033i {

    /* renamed from: c */
    public static final C14033i f41565c = new C14033i(null, null);

    /* renamed from: a */
    public C14032h f41566a;

    /* renamed from: b */
    public C14032h f41567b;

    public C14033i(C14032h c14032h, C14032h c14032h2) {
        this.f41566a = c14032h;
        this.f41567b = c14032h2;
    }

    /* renamed from: a */
    public static C14033i m49630a(C14032h c14032h) {
        return new C14033i(c14032h, null);
    }

    /* renamed from: b */
    public boolean m49631b(C14032h c14032h) {
        C14032h c14032h2 = this.f41566a;
        if (c14032h2 != null && c14032h2.compareTo(c14032h) > 0) {
            return false;
        }
        C14032h c14032h3 = this.f41567b;
        return c14032h3 == null || c14032h3.compareTo(c14032h) >= 0;
    }

    /* renamed from: c */
    public boolean m49632c(String str) {
        return m49631b(C14032h.m49628b(str));
    }

    public String toString() {
        if (this.f41566a == null) {
            if (this.f41567b == null) {
                return "any version";
            }
            return this.f41567b.toString() + " or lower";
        }
        if (this.f41567b == null) {
            return this.f41566a.toString() + " or higher";
        }
        return "between " + this.f41566a + " and " + this.f41567b;
    }
}
