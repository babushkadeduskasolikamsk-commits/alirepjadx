package ah0;

import p315j$.util.Objects;

/* renamed from: ah0.a */
/* loaded from: classes6.dex */
public final class C0235a {

    /* renamed from: b */
    public static final C0235a f588b = new C0235a();

    /* renamed from: a */
    public final Object f589a;

    /* renamed from: ah0.a$a */
    public interface a {
        void accept(Object obj);
    }

    public C0235a() {
        this.f589a = null;
    }

    /* renamed from: a */
    public static C0235a m771a() {
        return f588b;
    }

    /* renamed from: d */
    public static C0235a m772d(Object obj) {
        return new C0235a(obj);
    }

    /* renamed from: e */
    public static C0235a m773e(Object obj) {
        return obj == null ? m771a() : m772d(obj);
    }

    /* renamed from: b */
    public void m774b(a aVar) {
        Object obj = this.f589a;
        if (obj != null) {
            aVar.accept(obj);
        }
    }

    /* renamed from: c */
    public boolean m775c() {
        return this.f589a != null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0235a) {
            return Objects.equals(this.f589a, ((C0235a) obj).f589a);
        }
        return false;
    }

    public int hashCode() {
        return Objects.hashCode(this.f589a);
    }

    public String toString() {
        Object obj = this.f589a;
        return obj != null ? String.format("Optional[%s]", obj) : "Optional.empty";
    }

    public C0235a(Object obj) {
        Objects.requireNonNull(obj);
        this.f589a = obj;
    }
}
