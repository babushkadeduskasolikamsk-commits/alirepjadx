package yb0;

import java.util.Map;
import mtopsdk.network.domain.NetworkStats;

/* renamed from: yb0.c */
/* loaded from: classes6.dex */
public final class C23177c {

    /* renamed from: a */
    public final C23175a f68825a;

    /* renamed from: b */
    public final int f68826b;

    /* renamed from: c */
    public final String f68827c;

    /* renamed from: d */
    public final Map f68828d;

    /* renamed from: e */
    public final AbstractC23178d f68829e;

    /* renamed from: f */
    public final NetworkStats f68830f;

    /* renamed from: yb0.c$b */
    public static class b {

        /* renamed from: a */
        public C23175a f68831a;

        /* renamed from: b */
        public int f68832b = -1;

        /* renamed from: c */
        public String f68833c;

        /* renamed from: d */
        public Map f68834d;

        /* renamed from: e */
        public AbstractC23178d f68835e;

        /* renamed from: f */
        public NetworkStats f68836f;

        /* renamed from: a */
        public b m73479a(AbstractC23178d abstractC23178d) {
            this.f68835e = abstractC23178d;
            return this;
        }

        /* renamed from: b */
        public C23177c m73480b() {
            if (this.f68831a != null) {
                return new C23177c(this);
            }
            throw new IllegalStateException("request == null");
        }

        /* renamed from: c */
        public b m73481c(int i11) {
            this.f68832b = i11;
            return this;
        }

        /* renamed from: d */
        public b m73482d(Map map) {
            this.f68834d = map;
            return this;
        }

        /* renamed from: e */
        public b m73483e(String str) {
            this.f68833c = str;
            return this;
        }

        /* renamed from: f */
        public b m73484f(C23175a c23175a) {
            this.f68831a = c23175a;
            return this;
        }

        /* renamed from: g */
        public b m73485g(NetworkStats networkStats) {
            this.f68836f = networkStats;
            return this;
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        sb2.append("Response{ code=");
        sb2.append(this.f68826b);
        sb2.append(", message=");
        sb2.append(this.f68827c);
        sb2.append(", headers");
        sb2.append(this.f68828d);
        sb2.append(", body");
        sb2.append(this.f68829e);
        sb2.append(", request");
        sb2.append(this.f68825a);
        sb2.append(", stat");
        sb2.append(this.f68830f);
        sb2.append("}");
        return sb2.toString();
    }

    public C23177c(b bVar) {
        this.f68825a = bVar.f68831a;
        this.f68826b = bVar.f68832b;
        this.f68827c = bVar.f68833c;
        this.f68828d = bVar.f68834d;
        this.f68829e = bVar.f68835e;
        this.f68830f = bVar.f68836f;
    }
}
