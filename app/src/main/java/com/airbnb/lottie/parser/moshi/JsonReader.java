package com.airbnb.lottie.parser.moshi;

import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import okio.ByteString;
import okio.C19774a0;
import okio.C19781e;
import okio.InterfaceC19785g;

/* loaded from: classes3.dex */
public abstract class JsonReader implements Closeable {

    /* renamed from: g */
    public static final String[] f13536g = new String[128];

    /* renamed from: a */
    public int f13537a;

    /* renamed from: b */
    public int[] f13538b = new int[32];

    /* renamed from: c */
    public String[] f13539c = new String[32];

    /* renamed from: d */
    public int[] f13540d = new int[32];

    /* renamed from: e */
    public boolean f13541e;

    /* renamed from: f */
    public boolean f13542f;

    public enum Token {
        BEGIN_ARRAY,
        END_ARRAY,
        BEGIN_OBJECT,
        END_OBJECT,
        NAME,
        STRING,
        NUMBER,
        BOOLEAN,
        NULL,
        END_DOCUMENT
    }

    /* renamed from: com.airbnb.lottie.parser.moshi.JsonReader$a */
    public static final class C4005a {

        /* renamed from: a */
        public final String[] f13543a;

        /* renamed from: b */
        public final C19774a0 f13544b;

        public C4005a(String[] strArr, C19774a0 c19774a0) {
            this.f13543a = strArr;
            this.f13544b = c19774a0;
        }

        /* renamed from: a */
        public static C4005a m16749a(String... strArr) {
            try {
                ByteString[] byteStringArr = new ByteString[strArr.length];
                C19781e c19781e = new C19781e();
                for (int i11 = 0; i11 < strArr.length; i11++) {
                    JsonReader.m16730N(c19781e, strArr[i11]);
                    c19781e.readByte();
                    byteStringArr[i11] = c19781e.m63785I();
                }
                return new C4005a((String[]) strArr.clone(), C19774a0.m63707p(byteStringArr));
            } catch (IOException e11) {
                throw new AssertionError(e11);
            }
        }
    }

    static {
        for (int i11 = 0; i11 <= 31; i11++) {
            f13536g[i11] = String.format("\\u%04x", Integer.valueOf(i11));
        }
        String[] strArr = f13536g;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002b  */
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m16730N(okio.InterfaceC19783f r7, java.lang.String r8) {
        /*
            java.lang.String[] r0 = com.airbnb.lottie.parser.moshi.JsonReader.f13536g
            r1 = 34
            r7.writeByte(r1)
            int r2 = r8.length()
            r3 = 0
            r4 = 0
        Ld:
            if (r3 >= r2) goto L36
            char r5 = r8.charAt(r3)
            r6 = 128(0x80, float:1.8E-43)
            if (r5 >= r6) goto L1c
            r5 = r0[r5]
            if (r5 != 0) goto L29
            goto L33
        L1c:
            r6 = 8232(0x2028, float:1.1535E-41)
            if (r5 != r6) goto L23
            java.lang.String r5 = "\\u2028"
            goto L29
        L23:
            r6 = 8233(0x2029, float:1.1537E-41)
            if (r5 != r6) goto L33
            java.lang.String r5 = "\\u2029"
        L29:
            if (r4 >= r3) goto L2e
            r7.mo63826n0(r8, r4, r3)
        L2e:
            r7.mo63816f0(r5)
            int r4 = r3 + 1
        L33:
            int r3 = r3 + 1
            goto Ld
        L36:
            if (r4 >= r2) goto L3b
            r7.mo63826n0(r8, r4, r2)
        L3b:
            r7.writeByte(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.parser.moshi.JsonReader.m16730N(okio.f, java.lang.String):void");
    }

    /* renamed from: s */
    public static JsonReader m16732s(InterfaceC19785g interfaceC19785g) {
        return new C4014b(interfaceC19785g);
    }

    /* renamed from: E */
    public final void m16733E(int i11) {
        int i12 = this.f13537a;
        int[] iArr = this.f13538b;
        if (i12 == iArr.length) {
            if (i12 == 256) {
                throw new JsonDataException("Nesting too deep at " + getPath());
            }
            this.f13538b = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f13539c;
            this.f13539c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.f13540d;
            this.f13540d = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f13538b;
        int i13 = this.f13537a;
        this.f13537a = i13 + 1;
        iArr3[i13] = i11;
    }

    /* renamed from: G */
    public abstract int mo16734G(C4005a c4005a);

    /* renamed from: I */
    public abstract void mo16735I();

    /* renamed from: K */
    public abstract void mo16736K();

    /* renamed from: S */
    public final JsonEncodingException m16737S(String str) throws JsonEncodingException {
        throw new JsonEncodingException(str + " at path " + getPath());
    }

    /* renamed from: b */
    public abstract void mo16738b();

    /* renamed from: c */
    public abstract void mo16739c();

    /* renamed from: e */
    public abstract void mo16740e();

    /* renamed from: g */
    public abstract void mo16741g();

    public final String getPath() {
        return AbstractC4013a.m16760a(this.f13537a, this.f13538b, this.f13539c, this.f13540d);
    }

    /* renamed from: h */
    public abstract boolean mo16742h();

    /* renamed from: i */
    public abstract boolean mo16743i();

    /* renamed from: j */
    public abstract double mo16744j();

    /* renamed from: k */
    public abstract int mo16745k();

    /* renamed from: m */
    public abstract String mo16746m();

    /* renamed from: n */
    public abstract String mo16747n();

    /* renamed from: t */
    public abstract Token mo16748t();
}
