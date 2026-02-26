package p629tx;

import com.alibaba.wireless.security.SecExceptionCode;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: tx.a */
/* loaded from: classes.dex */
public final class C21952a {

    /* renamed from: b */
    public static final a f65351b = new a(null);

    /* renamed from: c */
    public static final C21952a f65352c = new C21952a(3);

    /* renamed from: d */
    public static final C21952a f65353d = new C21952a(5);

    /* renamed from: e */
    public static final C21952a f65354e = new C21952a(48);

    /* renamed from: f */
    public static final C21952a f65355f = new C21952a(80);

    /* renamed from: g */
    public static final C21952a f65356g;

    /* renamed from: h */
    public static final C21952a f65357h;

    /* renamed from: i */
    public static final C21952a f65358i;

    /* renamed from: a */
    public final int f65359a;

    /* renamed from: tx.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public final boolean m70127b(int i11, int i12) {
            return (i11 & i12) == i12;
        }

        /* renamed from: c */
        public final C21952a m70128c(Object obj) {
            if (obj instanceof Number) {
                return new C21952a(((Number) obj).intValue());
            }
            return null;
        }

        public a() {
        }
    }

    static {
        C21952a c21952a = new C21952a(16);
        f65356g = c21952a;
        C21952a c21952a2 = new C21952a(1);
        f65357h = c21952a2;
        f65358i = new C21952a(c21952a.f65359a | c21952a2.f65359a);
    }

    public C21952a(int i11) {
        this.f65359a = i11;
    }

    /* renamed from: a */
    public final boolean m70120a() {
        return f65351b.m70127b(this.f65359a, f65355f.f65359a);
    }

    /* renamed from: b */
    public final boolean m70121b() {
        return (this.f65359a & 7) == f65357h.f65359a;
    }

    /* renamed from: c */
    public final boolean m70122c() {
        return (this.f65359a & SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED) == f65356g.f65359a;
    }

    /* renamed from: d */
    public final boolean m70123d() {
        if (f65351b.m70127b(this.f65359a, f65352c.f65359a)) {
            return true;
        }
        return (m70121b() || m70124e()) ? false : true;
    }

    /* renamed from: e */
    public final boolean m70124e() {
        return f65351b.m70127b(this.f65359a, f65353d.f65359a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C21952a) && this.f65359a == ((C21952a) obj).f65359a;
    }

    /* renamed from: f */
    public final boolean m70125f() {
        if (f65351b.m70127b(this.f65359a, f65354e.f65359a)) {
            return true;
        }
        return (m70122c() || m70120a()) ? false : true;
    }

    public int hashCode() {
        return this.f65359a;
    }

    public String toString() {
        if (m70121b() && m70122c()) {
            return "CENTER";
        }
        String str = "";
        if (m70125f()) {
            str = "TOP ";
        }
        if (m70120a()) {
            str = str + "BOTTOM ";
        }
        if (m70123d()) {
            str = str + "LEFT ";
        }
        if (m70124e()) {
            str = str + "RIGHT ";
        }
        if (m70121b()) {
            str = str + "CENTER_HORIZONTAL ";
        }
        if (m70122c()) {
            str = str + "CENTER_VERTICAL ";
        }
        if (str.length() != 0) {
            return str;
        }
        return str + "NO GRAVITY";
    }
}
