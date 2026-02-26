package p315j$.time.format;

import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.time.temporal.ChronoField;

/* renamed from: j$.time.format.i */
/* loaded from: classes2.dex */
public final class C16961i implements InterfaceC16957e {

    /* renamed from: a */
    public final /* synthetic */ int f49534a;

    /* renamed from: b */
    public final Object f49535b;

    public /* synthetic */ C16961i(Object obj, int i11) {
        this.f49534a = i11;
        this.f49535b = obj;
    }

    @Override // p315j$.time.format.InterfaceC16957e
    /* renamed from: h */
    public final boolean mo56170h(C16976x c16976x, StringBuilder sb2) {
        switch (this.f49534a) {
            case 0:
                Long lM56199a = c16976x.m56199a(ChronoField.OFFSET_SECONDS);
                if (lM56199a != null) {
                    sb2.append("GMT");
                    int iM55932O = AbstractC16906a.m55932O(lM56199a.longValue());
                    if (iM55932O != 0) {
                        int iAbs = Math.abs((iM55932O / 3600) % 100);
                        int iAbs2 = Math.abs((iM55932O / 60) % 60);
                        int iAbs3 = Math.abs(iM55932O % 60);
                        sb2.append(iM55932O < 0 ? "-" : "+");
                        if (((EnumC16951E) this.f49535b) == EnumC16951E.FULL) {
                            m56175a(sb2, iAbs);
                            sb2.append(':');
                            m56175a(sb2, iAbs2);
                            if (iAbs3 != 0) {
                                sb2.append(':');
                                m56175a(sb2, iAbs3);
                                break;
                            }
                        } else {
                            if (iAbs >= 10) {
                                sb2.append((char) ((iAbs / 10) + 48));
                            }
                            sb2.append((char) ((iAbs % 10) + 48));
                            if (iAbs2 != 0 || iAbs3 != 0) {
                                sb2.append(':');
                                m56175a(sb2, iAbs2);
                                if (iAbs3 != 0) {
                                    sb2.append(':');
                                    m56175a(sb2, iAbs3);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            default:
                sb2.append((String) this.f49535b);
                break;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0124 A[PHI: r6 r14
  0x0124: PHI (r6v3 int) = (r6v2 int), (r6v4 int), (r6v4 int), (r6v4 int), (r6v4 int), (r6v4 int), (r6v4 int) binds: [B:50:0x00ce, B:55:0x00de, B:57:0x00e4, B:58:0x00e6, B:60:0x00ec, B:62:0x00f8, B:63:0x00fa] A[DONT_GENERATE, DONT_INLINE]
  0x0124: PHI (r14v5 int) = (r14v4 int), (r14v7 int), (r14v7 int), (r14v7 int), (r14v7 int), (r14v7 int), (r14v7 int) binds: [B:50:0x00ce, B:55:0x00de, B:57:0x00e4, B:58:0x00e6, B:60:0x00ec, B:62:0x00f8, B:63:0x00fa] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p315j$.time.format.InterfaceC16957e
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int mo56171i(p315j$.time.format.C16974v r12, java.lang.CharSequence r13, int r14) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p315j$.time.format.C16961i.mo56171i(j$.time.format.v, java.lang.CharSequence, int):int");
    }

    public final String toString() {
        switch (this.f49534a) {
            case 0:
                return "LocalizedOffset(" + ((EnumC16951E) this.f49535b) + ")";
            default:
                return "'" + ((String) this.f49535b).replace("'", "''") + "'";
        }
    }

    /* renamed from: a */
    public static void m56175a(StringBuilder sb2, int i11) {
        sb2.append((char) ((i11 / 10) + 48));
        sb2.append((char) ((i11 % 10) + 48));
    }

    /* renamed from: b */
    public static int m56176b(CharSequence charSequence, int i11) {
        char cCharAt = charSequence.charAt(i11);
        if (cCharAt < '0' || cCharAt > '9') {
            return -1;
        }
        return cCharAt - '0';
    }
}
