package p197ev;

import java.security.MessageDigest;
import tv.AbstractC21945k;

/* renamed from: ev.d */
/* loaded from: classes.dex */
public final class C14300d {

    /* renamed from: e */
    public static final b f42226e = new a();

    /* renamed from: a */
    public final Object f42227a;

    /* renamed from: b */
    public final b f42228b;

    /* renamed from: c */
    public final String f42229c;

    /* renamed from: d */
    public volatile byte[] f42230d;

    /* renamed from: ev.d$b */
    public interface b {
        /* renamed from: a */
        void mo31650a(byte[] bArr, Object obj, MessageDigest messageDigest);
    }

    public C14300d(String str, Object obj, b bVar) {
        this.f42229c = AbstractC21945k.m70051b(str);
        this.f42227a = obj;
        this.f42228b = (b) AbstractC21945k.m70053d(bVar);
    }

    /* renamed from: a */
    public static C14300d m50440a(String str, Object obj, b bVar) {
        return new C14300d(str, obj, bVar);
    }

    /* renamed from: b */
    public static b m50441b() {
        return f42226e;
    }

    /* renamed from: e */
    public static C14300d m50442e(String str) {
        return new C14300d(str, null, m50441b());
    }

    /* renamed from: f */
    public static C14300d m50443f(String str, Object obj) {
        return new C14300d(str, obj, m50441b());
    }

    /* renamed from: c */
    public Object m50444c() {
        return this.f42227a;
    }

    /* renamed from: d */
    public final byte[] m50445d() {
        if (this.f42230d == null) {
            this.f42230d = this.f42229c.getBytes(InterfaceC14298b.f42224a);
        }
        return this.f42230d;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C14300d) {
            return this.f42229c.equals(((C14300d) obj).f42229c);
        }
        return false;
    }

    /* renamed from: g */
    public void m50446g(Object obj, MessageDigest messageDigest) {
        this.f42228b.mo31650a(m50445d(), obj, messageDigest);
    }

    public int hashCode() {
        return this.f42229c.hashCode();
    }

    public String toString() {
        return "Option{key='" + this.f42229c + "'}";
    }

    /* renamed from: ev.d$a */
    public class a implements b {
        @Override // p197ev.C14300d.b
        /* renamed from: a */
        public void mo31650a(byte[] bArr, Object obj, MessageDigest messageDigest) {
        }
    }
}
