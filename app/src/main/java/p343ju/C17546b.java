package p343ju;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* renamed from: ju.b */
/* loaded from: classes.dex */
public class C17546b {

    /* renamed from: a */
    public volatile int f50690a;

    /* renamed from: b */
    public volatile long f50691b;

    /* renamed from: c */
    public volatile long f50692c;

    /* renamed from: d */
    public String f50693d;

    /* renamed from: e */
    public Map f50694e = new HashMap();

    public C17546b(String str, int i11, long j11, long j12) {
        this.f50690a = 0;
        this.f50691b = 0L;
        this.f50692c = 0L;
        this.f50693d = str;
        this.f50690a = i11;
        this.f50691b = j11;
        this.f50692c = j12;
    }

    /* renamed from: a */
    public C17546b m57317a(String str, long j11) {
        this.f50694e.put(str, new a(str, j11));
        return this;
    }

    /* renamed from: b */
    public C17546b m57318b(String str, long j11, boolean z11) {
        this.f50694e.put(str, new a(str, j11, z11));
        return this;
    }

    /* renamed from: c */
    public Collection m57319c() {
        return this.f50694e.values();
    }

    /* renamed from: d */
    public Map m57320d() {
        return this.f50694e;
    }

    /* renamed from: e */
    public int m57321e() {
        return this.f50690a;
    }

    /* renamed from: f */
    public String m57322f() {
        return this.f50693d;
    }

    /* renamed from: g */
    public long m57323g() {
        return this.f50691b;
    }

    /* renamed from: ju.b$a */
    public static class a {

        /* renamed from: a */
        public String f50695a;

        /* renamed from: b */
        public long f50696b;

        /* renamed from: c */
        public boolean f50697c;

        public a(String str, long j11) {
            this.f50695a = str;
            this.f50696b = j11;
            this.f50697c = false;
        }

        public a(String str, long j11, boolean z11) {
            this.f50695a = str;
            this.f50696b = j11;
            this.f50697c = z11;
        }
    }
}
