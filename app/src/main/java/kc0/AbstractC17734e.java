package kc0;

import hc0.AbstractC15098b;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import oc0.C19634h;
import okhttp3.C19687a0;
import okhttp3.C19721l;
import okhttp3.C19729s;
import okhttp3.C19730t;
import okhttp3.InterfaceC19723m;
import okio.ByteString;
import okio.C19781e;

/* renamed from: kc0.e */
/* loaded from: classes3.dex */
public abstract class AbstractC17734e {

    /* renamed from: a */
    public static final ByteString f52596a;

    /* renamed from: b */
    public static final ByteString f52597b;

    static {
        ByteString.Companion companion = ByteString.INSTANCE;
        f52596a = companion.m63698d("\"\\");
        f52597b = companion.m63698d("\t ,=");
    }

    /* renamed from: a */
    public static final List m57716a(C19729s parseChallenges, String headerName) {
        Intrinsics.checkNotNullParameter(parseChallenges, "$this$parseChallenges");
        Intrinsics.checkNotNullParameter(headerName, "headerName");
        ArrayList arrayList = new ArrayList();
        int size = parseChallenges.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (StringsKt.equals(headerName, parseChallenges.m63264f(i11), true)) {
                try {
                    m57718c(new C19781e().mo63816f0(parseChallenges.m63268p(i11)), arrayList);
                } catch (EOFException e11) {
                    C19634h.f57590c.m62712g().m62705k("Unable to parse challenge", 5, e11);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public static final boolean m57717b(C19687a0 promisesBody) {
        Intrinsics.checkNotNullParameter(promisesBody, "$this$promisesBody");
        if (Intrinsics.areEqual(promisesBody.m62857S().m63662h(), "HEAD")) {
            return false;
        }
        int iM62863g = promisesBody.m62863g();
        return (((iM62863g >= 100 && iM62863g < 200) || iM62863g == 204 || iM62863g == 304) && AbstractC15098b.m52771s(promisesBody) == -1 && !StringsKt.equals("chunked", C19687a0.m62850k(promisesBody, "Transfer-Encoding", null, 2, null), true)) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0087, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0087, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0092  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m57718c(okio.C19781e r7, java.util.List r8) {
        /*
            r0 = 0
        L1:
            r1 = r0
        L2:
            if (r1 != 0) goto Lf
            m57722g(r7)
            java.lang.String r1 = m57720e(r7)
            if (r1 != 0) goto Lf
            goto Lc9
        Lf:
            boolean r2 = m57722g(r7)
            java.lang.String r3 = m57720e(r7)
            if (r3 != 0) goto L2e
            boolean r7 = r7.mo63811c1()
            if (r7 != 0) goto L21
            goto Lc9
        L21:
            okhttp3.g r7 = new okhttp3.g
            java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()
            r7.<init>(r1, r0)
            r8.add(r7)
            return
        L2e:
            r4 = 61
            byte r4 = (byte) r4
            int r5 = hc0.AbstractC15098b.m52738J(r7, r4)
            boolean r6 = m57722g(r7)
            if (r2 != 0) goto L6a
            if (r6 != 0) goto L43
            boolean r2 = r7.mo63811c1()
            if (r2 == 0) goto L6a
        L43:
            okhttp3.g r2 = new okhttp3.g
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r3)
            java.lang.String r3 = "="
            java.lang.String r3 = kotlin.text.StringsKt.repeat(r3, r5)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            java.util.Map r3 = java.util.Collections.singletonMap(r0, r3)
            java.lang.String r4 = "Collections.singletonMap…ek + \"=\".repeat(eqCount))"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
            r2.<init>(r1, r3)
            r8.add(r2)
            goto L1
        L6a:
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            int r6 = hc0.AbstractC15098b.m52738J(r7, r4)
            int r5 = r5 + r6
        L74:
            if (r3 != 0) goto L85
            java.lang.String r3 = m57720e(r7)
            boolean r5 = m57722g(r7)
            if (r5 == 0) goto L81
            goto L87
        L81:
            int r5 = hc0.AbstractC15098b.m52738J(r7, r4)
        L85:
            if (r5 != 0) goto L92
        L87:
            okhttp3.g r4 = new okhttp3.g
            r4.<init>(r1, r2)
            r8.add(r4)
            r1 = r3
            goto L2
        L92:
            r6 = 1
            if (r5 <= r6) goto L96
            goto Lc9
        L96:
            boolean r6 = m57722g(r7)
            if (r6 == 0) goto L9d
            goto Lc9
        L9d:
            r6 = 34
            byte r6 = (byte) r6
            boolean r6 = m57723h(r7, r6)
            if (r6 == 0) goto Lab
            java.lang.String r6 = m57719d(r7)
            goto Laf
        Lab:
            java.lang.String r6 = m57720e(r7)
        Laf:
            if (r6 == 0) goto Lc9
            java.lang.Object r3 = r2.put(r3, r6)
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto Lba
            goto Lc9
        Lba:
            boolean r3 = m57722g(r7)
            if (r3 != 0) goto Lc7
            boolean r3 = r7.mo63811c1()
            if (r3 != 0) goto Lc7
            goto Lc9
        Lc7:
            r3 = r0
            goto L74
        Lc9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kc0.AbstractC17734e.m57718c(okio.e, java.util.List):void");
    }

    /* renamed from: d */
    public static final String m57719d(C19781e c19781e) {
        byte b11 = (byte) 34;
        if (!(c19781e.readByte() == b11)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        C19781e c19781e2 = new C19781e();
        while (true) {
            long jMo63795P = c19781e.mo63795P(f52596a);
            if (jMo63795P == -1) {
                return null;
            }
            if (c19781e.m63825n(jMo63795P) == b11) {
                c19781e2.mo16242l0(c19781e, jMo63795P);
                c19781e.readByte();
                return c19781e2.m63801U();
            }
            if (c19781e.size() == jMo63795P + 1) {
                return null;
            }
            c19781e2.mo16242l0(c19781e, jMo63795P);
            c19781e.readByte();
            c19781e2.mo16242l0(c19781e, 1L);
        }
    }

    /* renamed from: e */
    public static final String m57720e(C19781e c19781e) {
        long jMo63795P = c19781e.mo63795P(f52597b);
        if (jMo63795P == -1) {
            jMo63795P = c19781e.size();
        }
        if (jMo63795P != 0) {
            return c19781e.mo63791M0(jMo63795P);
        }
        return null;
    }

    /* renamed from: f */
    public static final void m57721f(InterfaceC19723m receiveHeaders, C19730t url, C19729s headers) {
        Intrinsics.checkNotNullParameter(receiveHeaders, "$this$receiveHeaders");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        if (receiveHeaders == InterfaceC19723m.f58137a) {
            return;
        }
        List listM63209e = C19721l.f58115n.m63209e(url, headers);
        if (listM63209e.isEmpty()) {
            return;
        }
        receiveHeaders.mo20241b(url, listM63209e);
    }

    /* renamed from: g */
    public static final boolean m57722g(C19781e c19781e) {
        boolean z11 = false;
        while (!c19781e.mo63811c1()) {
            byte bM63825n = c19781e.m63825n(0L);
            if (bM63825n == 9 || bM63825n == 32) {
                c19781e.readByte();
            } else {
                if (bM63825n != 44) {
                    break;
                }
                c19781e.readByte();
                z11 = true;
            }
        }
        return z11;
    }

    /* renamed from: h */
    public static final boolean m57723h(C19781e c19781e, byte b11) {
        return !c19781e.mo63811c1() && c19781e.m63825n(0L) == b11;
    }
}
