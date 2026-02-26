package okhttp3;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: okhttp3.d */
/* loaded from: classes3.dex */
public final class C19692d {

    /* renamed from: a */
    public final boolean f57769a;

    /* renamed from: b */
    public final boolean f57770b;

    /* renamed from: c */
    public final int f57771c;

    /* renamed from: d */
    public final int f57772d;

    /* renamed from: e */
    public final boolean f57773e;

    /* renamed from: f */
    public final boolean f57774f;

    /* renamed from: g */
    public final boolean f57775g;

    /* renamed from: h */
    public final int f57776h;

    /* renamed from: i */
    public final int f57777i;

    /* renamed from: j */
    public final boolean f57778j;

    /* renamed from: k */
    public final boolean f57779k;

    /* renamed from: l */
    public final boolean f57780l;

    /* renamed from: m */
    public String f57781m;

    /* renamed from: p */
    public static final b f57768p = new b(null);

    /* renamed from: n */
    public static final C19692d f57766n = new a().m62947e().m62943a();

    /* renamed from: o */
    public static final C19692d f57767o = new a().m62949g().m62946d(Integer.MAX_VALUE, TimeUnit.SECONDS).m62943a();

    /* renamed from: okhttp3.d$a */
    public static final class a {

        /* renamed from: a */
        public boolean f57782a;

        /* renamed from: b */
        public boolean f57783b;

        /* renamed from: c */
        public int f57784c = -1;

        /* renamed from: d */
        public int f57785d = -1;

        /* renamed from: e */
        public int f57786e = -1;

        /* renamed from: f */
        public boolean f57787f;

        /* renamed from: g */
        public boolean f57788g;

        /* renamed from: h */
        public boolean f57789h;

        /* renamed from: a */
        public final C19692d m62943a() {
            return new C19692d(this.f57782a, this.f57783b, this.f57784c, -1, false, false, false, this.f57785d, this.f57786e, this.f57787f, this.f57788g, this.f57789h, null, null);
        }

        /* renamed from: b */
        public final int m62944b(long j11) {
            if (j11 > Integer.MAX_VALUE) {
                return Integer.MAX_VALUE;
            }
            return (int) j11;
        }

        /* renamed from: c */
        public final a m62945c(int i11, TimeUnit timeUnit) {
            Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
            if (i11 >= 0) {
                this.f57784c = m62944b(timeUnit.toSeconds(i11));
                return this;
            }
            throw new IllegalArgumentException(("maxAge < 0: " + i11).toString());
        }

        /* renamed from: d */
        public final a m62946d(int i11, TimeUnit timeUnit) {
            Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
            if (i11 >= 0) {
                this.f57785d = m62944b(timeUnit.toSeconds(i11));
                return this;
            }
            throw new IllegalArgumentException(("maxStale < 0: " + i11).toString());
        }

        /* renamed from: e */
        public final a m62947e() {
            this.f57782a = true;
            return this;
        }

        /* renamed from: f */
        public final a m62948f() {
            this.f57783b = true;
            return this;
        }

        /* renamed from: g */
        public final a m62949g() {
            this.f57787f = true;
            return this;
        }
    }

    /* renamed from: okhttp3.d$b */
    public static final class b {
        public b() {
        }

        /* renamed from: a */
        public final int m62950a(String str, String str2, int i11) {
            int length = str.length();
            while (i11 < length) {
                if (StringsKt.contains$default((CharSequence) str2, str.charAt(i11), false, 2, (Object) null)) {
                    return i11;
                }
                i11++;
            }
            return str.length();
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x004b  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00e0  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00e4  */
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final okhttp3.C19692d m62951b(okhttp3.C19729s r33) {
            /*
                Method dump skipped, instructions count: 417
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.C19692d.b.m62951b(okhttp3.s):okhttp3.d");
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public C19692d(boolean z11, boolean z12, int i11, int i12, boolean z13, boolean z14, boolean z15, int i13, int i14, boolean z16, boolean z17, boolean z18, String str) {
        this.f57769a = z11;
        this.f57770b = z12;
        this.f57771c = i11;
        this.f57772d = i12;
        this.f57773e = z13;
        this.f57774f = z14;
        this.f57775g = z15;
        this.f57776h = i13;
        this.f57777i = i14;
        this.f57778j = z16;
        this.f57779k = z17;
        this.f57780l = z18;
        this.f57781m = str;
    }

    /* renamed from: a */
    public final boolean m62934a() {
        return this.f57773e;
    }

    /* renamed from: b */
    public final boolean m62935b() {
        return this.f57774f;
    }

    /* renamed from: c */
    public final int m62936c() {
        return this.f57771c;
    }

    /* renamed from: d */
    public final int m62937d() {
        return this.f57776h;
    }

    /* renamed from: e */
    public final int m62938e() {
        return this.f57777i;
    }

    /* renamed from: f */
    public final boolean m62939f() {
        return this.f57775g;
    }

    /* renamed from: g */
    public final boolean m62940g() {
        return this.f57769a;
    }

    /* renamed from: h */
    public final boolean m62941h() {
        return this.f57770b;
    }

    /* renamed from: i */
    public final boolean m62942i() {
        return this.f57778j;
    }

    public String toString() {
        String str = this.f57781m;
        if (str != null) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f57769a) {
            sb2.append("no-cache, ");
        }
        if (this.f57770b) {
            sb2.append("no-store, ");
        }
        if (this.f57771c != -1) {
            sb2.append("max-age=");
            sb2.append(this.f57771c);
            sb2.append(AVFSCacheConstants.COMMA_SEP);
        }
        if (this.f57772d != -1) {
            sb2.append("s-maxage=");
            sb2.append(this.f57772d);
            sb2.append(AVFSCacheConstants.COMMA_SEP);
        }
        if (this.f57773e) {
            sb2.append("private, ");
        }
        if (this.f57774f) {
            sb2.append("public, ");
        }
        if (this.f57775g) {
            sb2.append("must-revalidate, ");
        }
        if (this.f57776h != -1) {
            sb2.append("max-stale=");
            sb2.append(this.f57776h);
            sb2.append(AVFSCacheConstants.COMMA_SEP);
        }
        if (this.f57777i != -1) {
            sb2.append("min-fresh=");
            sb2.append(this.f57777i);
            sb2.append(AVFSCacheConstants.COMMA_SEP);
        }
        if (this.f57778j) {
            sb2.append("only-if-cached, ");
        }
        if (this.f57779k) {
            sb2.append("no-transform, ");
        }
        if (this.f57780l) {
            sb2.append("immutable, ");
        }
        if (sb2.length() == 0) {
            return "";
        }
        sb2.delete(sb2.length() - 2, sb2.length());
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        this.f57781m = string;
        return string;
    }

    public /* synthetic */ C19692d(boolean z11, boolean z12, int i11, int i12, boolean z13, boolean z14, boolean z15, int i13, int i14, boolean z16, boolean z17, boolean z18, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(z11, z12, i11, i12, z13, z14, z15, i13, i14, z16, z17, z18, str);
    }
}
