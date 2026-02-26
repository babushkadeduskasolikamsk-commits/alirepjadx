package mc0;

import com.aliexpress.aer.webview.data.pojo.AerWebViewHeaders;
import com.taobao.accs.common.Constants;
import com.taobao.orange.OConstant;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import hc0.AbstractC15098b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.KotlinVersion;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.AbstractC19818x;
import okio.ByteString;
import okio.C19781e;
import okio.InterfaceC19785g;
import okio.InterfaceC19802k0;

/* renamed from: mc0.b */
/* loaded from: classes3.dex */
public final class C19091b {

    /* renamed from: a */
    public static final C19090a[] f55599a;

    /* renamed from: b */
    public static final Map f55600b;

    /* renamed from: c */
    public static final C19091b f55601c;

    static {
        C19091b c19091b = new C19091b();
        f55601c = c19091b;
        C19090a c19090a = new C19090a(C19090a.f55594i, "");
        ByteString byteString = C19090a.f55591f;
        C19090a c19090a2 = new C19090a(byteString, "GET");
        C19090a c19090a3 = new C19090a(byteString, "POST");
        ByteString byteString2 = C19090a.f55592g;
        C19090a c19090a4 = new C19090a(byteString2, "/");
        C19090a c19090a5 = new C19090a(byteString2, "/index.html");
        ByteString byteString3 = C19090a.f55593h;
        C19090a c19090a6 = new C19090a(byteString3, OConstant.HTTP);
        C19090a c19090a7 = new C19090a(byteString3, "https");
        ByteString byteString4 = C19090a.f55590e;
        f55599a = new C19090a[]{c19090a, c19090a2, c19090a3, c19090a4, c19090a5, c19090a6, c19090a7, new C19090a(byteString4, "200"), new C19090a(byteString4, "204"), new C19090a(byteString4, "206"), new C19090a(byteString4, "304"), new C19090a(byteString4, "400"), new C19090a(byteString4, "404"), new C19090a(byteString4, "500"), new C19090a("accept-charset", ""), new C19090a("accept-encoding", "gzip, deflate"), new C19090a("accept-language", ""), new C19090a("accept-ranges", ""), new C19090a(AerWebViewHeaders.HEADER_KEY_ACCEPT, ""), new C19090a(AerWebViewHeaders.HEADER_KEY_ACCESS_CONTROL_ALLOW_ORIGIN, ""), new C19090a("age", ""), new C19090a("allow", ""), new C19090a("authorization", ""), new C19090a("cache-control", ""), new C19090a("content-disposition", ""), new C19090a("content-encoding", ""), new C19090a("content-language", ""), new C19090a("content-length", ""), new C19090a("content-location", ""), new C19090a("content-range", ""), new C19090a(AerWebViewHeaders.HEADER_KEY_CONTENT_TYPE, ""), new C19090a("cookie", ""), new C19090a("date", ""), new C19090a("etag", ""), new C19090a("expect", ""), new C19090a("expires", ""), new C19090a("from", ""), new C19090a(Constants.KEY_HOST, ""), new C19090a("if-match", ""), new C19090a("if-modified-since", ""), new C19090a("if-none-match", ""), new C19090a("if-range", ""), new C19090a("if-unmodified-since", ""), new C19090a("last-modified", ""), new C19090a("link", ""), new C19090a("location", ""), new C19090a("max-forwards", ""), new C19090a("proxy-authenticate", ""), new C19090a("proxy-authorization", ""), new C19090a("range", ""), new C19090a(MtopJSBridge.MtopJSParam.REFERER, ""), new C19090a("refresh", ""), new C19090a("retry-after", ""), new C19090a("server", ""), new C19090a("set-cookie", ""), new C19090a("strict-transport-security", ""), new C19090a("transfer-encoding", ""), new C19090a(MtopJSBridge.MtopJSParam.USER_AGENT, ""), new C19090a("vary", ""), new C19090a("via", ""), new C19090a("www-authenticate", "")};
        f55600b = c19091b.m61220d();
    }

    /* renamed from: a */
    public final ByteString m61217a(ByteString name) throws IOException {
        Intrinsics.checkNotNullParameter(name, "name");
        int size = name.size();
        for (int i11 = 0; i11 < size; i11++) {
            byte b11 = (byte) 65;
            byte b12 = (byte) 90;
            byte b13 = name.getByte(i11);
            if (b11 <= b13 && b12 >= b13) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + name.utf8());
            }
        }
        return name;
    }

    /* renamed from: b */
    public final Map m61218b() {
        return f55600b;
    }

    /* renamed from: c */
    public final C19090a[] m61219c() {
        return f55599a;
    }

    /* renamed from: d */
    public final Map m61220d() {
        C19090a[] c19090aArr = f55599a;
        LinkedHashMap linkedHashMap = new LinkedHashMap(c19090aArr.length);
        int length = c19090aArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            C19090a[] c19090aArr2 = f55599a;
            if (!linkedHashMap.containsKey(c19090aArr2[i11].f55597b)) {
                linkedHashMap.put(c19090aArr2[i11].f55597b, Integer.valueOf(i11));
            }
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        Intrinsics.checkNotNullExpressionValue(mapUnmodifiableMap, "Collections.unmodifiableMap(result)");
        return mapUnmodifiableMap;
    }

    /* renamed from: mc0.b$a */
    public static final class a {

        /* renamed from: a */
        public final List f55602a;

        /* renamed from: b */
        public final InterfaceC19785g f55603b;

        /* renamed from: c */
        public C19090a[] f55604c;

        /* renamed from: d */
        public int f55605d;

        /* renamed from: e */
        public int f55606e;

        /* renamed from: f */
        public int f55607f;

        /* renamed from: g */
        public final int f55608g;

        /* renamed from: h */
        public int f55609h;

        public a(InterfaceC19802k0 source, int i11, int i12) {
            Intrinsics.checkNotNullParameter(source, "source");
            this.f55608g = i11;
            this.f55609h = i12;
            this.f55602a = new ArrayList();
            this.f55603b = AbstractC19818x.m64009d(source);
            this.f55604c = new C19090a[8];
            this.f55605d = r2.length - 1;
        }

        /* renamed from: a */
        public final void m61221a() {
            int i11 = this.f55609h;
            int i12 = this.f55607f;
            if (i11 < i12) {
                if (i11 == 0) {
                    m61222b();
                } else {
                    m61224d(i12 - i11);
                }
            }
        }

        /* renamed from: b */
        public final void m61222b() {
            ArraysKt.fill$default(this.f55604c, (Object) null, 0, 0, 6, (Object) null);
            this.f55605d = this.f55604c.length - 1;
            this.f55606e = 0;
            this.f55607f = 0;
        }

        /* renamed from: c */
        public final int m61223c(int i11) {
            return this.f55605d + 1 + i11;
        }

        /* renamed from: d */
        public final int m61224d(int i11) {
            int i12;
            int i13 = 0;
            if (i11 > 0) {
                int length = this.f55604c.length;
                while (true) {
                    length--;
                    i12 = this.f55605d;
                    if (length < i12 || i11 <= 0) {
                        break;
                    }
                    C19090a c19090a = this.f55604c[length];
                    Intrinsics.checkNotNull(c19090a);
                    int i14 = c19090a.f55596a;
                    i11 -= i14;
                    this.f55607f -= i14;
                    this.f55606e--;
                    i13++;
                }
                C19090a[] c19090aArr = this.f55604c;
                System.arraycopy(c19090aArr, i12 + 1, c19090aArr, i12 + 1 + i13, this.f55606e);
                this.f55605d += i13;
            }
            return i13;
        }

        /* renamed from: e */
        public final List m61225e() {
            List list = CollectionsKt.toList(this.f55602a);
            this.f55602a.clear();
            return list;
        }

        /* renamed from: f */
        public final ByteString m61226f(int i11) throws IOException {
            if (m61228h(i11)) {
                return C19091b.f55601c.m61219c()[i11].f55597b;
            }
            int iM61223c = m61223c(i11 - C19091b.f55601c.m61219c().length);
            if (iM61223c >= 0) {
                C19090a[] c19090aArr = this.f55604c;
                if (iM61223c < c19090aArr.length) {
                    C19090a c19090a = c19090aArr[iM61223c];
                    Intrinsics.checkNotNull(c19090a);
                    return c19090a.f55597b;
                }
            }
            throw new IOException("Header index too large " + (i11 + 1));
        }

        /* renamed from: g */
        public final void m61227g(int i11, C19090a c19090a) {
            this.f55602a.add(c19090a);
            int i12 = c19090a.f55596a;
            if (i11 != -1) {
                C19090a c19090a2 = this.f55604c[m61223c(i11)];
                Intrinsics.checkNotNull(c19090a2);
                i12 -= c19090a2.f55596a;
            }
            int i13 = this.f55609h;
            if (i12 > i13) {
                m61222b();
                return;
            }
            int iM61224d = m61224d((this.f55607f + i12) - i13);
            if (i11 == -1) {
                int i14 = this.f55606e + 1;
                C19090a[] c19090aArr = this.f55604c;
                if (i14 > c19090aArr.length) {
                    C19090a[] c19090aArr2 = new C19090a[c19090aArr.length * 2];
                    System.arraycopy(c19090aArr, 0, c19090aArr2, c19090aArr.length, c19090aArr.length);
                    this.f55605d = this.f55604c.length - 1;
                    this.f55604c = c19090aArr2;
                }
                int i15 = this.f55605d;
                this.f55605d = i15 - 1;
                this.f55604c[i15] = c19090a;
                this.f55606e++;
            } else {
                this.f55604c[i11 + m61223c(i11) + iM61224d] = c19090a;
            }
            this.f55607f += i12;
        }

        /* renamed from: h */
        public final boolean m61228h(int i11) {
            return i11 >= 0 && i11 <= C19091b.f55601c.m61219c().length - 1;
        }

        /* renamed from: i */
        public final int m61229i() {
            return AbstractC15098b.m52754b(this.f55603b.readByte(), KotlinVersion.MAX_COMPONENT_VALUE);
        }

        /* renamed from: j */
        public final ByteString m61230j() {
            int iM61229i = m61229i();
            boolean z11 = (iM61229i & 128) == 128;
            long jM61233m = m61233m(iM61229i, 127);
            if (!z11) {
                return this.f55603b.mo63796P0(jM61233m);
            }
            C19781e c19781e = new C19781e();
            C19098i.f55793d.m61415b(this.f55603b, jM61233m, c19781e);
            return c19781e.m63785I();
        }

        /* renamed from: k */
        public final void m61231k() throws IOException {
            while (!this.f55603b.mo63811c1()) {
                int iM52754b = AbstractC15098b.m52754b(this.f55603b.readByte(), KotlinVersion.MAX_COMPONENT_VALUE);
                if (iM52754b == 128) {
                    throw new IOException("index == 0");
                }
                if ((iM52754b & 128) == 128) {
                    m61232l(m61233m(iM52754b, 127) - 1);
                } else if (iM52754b == 64) {
                    m61235o();
                } else if ((iM52754b & 64) == 64) {
                    m61234n(m61233m(iM52754b, 63) - 1);
                } else if ((iM52754b & 32) == 32) {
                    int iM61233m = m61233m(iM52754b, 31);
                    this.f55609h = iM61233m;
                    if (iM61233m < 0 || iM61233m > this.f55608g) {
                        throw new IOException("Invalid dynamic table size update " + this.f55609h);
                    }
                    m61221a();
                } else if (iM52754b == 16 || iM52754b == 0) {
                    m61237q();
                } else {
                    m61236p(m61233m(iM52754b, 15) - 1);
                }
            }
        }

        /* renamed from: l */
        public final void m61232l(int i11) throws IOException {
            if (m61228h(i11)) {
                this.f55602a.add(C19091b.f55601c.m61219c()[i11]);
                return;
            }
            int iM61223c = m61223c(i11 - C19091b.f55601c.m61219c().length);
            if (iM61223c >= 0) {
                C19090a[] c19090aArr = this.f55604c;
                if (iM61223c < c19090aArr.length) {
                    List list = this.f55602a;
                    C19090a c19090a = c19090aArr[iM61223c];
                    Intrinsics.checkNotNull(c19090a);
                    list.add(c19090a);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i11 + 1));
        }

        /* renamed from: m */
        public final int m61233m(int i11, int i12) {
            int i13 = i11 & i12;
            if (i13 < i12) {
                return i13;
            }
            int i14 = 0;
            while (true) {
                int iM61229i = m61229i();
                if ((iM61229i & 128) == 0) {
                    return i12 + (iM61229i << i14);
                }
                i12 += (iM61229i & 127) << i14;
                i14 += 7;
            }
        }

        /* renamed from: n */
        public final void m61234n(int i11) {
            m61227g(-1, new C19090a(m61226f(i11), m61230j()));
        }

        /* renamed from: o */
        public final void m61235o() {
            m61227g(-1, new C19090a(C19091b.f55601c.m61217a(m61230j()), m61230j()));
        }

        /* renamed from: p */
        public final void m61236p(int i11) throws IOException {
            this.f55602a.add(new C19090a(m61226f(i11), m61230j()));
        }

        /* renamed from: q */
        public final void m61237q() throws IOException {
            this.f55602a.add(new C19090a(C19091b.f55601c.m61217a(m61230j()), m61230j()));
        }

        public /* synthetic */ a(InterfaceC19802k0 interfaceC19802k0, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
            this(interfaceC19802k0, i11, (i13 & 4) != 0 ? i11 : i12);
        }
    }

    /* renamed from: mc0.b$b */
    public static final class b {

        /* renamed from: a */
        public int f55610a;

        /* renamed from: b */
        public boolean f55611b;

        /* renamed from: c */
        public int f55612c;

        /* renamed from: d */
        public C19090a[] f55613d;

        /* renamed from: e */
        public int f55614e;

        /* renamed from: f */
        public int f55615f;

        /* renamed from: g */
        public int f55616g;

        /* renamed from: h */
        public int f55617h;

        /* renamed from: i */
        public final boolean f55618i;

        /* renamed from: j */
        public final C19781e f55619j;

        public b(int i11, boolean z11, C19781e out) {
            Intrinsics.checkNotNullParameter(out, "out");
            this.f55617h = i11;
            this.f55618i = z11;
            this.f55619j = out;
            this.f55610a = Integer.MAX_VALUE;
            this.f55612c = i11;
            this.f55613d = new C19090a[8];
            this.f55614e = r2.length - 1;
        }

        /* renamed from: a */
        public final void m61238a() {
            int i11 = this.f55612c;
            int i12 = this.f55616g;
            if (i11 < i12) {
                if (i11 == 0) {
                    m61239b();
                } else {
                    m61240c(i12 - i11);
                }
            }
        }

        /* renamed from: b */
        public final void m61239b() {
            ArraysKt.fill$default(this.f55613d, (Object) null, 0, 0, 6, (Object) null);
            this.f55614e = this.f55613d.length - 1;
            this.f55615f = 0;
            this.f55616g = 0;
        }

        /* renamed from: c */
        public final int m61240c(int i11) {
            int i12;
            int i13 = 0;
            if (i11 > 0) {
                int length = this.f55613d.length;
                while (true) {
                    length--;
                    i12 = this.f55614e;
                    if (length < i12 || i11 <= 0) {
                        break;
                    }
                    C19090a c19090a = this.f55613d[length];
                    Intrinsics.checkNotNull(c19090a);
                    i11 -= c19090a.f55596a;
                    int i14 = this.f55616g;
                    C19090a c19090a2 = this.f55613d[length];
                    Intrinsics.checkNotNull(c19090a2);
                    this.f55616g = i14 - c19090a2.f55596a;
                    this.f55615f--;
                    i13++;
                }
                C19090a[] c19090aArr = this.f55613d;
                System.arraycopy(c19090aArr, i12 + 1, c19090aArr, i12 + 1 + i13, this.f55615f);
                C19090a[] c19090aArr2 = this.f55613d;
                int i15 = this.f55614e;
                Arrays.fill(c19090aArr2, i15 + 1, i15 + 1 + i13, (Object) null);
                this.f55614e += i13;
            }
            return i13;
        }

        /* renamed from: d */
        public final void m61241d(C19090a c19090a) {
            int i11 = c19090a.f55596a;
            int i12 = this.f55612c;
            if (i11 > i12) {
                m61239b();
                return;
            }
            m61240c((this.f55616g + i11) - i12);
            int i13 = this.f55615f + 1;
            C19090a[] c19090aArr = this.f55613d;
            if (i13 > c19090aArr.length) {
                C19090a[] c19090aArr2 = new C19090a[c19090aArr.length * 2];
                System.arraycopy(c19090aArr, 0, c19090aArr2, c19090aArr.length, c19090aArr.length);
                this.f55614e = this.f55613d.length - 1;
                this.f55613d = c19090aArr2;
            }
            int i14 = this.f55614e;
            this.f55614e = i14 - 1;
            this.f55613d[i14] = c19090a;
            this.f55615f++;
            this.f55616g += i11;
        }

        /* renamed from: e */
        public final void m61242e(int i11) {
            this.f55617h = i11;
            int iMin = Math.min(i11, 16384);
            int i12 = this.f55612c;
            if (i12 == iMin) {
                return;
            }
            if (iMin < i12) {
                this.f55610a = Math.min(this.f55610a, iMin);
            }
            this.f55611b = true;
            this.f55612c = iMin;
            m61238a();
        }

        /* renamed from: f */
        public final void m61243f(ByteString data) {
            Intrinsics.checkNotNullParameter(data, "data");
            if (this.f55618i) {
                C19098i c19098i = C19098i.f55793d;
                if (c19098i.m61417d(data) < data.size()) {
                    C19781e c19781e = new C19781e();
                    c19098i.m61416c(data, c19781e);
                    ByteString byteStringM63785I = c19781e.m63785I();
                    m61245h(byteStringM63785I.size(), 127, 128);
                    this.f55619j.mo63792M1(byteStringM63785I);
                    return;
                }
            }
            m61245h(data.size(), 127, 0);
            this.f55619j.mo63792M1(data);
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x007e  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00c4  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00cc  */
        /* renamed from: g */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void m61244g(java.util.List r13) {
            /*
                Method dump skipped, instructions count: 264
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: mc0.C19091b.b.m61244g(java.util.List):void");
        }

        /* renamed from: h */
        public final void m61245h(int i11, int i12, int i13) {
            if (i11 < i12) {
                this.f55619j.writeByte(i11 | i13);
                return;
            }
            this.f55619j.writeByte(i13 | i12);
            int i14 = i11 - i12;
            while (i14 >= 128) {
                this.f55619j.writeByte(128 | (i14 & 127));
                i14 >>>= 7;
            }
            this.f55619j.writeByte(i14);
        }

        public /* synthetic */ b(int i11, boolean z11, C19781e c19781e, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this((i12 & 1) != 0 ? 4096 : i11, (i12 & 2) != 0 ? true : z11, c19781e);
        }
    }
}
