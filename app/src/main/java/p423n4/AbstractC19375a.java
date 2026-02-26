package p423n4;

import android.os.Build;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;

/* renamed from: n4.a */
/* loaded from: classes3.dex */
public abstract class AbstractC19375a implements InterfaceC19378d {

    /* renamed from: c */
    public static final Set f56781c = new HashSet();

    /* renamed from: a */
    public final String f56782a;

    /* renamed from: b */
    public final String f56783b;

    /* renamed from: n4.a$a */
    public static class a {

        /* renamed from: a */
        public static final Set f56784a = new HashSet(Arrays.asList(AbstractC19382h.m62118c().mo62112b()));
    }

    /* renamed from: n4.a$b */
    public static class b extends AbstractC19375a {
        public b(String str, String str2) {
            super(str, str2);
        }

        @Override // p423n4.AbstractC19375a
        /* renamed from: c */
        public final boolean mo62107c() {
            return Build.VERSION.SDK_INT >= 23;
        }
    }

    /* renamed from: n4.a$c */
    public static class c extends AbstractC19375a {
        public c(String str, String str2) {
            super(str, str2);
        }

        @Override // p423n4.AbstractC19375a
        /* renamed from: c */
        public final boolean mo62107c() {
            return Build.VERSION.SDK_INT >= 24;
        }
    }

    /* renamed from: n4.a$d */
    public static class d extends AbstractC19375a {
        public d(String str, String str2) {
            super(str, str2);
        }

        @Override // p423n4.AbstractC19375a
        /* renamed from: c */
        public final boolean mo62107c() {
            return false;
        }
    }

    /* renamed from: n4.a$e */
    public static class e extends AbstractC19375a {
        public e(String str, String str2) {
            super(str, str2);
        }

        @Override // p423n4.AbstractC19375a
        /* renamed from: c */
        public final boolean mo62107c() {
            return Build.VERSION.SDK_INT >= 26;
        }
    }

    /* renamed from: n4.a$f */
    public static class f extends AbstractC19375a {
        public f(String str, String str2) {
            super(str, str2);
        }

        @Override // p423n4.AbstractC19375a
        /* renamed from: c */
        public final boolean mo62107c() {
            return Build.VERSION.SDK_INT >= 27;
        }
    }

    /* renamed from: n4.a$g */
    public static class g extends AbstractC19375a {
        public g(String str, String str2) {
            super(str, str2);
        }

        @Override // p423n4.AbstractC19375a
        /* renamed from: c */
        public final boolean mo62107c() {
            return Build.VERSION.SDK_INT >= 28;
        }
    }

    /* renamed from: n4.a$h */
    public static class h extends AbstractC19375a {
        public h(String str, String str2) {
            super(str, str2);
        }

        @Override // p423n4.AbstractC19375a
        /* renamed from: c */
        public final boolean mo62107c() {
            return Build.VERSION.SDK_INT >= 29;
        }
    }

    /* renamed from: n4.a$i */
    public static class i extends AbstractC19375a {
        public i(String str, String str2) {
            super(str, str2);
        }

        @Override // p423n4.AbstractC19375a
        /* renamed from: c */
        public final boolean mo62107c() {
            return Build.VERSION.SDK_INT >= 33;
        }
    }

    public AbstractC19375a(String str, String str2) {
        this.f56782a = str;
        this.f56783b = str2;
        f56781c.add(this);
    }

    /* renamed from: e */
    public static Set m62104e() {
        return Collections.unmodifiableSet(f56781c);
    }

    @Override // p423n4.InterfaceC19378d
    /* renamed from: a */
    public boolean mo62105a() {
        return mo62107c() || mo62108d();
    }

    @Override // p423n4.InterfaceC19378d
    /* renamed from: b */
    public String mo62106b() {
        return this.f56782a;
    }

    /* renamed from: c */
    public abstract boolean mo62107c();

    /* renamed from: d */
    public boolean mo62108d() {
        return BoundaryInterfaceReflectionUtil.containsFeature(a.f56784a, this.f56783b);
    }
}
