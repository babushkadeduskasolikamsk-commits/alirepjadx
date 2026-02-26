package retrofit2;

import okhttp3.AbstractC19689b0;
import okhttp3.C19687a0;
import okhttp3.C19729s;
import p315j$.util.Objects;

/* renamed from: retrofit2.u */
/* loaded from: classes6.dex */
public final class C20800u<T> {

    /* renamed from: a */
    public final C19687a0 f61537a;

    /* renamed from: b */
    public final Object f61538b;

    /* renamed from: c */
    public final AbstractC19689b0 f61539c;

    public C20800u(C19687a0 c19687a0, Object obj, AbstractC19689b0 abstractC19689b0) {
        this.f61537a = c19687a0;
        this.f61538b = obj;
        this.f61539c = abstractC19689b0;
    }

    /* renamed from: c */
    public static C20800u m66598c(AbstractC19689b0 abstractC19689b0, C19687a0 c19687a0) {
        Objects.requireNonNull(abstractC19689b0, "body == null");
        Objects.requireNonNull(c19687a0, "rawResponse == null");
        if (c19687a0.m62851B0()) {
            throw new IllegalArgumentException("rawResponse should not be successful response");
        }
        return new C20800u(c19687a0, null, abstractC19689b0);
    }

    /* renamed from: h */
    public static C20800u m66599h(Object obj, C19687a0 c19687a0) {
        Objects.requireNonNull(c19687a0, "rawResponse == null");
        if (c19687a0.m62851B0()) {
            return new C20800u(c19687a0, obj, null);
        }
        throw new IllegalArgumentException("rawResponse must be successful response");
    }

    /* renamed from: a */
    public Object m66600a() {
        return this.f61538b;
    }

    /* renamed from: b */
    public int m66601b() {
        return this.f61537a.m62863g();
    }

    /* renamed from: d */
    public AbstractC19689b0 m66602d() {
        return this.f61539c;
    }

    /* renamed from: e */
    public C19729s m66603e() {
        return this.f61537a.m62868n();
    }

    /* renamed from: f */
    public boolean m66604f() {
        return this.f61537a.m62851B0();
    }

    /* renamed from: g */
    public String m66605g() {
        return this.f61537a.m62869s();
    }

    public String toString() {
        return this.f61537a.toString();
    }
}
