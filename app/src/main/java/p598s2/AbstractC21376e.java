package p598s2;

import android.graphics.Path;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.module.share.service.interf.GetShortUrlCallback;
import io.appmetrica.analytics.AppMetricaDefaultValues;
import java.util.ArrayList;
import kotlin.p369io.encoding.Base64;
import p502q.InterfaceC20330q;

/* renamed from: s2.e */
/* loaded from: classes3.dex */
public abstract class AbstractC21376e {

    /* renamed from: s2.e$a */
    public static class a {

        /* renamed from: a */
        public int f63321a;

        /* renamed from: b */
        public boolean f63322b;
    }

    /* renamed from: a */
    public static void m68599a(ArrayList arrayList, char c11, float[] fArr) {
        arrayList.add(new b(c11, fArr));
    }

    /* renamed from: b */
    public static boolean m68600b(b[] bVarArr, b[] bVarArr2) {
        if (bVarArr == null || bVarArr2 == null || bVarArr.length != bVarArr2.length) {
            return false;
        }
        for (int i11 = 0; i11 < bVarArr.length; i11++) {
            b bVar = bVarArr[i11];
            char c11 = bVar.f63323a;
            b bVar2 = bVarArr2[i11];
            if (c11 != bVar2.f63323a || bVar.f63324b.length != bVar2.f63324b.length) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    public static float[] m68601c(float[] fArr, int i11, int i12) {
        if (i11 > i12) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (i11 < 0 || i11 > length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i13 = i12 - i11;
        int iMin = Math.min(i13, length - i11);
        float[] fArr2 = new float[i13];
        System.arraycopy(fArr, i11, fArr2, 0, iMin);
        return fArr2;
    }

    /* renamed from: d */
    public static b[] m68602d(String str) {
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i11 = 1;
        int i12 = 0;
        while (i11 < str.length()) {
            int iM68607i = m68607i(str, i11);
            String strTrim = str.substring(i12, iM68607i).trim();
            if (strTrim.length() > 0) {
                m68599a(arrayList, strTrim.charAt(0), m68606h(strTrim));
            }
            i12 = iM68607i;
            i11 = iM68607i + 1;
        }
        if (i11 - i12 == 1 && i12 < str.length()) {
            m68599a(arrayList, str.charAt(i12), new float[0]);
        }
        return (b[]) arrayList.toArray(new b[arrayList.size()]);
    }

    /* renamed from: e */
    public static Path m68603e(String str) {
        Path path = new Path();
        b[] bVarArrM68602d = m68602d(str);
        if (bVarArrM68602d == null) {
            return null;
        }
        try {
            b.m68612e(bVarArrM68602d, path);
            return path;
        } catch (RuntimeException e11) {
            throw new RuntimeException("Error in parsing " + str, e11);
        }
    }

    /* renamed from: f */
    public static b[] m68604f(b[] bVarArr) {
        if (bVarArr == null) {
            return null;
        }
        b[] bVarArr2 = new b[bVarArr.length];
        for (int i11 = 0; i11 < bVarArr.length; i11++) {
            bVarArr2[i11] = new b(bVarArr[i11]);
        }
        return bVarArr2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0039 A[LOOP:0: B:3:0x0007->B:24:0x0039, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x003c A[SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m68605g(java.lang.String r8, int r9, p598s2.AbstractC21376e.a r10) {
        /*
            r0 = 0
            r10.f63322b = r0
            r1 = r9
            r2 = 0
            r3 = 0
            r4 = 0
        L7:
            int r5 = r8.length()
            if (r1 >= r5) goto L3c
            char r5 = r8.charAt(r1)
            r6 = 32
            r7 = 1
            if (r5 == r6) goto L29
            r6 = 69
            if (r5 == r6) goto L35
            r6 = 101(0x65, float:1.42E-43)
            if (r5 == r6) goto L35
            switch(r5) {
                case 44: goto L29;
                case 45: goto L2c;
                case 46: goto L22;
                default: goto L21;
            }
        L21:
            goto L33
        L22:
            if (r3 != 0) goto L27
            r2 = 0
            r3 = 1
            goto L36
        L27:
            r10.f63322b = r7
        L29:
            r2 = 0
            r4 = 1
            goto L36
        L2c:
            if (r1 == r9) goto L33
            if (r2 != 0) goto L33
            r10.f63322b = r7
            goto L29
        L33:
            r2 = 0
            goto L36
        L35:
            r2 = 1
        L36:
            if (r4 == 0) goto L39
            goto L3c
        L39:
            int r1 = r1 + 1
            goto L7
        L3c:
            r10.f63321a = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p598s2.AbstractC21376e.m68605g(java.lang.String, int, s2.e$a):void");
    }

    /* renamed from: h */
    public static float[] m68606h(String str) {
        if (str.charAt(0) == 'z' || str.charAt(0) == 'Z') {
            return new float[0];
        }
        try {
            float[] fArr = new float[str.length()];
            a aVar = new a();
            int length = str.length();
            int i11 = 1;
            int i12 = 0;
            while (i11 < length) {
                m68605g(str, i11, aVar);
                int i13 = aVar.f63321a;
                if (i11 < i13) {
                    fArr[i12] = Float.parseFloat(str.substring(i11, i13));
                    i12++;
                }
                i11 = aVar.f63322b ? i13 : i13 + 1;
            }
            return m68601c(fArr, 0, i12);
        } catch (NumberFormatException e11) {
            throw new RuntimeException("error in parsing \"" + str + "\"", e11);
        }
    }

    /* renamed from: i */
    public static int m68607i(String str, int i11) {
        while (i11 < str.length()) {
            char cCharAt = str.charAt(i11);
            if (((cCharAt - 'A') * (cCharAt - 'Z') <= 0 || (cCharAt - 'a') * (cCharAt - 'z') <= 0) && cCharAt != 'e' && cCharAt != 'E') {
                break;
            }
            i11++;
        }
        return i11;
    }

    /* renamed from: j */
    public static void m68608j(b[] bVarArr, b[] bVarArr2) {
        for (int i11 = 0; i11 < bVarArr2.length; i11++) {
            bVarArr[i11].f63323a = bVarArr2[i11].f63323a;
            int i12 = 0;
            while (true) {
                float[] fArr = bVarArr2[i11].f63324b;
                if (i12 < fArr.length) {
                    bVarArr[i11].f63324b[i12] = fArr[i12];
                    i12++;
                }
            }
        }
    }

    /* renamed from: s2.e$b */
    public static class b {

        /* renamed from: a */
        public char f63323a;

        /* renamed from: b */
        public float[] f63324b;

        public b(char c11, float[] fArr) {
            this.f63323a = c11;
            this.f63324b = fArr;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* renamed from: a */
        public static void m68609a(Path path, float[] fArr, char c11, char c12, float[] fArr2) {
            int i11;
            int i12;
            float f11;
            float f12;
            float f13;
            float f14;
            float f15;
            float f16;
            float f17;
            float f18;
            float f19;
            float f21;
            float f22;
            float f23;
            float f24;
            Path path2 = path;
            float f25 = fArr[0];
            float f26 = fArr[1];
            float f27 = fArr[2];
            float f28 = fArr[3];
            float f29 = fArr[4];
            float f31 = fArr[5];
            switch (c12) {
                case 'A':
                case 'a':
                    i11 = 7;
                    break;
                case 'C':
                case GetShortUrlCallback.OTHER_ERROR /* 99 */:
                    i11 = 6;
                    break;
                case InterfaceC20330q.FROM_UC_WEBVIEW_PAGECACHE /* 72 */:
                case 'V':
                case 'h':
                case SecExceptionCode.SEC_ERROR_INIT_INVALID_PARAM /* 118 */:
                    i11 = 1;
                    break;
                case Base64.mimeLineLength /* 76 */:
                case 'M':
                case 'T':
                case 'l':
                case 'm':
                case SecExceptionCode.SEC_ERROR_INIT_NULL_APPLICTION_CONTEXT /* 116 */:
                default:
                    i11 = 2;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED /* 115 */:
                    i11 = 4;
                    break;
                case AppMetricaDefaultValues.DEFAULT_DISPATCH_PERIOD_SECONDS /* 90 */:
                case SecExceptionCode.SEC_ERROR_INIT_NO_DATA_FILE /* 122 */:
                    path2.close();
                    path2.moveTo(f29, f31);
                    f25 = f29;
                    f27 = f25;
                    f26 = f31;
                    f28 = f26;
                    i11 = 2;
                    break;
            }
            float f32 = f25;
            float f33 = f26;
            float f34 = f29;
            float f35 = f31;
            int i13 = 0;
            char c13 = c11;
            while (i13 < fArr2.length) {
                if (c12 == 'A') {
                    i12 = i13;
                    int i14 = i12 + 5;
                    int i15 = i12 + 6;
                    m68611c(path, f32, f33, fArr2[i14], fArr2[i15], fArr2[i12], fArr2[i12 + 1], fArr2[i12 + 2], fArr2[i12 + 3] != 0.0f, fArr2[i12 + 4] != 0.0f);
                    f27 = fArr2[i14];
                    f32 = f27;
                    f28 = fArr2[i15];
                    f33 = f28;
                } else if (c12 == 'C') {
                    i12 = i13;
                    int i16 = i12 + 2;
                    int i17 = i12 + 3;
                    int i18 = i12 + 4;
                    int i19 = i12 + 5;
                    path2.cubicTo(fArr2[i12], fArr2[i12 + 1], fArr2[i16], fArr2[i17], fArr2[i18], fArr2[i19]);
                    float f36 = fArr2[i18];
                    float f37 = fArr2[i19];
                    float f38 = fArr2[i16];
                    float f39 = fArr2[i17];
                    f32 = f36;
                    f33 = f37;
                    f28 = f39;
                    f27 = f38;
                } else if (c12 != 'H') {
                    if (c12 != 'Q') {
                        if (c12 == 'V') {
                            i12 = i13;
                            path2.lineTo(f32, fArr2[i12]);
                            f13 = fArr2[i12];
                        } else if (c12 != 'a') {
                            if (c12 == 'c') {
                                int i21 = i13 + 2;
                                int i22 = i13 + 3;
                                int i23 = i13 + 4;
                                int i24 = i13 + 5;
                                path2.rCubicTo(fArr2[i13], fArr2[i13 + 1], fArr2[i21], fArr2[i22], fArr2[i23], fArr2[i24]);
                                float f41 = fArr2[i21] + f32;
                                float f42 = fArr2[i22] + f33;
                                f32 += fArr2[i23];
                                f33 += fArr2[i24];
                                f27 = f41;
                                f28 = f42;
                            } else if (c12 != 'h') {
                                if (c12 != 'q') {
                                    if (c12 != 'v') {
                                        if (c12 != 'L') {
                                            if (c12 == 'M') {
                                                f18 = fArr2[i13];
                                                f19 = fArr2[i13 + 1];
                                                if (i13 > 0) {
                                                    path2.lineTo(f18, f19);
                                                } else {
                                                    path2.moveTo(f18, f19);
                                                    f32 = f18;
                                                    f34 = f32;
                                                    f33 = f19;
                                                }
                                            } else if (c12 == 'S') {
                                                if (c13 == 'c' || c13 == 's' || c13 == 'C' || c13 == 'S') {
                                                    f32 = (f32 * 2.0f) - f27;
                                                    f33 = (f33 * 2.0f) - f28;
                                                }
                                                float f43 = f32;
                                                float f44 = f33;
                                                int i25 = i13 + 1;
                                                int i26 = i13 + 2;
                                                int i27 = i13 + 3;
                                                path2.cubicTo(f43, f44, fArr2[i13], fArr2[i25], fArr2[i26], fArr2[i27]);
                                                f11 = fArr2[i13];
                                                f12 = fArr2[i25];
                                                f32 = fArr2[i26];
                                                f33 = fArr2[i27];
                                                i12 = i13;
                                            } else if (c12 == 'T') {
                                                if (c13 == 'q' || c13 == 't' || c13 == 'Q' || c13 == 'T') {
                                                    f32 = (f32 * 2.0f) - f27;
                                                    f33 = (f33 * 2.0f) - f28;
                                                }
                                                int i28 = i13 + 1;
                                                path2.quadTo(f32, f33, fArr2[i13], fArr2[i28]);
                                                float f45 = fArr2[i13];
                                                f13 = fArr2[i28];
                                                f27 = f32;
                                                f28 = f33;
                                                i12 = i13;
                                                f32 = f45;
                                            } else if (c12 == 'l') {
                                                int i29 = i13 + 1;
                                                path2.rLineTo(fArr2[i13], fArr2[i29]);
                                                f32 += fArr2[i13];
                                                f17 = fArr2[i29];
                                            } else if (c12 == 'm') {
                                                float f46 = fArr2[i13];
                                                f32 += f46;
                                                float f47 = fArr2[i13 + 1];
                                                f33 += f47;
                                                if (i13 > 0) {
                                                    path2.rLineTo(f46, f47);
                                                } else {
                                                    path2.rMoveTo(f46, f47);
                                                    f34 = f32;
                                                }
                                            } else if (c12 == 's') {
                                                if (c13 == 'c' || c13 == 's' || c13 == 'C' || c13 == 'S') {
                                                    f21 = f33 - f28;
                                                    f22 = f32 - f27;
                                                } else {
                                                    f22 = 0.0f;
                                                    f21 = 0.0f;
                                                }
                                                int i31 = i13 + 1;
                                                int i32 = i13 + 2;
                                                int i33 = i13 + 3;
                                                path2.rCubicTo(f22, f21, fArr2[i13], fArr2[i31], fArr2[i32], fArr2[i33]);
                                                f14 = fArr2[i13] + f32;
                                                f15 = fArr2[i31] + f33;
                                                f32 += fArr2[i32];
                                                f16 = fArr2[i33];
                                            } else if (c12 == 't') {
                                                if (c13 == 'q' || c13 == 't' || c13 == 'Q' || c13 == 'T') {
                                                    f23 = f32 - f27;
                                                    f24 = f33 - f28;
                                                } else {
                                                    f24 = 0.0f;
                                                    f23 = 0.0f;
                                                }
                                                int i34 = i13 + 1;
                                                path2.rQuadTo(f23, f24, fArr2[i13], fArr2[i34]);
                                                float f48 = f23 + f32;
                                                float f49 = f24 + f33;
                                                f32 += fArr2[i13];
                                                f33 += fArr2[i34];
                                                f28 = f49;
                                                f27 = f48;
                                            }
                                            f35 = f33;
                                        } else {
                                            int i35 = i13 + 1;
                                            path2.lineTo(fArr2[i13], fArr2[i35]);
                                            f18 = fArr2[i13];
                                            f19 = fArr2[i35];
                                        }
                                        f32 = f18;
                                        f33 = f19;
                                    } else {
                                        path2.rLineTo(0.0f, fArr2[i13]);
                                        f17 = fArr2[i13];
                                    }
                                    f33 += f17;
                                } else {
                                    int i36 = i13 + 1;
                                    int i37 = i13 + 2;
                                    int i38 = i13 + 3;
                                    path2.rQuadTo(fArr2[i13], fArr2[i36], fArr2[i37], fArr2[i38]);
                                    f14 = fArr2[i13] + f32;
                                    f15 = fArr2[i36] + f33;
                                    f32 += fArr2[i37];
                                    f16 = fArr2[i38];
                                }
                                f33 += f16;
                                f27 = f14;
                                f28 = f15;
                            } else {
                                path2.rLineTo(fArr2[i13], 0.0f);
                                f32 += fArr2[i13];
                            }
                            i12 = i13;
                        } else {
                            int i39 = i13 + 5;
                            int i41 = i13 + 6;
                            float f51 = f33;
                            i12 = i13;
                            float f52 = f32;
                            m68611c(path, f52, f51, fArr2[i39] + f32, fArr2[i41] + f33, fArr2[i13], fArr2[i13 + 1], fArr2[i13 + 2], fArr2[i13 + 3] != 0.0f, fArr2[i13 + 4] != 0.0f);
                            f32 = f52 + fArr2[i39];
                            f33 = f51 + fArr2[i41];
                            f27 = f32;
                            f28 = f33;
                        }
                        f33 = f13;
                    } else {
                        i12 = i13;
                        int i42 = i12 + 1;
                        int i43 = i12 + 2;
                        int i44 = i12 + 3;
                        path2.quadTo(fArr2[i12], fArr2[i42], fArr2[i43], fArr2[i44]);
                        f11 = fArr2[i12];
                        f12 = fArr2[i42];
                        f32 = fArr2[i43];
                        f33 = fArr2[i44];
                    }
                    f27 = f11;
                    f28 = f12;
                } else {
                    i12 = i13;
                    path2.lineTo(fArr2[i12], f33);
                    f32 = fArr2[i12];
                }
                i13 = i12 + i11;
                path2 = path;
                c13 = c12;
            }
            fArr[0] = f32;
            fArr[1] = f33;
            fArr[2] = f27;
            fArr[3] = f28;
            fArr[4] = f34;
            fArr[5] = f35;
        }

        /* renamed from: b */
        public static void m68610b(Path path, double d11, double d12, double d13, double d14, double d15, double d16, double d17, double d18, double d19) {
            double d21 = d13;
            int iCeil = (int) Math.ceil(Math.abs((d19 * 4.0d) / 3.141592653589793d));
            double dCos = Math.cos(d17);
            double dSin = Math.sin(d17);
            double dCos2 = Math.cos(d18);
            double dSin2 = Math.sin(d18);
            double d22 = -d21;
            double d23 = d22 * dCos;
            double d24 = d14 * dSin;
            double d25 = (d23 * dSin2) - (d24 * dCos2);
            double d26 = d22 * dSin;
            double d27 = d14 * dCos;
            double d28 = (dSin2 * d26) + (dCos2 * d27);
            double d29 = d19 / iCeil;
            double d31 = d18;
            double d32 = d28;
            double d33 = d25;
            int i11 = 0;
            double d34 = d15;
            double d35 = d16;
            while (i11 < iCeil) {
                double d36 = d31 + d29;
                double dSin3 = Math.sin(d36);
                double dCos3 = Math.cos(d36);
                double d37 = (d11 + ((d21 * dCos) * dCos3)) - (d24 * dSin3);
                int i12 = i11;
                double d38 = d12 + (d13 * dSin * dCos3) + (d27 * dSin3);
                double d39 = (d23 * dSin3) - (d24 * dCos3);
                double d41 = (dSin3 * d26) + (dCos3 * d27);
                double d42 = d36 - d31;
                double dTan = Math.tan(d42 / 2.0d);
                double dSin4 = (Math.sin(d42) * (Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d)) / 3.0d;
                double d43 = d34 + (d33 * dSin4);
                path.rLineTo(0.0f, 0.0f);
                path.cubicTo((float) d43, (float) (d35 + (d32 * dSin4)), (float) (d37 - (dSin4 * d39)), (float) (d38 - (dSin4 * d41)), (float) d37, (float) d38);
                dSin = dSin;
                d29 = d29;
                d34 = d37;
                d26 = d26;
                d31 = d36;
                d32 = d41;
                dCos = dCos;
                d21 = d13;
                d35 = d38;
                i11 = i12 + 1;
                iCeil = iCeil;
                d33 = d39;
            }
        }

        /* renamed from: c */
        public static void m68611c(Path path, float f11, float f12, float f13, float f14, float f15, float f16, float f17, boolean z11, boolean z12) {
            double d11;
            double d12;
            double radians = Math.toRadians(f17);
            double dCos = Math.cos(radians);
            double dSin = Math.sin(radians);
            double d13 = f11;
            double d14 = f12;
            double d15 = f15;
            double d16 = ((d13 * dCos) + (d14 * dSin)) / d15;
            double d17 = f16;
            double d18 = (((-f11) * dSin) + (d14 * dCos)) / d17;
            double d19 = f14;
            double d21 = ((f13 * dCos) + (d19 * dSin)) / d15;
            double d22 = (((-f13) * dSin) + (d19 * dCos)) / d17;
            double d23 = d16 - d21;
            double d24 = d18 - d22;
            double d25 = (d16 + d21) / 2.0d;
            double d26 = (d18 + d22) / 2.0d;
            double d27 = (d23 * d23) + (d24 * d24);
            if (d27 == 0.0d) {
                return;
            }
            double d28 = (1.0d / d27) - 0.25d;
            if (d28 < 0.0d) {
                float fSqrt = (float) (Math.sqrt(d27) / 1.99999d);
                m68611c(path, f11, f12, f13, f14, f15 * fSqrt, fSqrt * f16, f17, z11, z12);
                return;
            }
            double dSqrt = Math.sqrt(d28);
            double d29 = d23 * dSqrt;
            double d31 = dSqrt * d24;
            if (z11 == z12) {
                d11 = d25 - d31;
                d12 = d26 + d29;
            } else {
                d11 = d25 + d31;
                d12 = d26 - d29;
            }
            double dAtan2 = Math.atan2(d18 - d12, d16 - d11);
            double dAtan22 = Math.atan2(d22 - d12, d21 - d11) - dAtan2;
            if (z12 != (dAtan22 >= 0.0d)) {
                dAtan22 = dAtan22 > 0.0d ? dAtan22 - 6.283185307179586d : dAtan22 + 6.283185307179586d;
            }
            double d32 = d11 * d15;
            double d33 = d12 * d17;
            m68610b(path, (d32 * dCos) - (d33 * dSin), (d32 * dSin) + (d33 * dCos), d15, d17, d13, d14, radians, dAtan2, dAtan22);
        }

        /* renamed from: e */
        public static void m68612e(b[] bVarArr, Path path) {
            float[] fArr = new float[6];
            char c11 = 'm';
            for (int i11 = 0; i11 < bVarArr.length; i11++) {
                b bVar = bVarArr[i11];
                m68609a(path, fArr, c11, bVar.f63323a, bVar.f63324b);
                c11 = bVarArr[i11].f63323a;
            }
        }

        /* renamed from: d */
        public void m68613d(b bVar, b bVar2, float f11) {
            this.f63323a = bVar.f63323a;
            int i11 = 0;
            while (true) {
                float[] fArr = bVar.f63324b;
                if (i11 >= fArr.length) {
                    return;
                }
                this.f63324b[i11] = (fArr[i11] * (1.0f - f11)) + (bVar2.f63324b[i11] * f11);
                i11++;
            }
        }

        public b(b bVar) {
            this.f63323a = bVar.f63323a;
            float[] fArr = bVar.f63324b;
            this.f63324b = AbstractC21376e.m68601c(fArr, 0, fArr.length);
        }
    }
}
