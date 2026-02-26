package androidx.navigation;

import android.os.Bundle;
import android.os.Parcelable;
import com.adjust.sdk.Constants;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.io.Serializable;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* renamed from: androidx.navigation.q */
/* loaded from: classes3.dex */
public abstract class AbstractC2262q {

    /* renamed from: c */
    public static final l f8237c = new l(null);

    /* renamed from: d */
    public static final AbstractC2262q f8238d = new f();

    /* renamed from: e */
    public static final AbstractC2262q f8239e = new i();

    /* renamed from: f */
    public static final AbstractC2262q f8240f = new e();

    /* renamed from: g */
    public static final AbstractC2262q f8241g = new h();

    /* renamed from: h */
    public static final AbstractC2262q f8242h = new g();

    /* renamed from: i */
    public static final AbstractC2262q f8243i = new d();

    /* renamed from: j */
    public static final AbstractC2262q f8244j = new c();

    /* renamed from: k */
    public static final AbstractC2262q f8245k = new b();

    /* renamed from: l */
    public static final AbstractC2262q f8246l = new a();

    /* renamed from: m */
    public static final AbstractC2262q f8247m = new k();

    /* renamed from: n */
    public static final AbstractC2262q f8248n = new j();

    /* renamed from: a */
    public final boolean f8249a;

    /* renamed from: b */
    public final String f8250b = "nav_type";

    /* renamed from: androidx.navigation.q$a */
    public static final class a extends AbstractC2262q {
        public a() {
            super(true);
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: b */
        public String mo10851b() {
            return "boolean[]";
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public boolean[] mo10850a(Bundle bundle, String key) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(key, "key");
            return (boolean[]) bundle.get(key);
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean[] mo10899j(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new boolean[]{((Boolean) AbstractC2262q.f8245k.mo10899j(value)).booleanValue()};
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public boolean[] mo10856g(String value, boolean[] zArr) {
            boolean[] zArrPlus;
            Intrinsics.checkNotNullParameter(value, "value");
            return (zArr == null || (zArrPlus = ArraysKt.plus(zArr, mo10855f(value))) == null) ? mo10855f(value) : zArrPlus;
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public void mo10857h(Bundle bundle, String key, boolean[] zArr) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(key, "key");
            bundle.putBooleanArray(key, zArr);
        }
    }

    /* renamed from: androidx.navigation.q$b */
    public static final class b extends AbstractC2262q {
        public b() {
            super(false);
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: b */
        public String mo10851b() {
            return "boolean";
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: h */
        public /* bridge */ /* synthetic */ void mo10857h(Bundle bundle, String str, Object obj) {
            m10864k(bundle, str, ((Boolean) obj).booleanValue());
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Boolean mo10850a(Bundle bundle, String key) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(key, "key");
            return (Boolean) bundle.get(key);
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public Boolean mo10899j(String value) {
            boolean z11;
            Intrinsics.checkNotNullParameter(value, "value");
            if (Intrinsics.areEqual(value, MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)) {
                z11 = true;
            } else {
                if (!Intrinsics.areEqual(value, "false")) {
                    throw new IllegalArgumentException("A boolean NavType only accepts \"true\" or \"false\" values.");
                }
                z11 = false;
            }
            return Boolean.valueOf(z11);
        }

        /* renamed from: k */
        public void m10864k(Bundle bundle, String key, boolean z11) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(key, "key");
            bundle.putBoolean(key, z11);
        }
    }

    /* renamed from: androidx.navigation.q$c */
    public static final class c extends AbstractC2262q {
        public c() {
            super(true);
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: b */
        public String mo10851b() {
            return "float[]";
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public float[] mo10850a(Bundle bundle, String key) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(key, "key");
            return (float[]) bundle.get(key);
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public float[] mo10899j(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new float[]{((Number) AbstractC2262q.f8243i.mo10899j(value)).floatValue()};
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public float[] mo10856g(String value, float[] fArr) {
            float[] fArrPlus;
            Intrinsics.checkNotNullParameter(value, "value");
            return (fArr == null || (fArrPlus = ArraysKt.plus(fArr, mo10855f(value))) == null) ? mo10855f(value) : fArrPlus;
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public void mo10857h(Bundle bundle, String key, float[] fArr) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(key, "key");
            bundle.putFloatArray(key, fArr);
        }
    }

    /* renamed from: androidx.navigation.q$d */
    public static final class d extends AbstractC2262q {
        public d() {
            super(false);
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: b */
        public String mo10851b() {
            return "float";
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: h */
        public /* bridge */ /* synthetic */ void mo10857h(Bundle bundle, String str, Object obj) {
            m10871k(bundle, str, ((Number) obj).floatValue());
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Float mo10850a(Bundle bundle, String key) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(key, "key");
            Object obj = bundle.get(key);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Float");
            return (Float) obj;
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public Float mo10899j(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return Float.valueOf(Float.parseFloat(value));
        }

        /* renamed from: k */
        public void m10871k(Bundle bundle, String key, float f11) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(key, "key");
            bundle.putFloat(key, f11);
        }
    }

    /* renamed from: androidx.navigation.q$e */
    public static final class e extends AbstractC2262q {
        public e() {
            super(true);
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: b */
        public String mo10851b() {
            return "integer[]";
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public int[] mo10850a(Bundle bundle, String key) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(key, "key");
            return (int[]) bundle.get(key);
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public int[] mo10899j(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new int[]{((Number) AbstractC2262q.f8238d.mo10899j(value)).intValue()};
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public int[] mo10856g(String value, int[] iArr) {
            int[] iArrPlus;
            Intrinsics.checkNotNullParameter(value, "value");
            return (iArr == null || (iArrPlus = ArraysKt.plus(iArr, mo10855f(value))) == null) ? mo10855f(value) : iArrPlus;
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public void mo10857h(Bundle bundle, String key, int[] iArr) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(key, "key");
            bundle.putIntArray(key, iArr);
        }
    }

    /* renamed from: androidx.navigation.q$f */
    public static final class f extends AbstractC2262q {
        public f() {
            super(false);
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: b */
        public String mo10851b() {
            return "integer";
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: h */
        public /* bridge */ /* synthetic */ void mo10857h(Bundle bundle, String str, Object obj) {
            m10878k(bundle, str, ((Number) obj).intValue());
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Integer mo10850a(Bundle bundle, String key) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(key, "key");
            Object obj = bundle.get(key);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
            return (Integer) obj;
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public Integer mo10899j(String value) throws NumberFormatException {
            int i11;
            Intrinsics.checkNotNullParameter(value, "value");
            if (StringsKt.startsWith$default(value, "0x", false, 2, (Object) null)) {
                String strSubstring = value.substring(2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
                i11 = Integer.parseInt(strSubstring, CharsKt.checkRadix(16));
            } else {
                i11 = Integer.parseInt(value);
            }
            return Integer.valueOf(i11);
        }

        /* renamed from: k */
        public void m10878k(Bundle bundle, String key, int i11) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(key, "key");
            bundle.putInt(key, i11);
        }
    }

    /* renamed from: androidx.navigation.q$g */
    public static final class g extends AbstractC2262q {
        public g() {
            super(true);
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: b */
        public String mo10851b() {
            return "long[]";
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public long[] mo10850a(Bundle bundle, String key) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(key, "key");
            return (long[]) bundle.get(key);
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public long[] mo10899j(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new long[]{((Number) AbstractC2262q.f8241g.mo10899j(value)).longValue()};
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public long[] mo10856g(String value, long[] jArr) {
            long[] jArrPlus;
            Intrinsics.checkNotNullParameter(value, "value");
            return (jArr == null || (jArrPlus = ArraysKt.plus(jArr, mo10855f(value))) == null) ? mo10855f(value) : jArrPlus;
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public void mo10857h(Bundle bundle, String key, long[] jArr) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(key, "key");
            bundle.putLongArray(key, jArr);
        }
    }

    /* renamed from: androidx.navigation.q$h */
    public static final class h extends AbstractC2262q {
        public h() {
            super(false);
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: b */
        public String mo10851b() {
            return Constants.LONG;
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: h */
        public /* bridge */ /* synthetic */ void mo10857h(Bundle bundle, String str, Object obj) {
            m10885k(bundle, str, ((Number) obj).longValue());
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Long mo10850a(Bundle bundle, String key) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(key, "key");
            Object obj = bundle.get(key);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Long");
            return (Long) obj;
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public Long mo10899j(String value) throws NumberFormatException {
            String strSubstring;
            long j11;
            Intrinsics.checkNotNullParameter(value, "value");
            if (StringsKt.endsWith$default(value, "L", false, 2, (Object) null)) {
                strSubstring = value.substring(0, value.length() - 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            } else {
                strSubstring = value;
            }
            if (StringsKt.startsWith$default(value, "0x", false, 2, (Object) null)) {
                String strSubstring2 = strSubstring.substring(2);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
                j11 = Long.parseLong(strSubstring2, CharsKt.checkRadix(16));
            } else {
                j11 = Long.parseLong(strSubstring);
            }
            return Long.valueOf(j11);
        }

        /* renamed from: k */
        public void m10885k(Bundle bundle, String key, long j11) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(key, "key");
            bundle.putLong(key, j11);
        }
    }

    /* renamed from: androidx.navigation.q$i */
    public static final class i extends AbstractC2262q {
        public i() {
            super(false);
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: b */
        public String mo10851b() {
            return "reference";
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: h */
        public /* bridge */ /* synthetic */ void mo10857h(Bundle bundle, String str, Object obj) {
            m10888k(bundle, str, ((Number) obj).intValue());
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Integer mo10850a(Bundle bundle, String key) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(key, "key");
            Object obj = bundle.get(key);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
            return (Integer) obj;
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public Integer mo10899j(String value) throws NumberFormatException {
            int i11;
            Intrinsics.checkNotNullParameter(value, "value");
            if (StringsKt.startsWith$default(value, "0x", false, 2, (Object) null)) {
                String strSubstring = value.substring(2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
                i11 = Integer.parseInt(strSubstring, CharsKt.checkRadix(16));
            } else {
                i11 = Integer.parseInt(value);
            }
            return Integer.valueOf(i11);
        }

        /* renamed from: k */
        public void m10888k(Bundle bundle, String key, int i11) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(key, "key");
            bundle.putInt(key, i11);
        }
    }

    /* renamed from: androidx.navigation.q$j */
    public static final class j extends AbstractC2262q {
        public j() {
            super(true);
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: b */
        public String mo10851b() {
            return "string[]";
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public String[] mo10850a(Bundle bundle, String key) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(key, "key");
            return (String[]) bundle.get(key);
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public String[] mo10899j(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new String[]{value};
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public String[] mo10856g(String value, String[] strArr) {
            String[] strArr2;
            Intrinsics.checkNotNullParameter(value, "value");
            return (strArr == null || (strArr2 = (String[]) ArraysKt.plus((Object[]) strArr, (Object[]) mo10855f(value))) == null) ? mo10855f(value) : strArr2;
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public void mo10857h(Bundle bundle, String key, String[] strArr) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(key, "key");
            bundle.putStringArray(key, strArr);
        }
    }

    /* renamed from: androidx.navigation.q$k */
    public static final class k extends AbstractC2262q {
        public k() {
            super(true);
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: b */
        public String mo10851b() {
            return "string";
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public String mo10850a(Bundle bundle, String key) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(key, "key");
            return (String) bundle.get(key);
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public String mo10899j(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            if (Intrinsics.areEqual(value, "null")) {
                return null;
            }
            return value;
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public void mo10857h(Bundle bundle, String key, String str) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(key, "key");
            bundle.putString(key, str);
        }
    }

    /* renamed from: androidx.navigation.q$l */
    public static final class l {
        public /* synthetic */ l(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public AbstractC2262q m10896a(String str, String str2) throws ClassNotFoundException {
            String strSubstring;
            AbstractC2262q abstractC2262q = AbstractC2262q.f8238d;
            if (Intrinsics.areEqual(abstractC2262q.mo10851b(), str)) {
                return abstractC2262q;
            }
            AbstractC2262q abstractC2262q2 = AbstractC2262q.f8240f;
            if (Intrinsics.areEqual(abstractC2262q2.mo10851b(), str)) {
                return abstractC2262q2;
            }
            AbstractC2262q abstractC2262q3 = AbstractC2262q.f8241g;
            if (Intrinsics.areEqual(abstractC2262q3.mo10851b(), str)) {
                return abstractC2262q3;
            }
            AbstractC2262q abstractC2262q4 = AbstractC2262q.f8242h;
            if (Intrinsics.areEqual(abstractC2262q4.mo10851b(), str)) {
                return abstractC2262q4;
            }
            AbstractC2262q abstractC2262q5 = AbstractC2262q.f8245k;
            if (Intrinsics.areEqual(abstractC2262q5.mo10851b(), str)) {
                return abstractC2262q5;
            }
            AbstractC2262q abstractC2262q6 = AbstractC2262q.f8246l;
            if (Intrinsics.areEqual(abstractC2262q6.mo10851b(), str)) {
                return abstractC2262q6;
            }
            AbstractC2262q abstractC2262q7 = AbstractC2262q.f8247m;
            if (Intrinsics.areEqual(abstractC2262q7.mo10851b(), str)) {
                return abstractC2262q7;
            }
            AbstractC2262q abstractC2262q8 = AbstractC2262q.f8248n;
            if (Intrinsics.areEqual(abstractC2262q8.mo10851b(), str)) {
                return abstractC2262q8;
            }
            AbstractC2262q abstractC2262q9 = AbstractC2262q.f8243i;
            if (Intrinsics.areEqual(abstractC2262q9.mo10851b(), str)) {
                return abstractC2262q9;
            }
            AbstractC2262q abstractC2262q10 = AbstractC2262q.f8244j;
            if (Intrinsics.areEqual(abstractC2262q10.mo10851b(), str)) {
                return abstractC2262q10;
            }
            AbstractC2262q abstractC2262q11 = AbstractC2262q.f8239e;
            if (Intrinsics.areEqual(abstractC2262q11.mo10851b(), str)) {
                return abstractC2262q11;
            }
            if (str == null || str.length() == 0) {
                return abstractC2262q7;
            }
            try {
                if (!StringsKt.startsWith$default(str, ".", false, 2, (Object) null) || str2 == null) {
                    strSubstring = str;
                } else {
                    strSubstring = str2 + str;
                }
                if (StringsKt.endsWith$default(str, "[]", false, 2, (Object) null)) {
                    strSubstring = strSubstring.substring(0, strSubstring.length() - 2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    Class<?> cls = Class.forName(strSubstring);
                    if (Parcelable.class.isAssignableFrom(cls)) {
                        Intrinsics.checkNotNull(cls, "null cannot be cast to non-null type java.lang.Class<android.os.Parcelable>");
                        return new n(cls);
                    }
                    if (Serializable.class.isAssignableFrom(cls)) {
                        Intrinsics.checkNotNull(cls, "null cannot be cast to non-null type java.lang.Class<java.io.Serializable>");
                        return new p(cls);
                    }
                } else {
                    Class<?> cls2 = Class.forName(strSubstring);
                    if (Parcelable.class.isAssignableFrom(cls2)) {
                        Intrinsics.checkNotNull(cls2, "null cannot be cast to non-null type java.lang.Class<kotlin.Any?>");
                        return new o(cls2);
                    }
                    if (Enum.class.isAssignableFrom(cls2)) {
                        Intrinsics.checkNotNull(cls2, "null cannot be cast to non-null type java.lang.Class<kotlin.Enum<*>>");
                        return new m(cls2);
                    }
                    if (Serializable.class.isAssignableFrom(cls2)) {
                        Intrinsics.checkNotNull(cls2, "null cannot be cast to non-null type java.lang.Class<java.io.Serializable>");
                        return new q(cls2);
                    }
                }
                throw new IllegalArgumentException(strSubstring + " is not Serializable or Parcelable.");
            } catch (ClassNotFoundException e11) {
                throw new RuntimeException(e11);
            }
        }

        /* renamed from: b */
        public final AbstractC2262q m10897b(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            try {
                try {
                    try {
                        try {
                            AbstractC2262q abstractC2262q = AbstractC2262q.f8238d;
                            abstractC2262q.mo10899j(value);
                            Intrinsics.checkNotNull(abstractC2262q, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                            return abstractC2262q;
                        } catch (IllegalArgumentException unused) {
                            AbstractC2262q abstractC2262q2 = AbstractC2262q.f8243i;
                            abstractC2262q2.mo10899j(value);
                            Intrinsics.checkNotNull(abstractC2262q2, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                            return abstractC2262q2;
                        }
                    } catch (IllegalArgumentException unused2) {
                        AbstractC2262q abstractC2262q3 = AbstractC2262q.f8247m;
                        Intrinsics.checkNotNull(abstractC2262q3, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                        return abstractC2262q3;
                    }
                } catch (IllegalArgumentException unused3) {
                    AbstractC2262q abstractC2262q4 = AbstractC2262q.f8241g;
                    abstractC2262q4.mo10899j(value);
                    Intrinsics.checkNotNull(abstractC2262q4, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                    return abstractC2262q4;
                }
            } catch (IllegalArgumentException unused4) {
                AbstractC2262q abstractC2262q5 = AbstractC2262q.f8245k;
                abstractC2262q5.mo10899j(value);
                Intrinsics.checkNotNull(abstractC2262q5, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                return abstractC2262q5;
            }
        }

        /* renamed from: c */
        public final AbstractC2262q m10898c(Object obj) {
            if (obj instanceof Integer) {
                AbstractC2262q abstractC2262q = AbstractC2262q.f8238d;
                Intrinsics.checkNotNull(abstractC2262q, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                return abstractC2262q;
            }
            if (obj instanceof int[]) {
                AbstractC2262q abstractC2262q2 = AbstractC2262q.f8240f;
                Intrinsics.checkNotNull(abstractC2262q2, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                return abstractC2262q2;
            }
            if (obj instanceof Long) {
                AbstractC2262q abstractC2262q3 = AbstractC2262q.f8241g;
                Intrinsics.checkNotNull(abstractC2262q3, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                return abstractC2262q3;
            }
            if (obj instanceof long[]) {
                AbstractC2262q abstractC2262q4 = AbstractC2262q.f8242h;
                Intrinsics.checkNotNull(abstractC2262q4, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                return abstractC2262q4;
            }
            if (obj instanceof Float) {
                AbstractC2262q abstractC2262q5 = AbstractC2262q.f8243i;
                Intrinsics.checkNotNull(abstractC2262q5, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                return abstractC2262q5;
            }
            if (obj instanceof float[]) {
                AbstractC2262q abstractC2262q6 = AbstractC2262q.f8244j;
                Intrinsics.checkNotNull(abstractC2262q6, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                return abstractC2262q6;
            }
            if (obj instanceof Boolean) {
                AbstractC2262q abstractC2262q7 = AbstractC2262q.f8245k;
                Intrinsics.checkNotNull(abstractC2262q7, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                return abstractC2262q7;
            }
            if (obj instanceof boolean[]) {
                AbstractC2262q abstractC2262q8 = AbstractC2262q.f8246l;
                Intrinsics.checkNotNull(abstractC2262q8, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                return abstractC2262q8;
            }
            if ((obj instanceof String) || obj == null) {
                AbstractC2262q abstractC2262q9 = AbstractC2262q.f8247m;
                Intrinsics.checkNotNull(abstractC2262q9, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                return abstractC2262q9;
            }
            if ((obj instanceof Object[]) && (((Object[]) obj) instanceof String[])) {
                AbstractC2262q abstractC2262q10 = AbstractC2262q.f8248n;
                Intrinsics.checkNotNull(abstractC2262q10, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                return abstractC2262q10;
            }
            if (obj.getClass().isArray()) {
                Class<?> componentType = obj.getClass().getComponentType();
                Intrinsics.checkNotNull(componentType);
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    Class<?> componentType2 = obj.getClass().getComponentType();
                    Intrinsics.checkNotNull(componentType2, "null cannot be cast to non-null type java.lang.Class<android.os.Parcelable>");
                    return new n(componentType2);
                }
            }
            if (obj.getClass().isArray()) {
                Class<?> componentType3 = obj.getClass().getComponentType();
                Intrinsics.checkNotNull(componentType3);
                if (Serializable.class.isAssignableFrom(componentType3)) {
                    Class<?> componentType4 = obj.getClass().getComponentType();
                    Intrinsics.checkNotNull(componentType4, "null cannot be cast to non-null type java.lang.Class<java.io.Serializable>");
                    return new p(componentType4);
                }
            }
            if (obj instanceof Parcelable) {
                return new o(obj.getClass());
            }
            if (obj instanceof Enum) {
                return new m(obj.getClass());
            }
            if (obj instanceof Serializable) {
                return new q(obj.getClass());
            }
            throw new IllegalArgumentException("Object of type " + obj.getClass().getName() + " is not supported for navigation arguments.");
        }

        public l() {
        }
    }

    /* renamed from: androidx.navigation.q$m */
    public static final class m extends q {

        /* renamed from: p */
        public final Class f8251p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(Class type) {
            super(false, type);
            Intrinsics.checkNotNullParameter(type, "type");
            if (type.isEnum()) {
                this.f8251p = type;
                return;
            }
            throw new IllegalArgumentException((type + " is not an Enum type.").toString());
        }

        @Override // androidx.navigation.AbstractC2262q.q, androidx.navigation.AbstractC2262q
        /* renamed from: b */
        public String mo10851b() {
            String name = this.f8251p.getName();
            Intrinsics.checkNotNullExpressionValue(name, "type.name");
            return name;
        }

        @Override // androidx.navigation.AbstractC2262q.q
        /* renamed from: l, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Enum mo10899j(String value) {
            Object obj;
            Intrinsics.checkNotNullParameter(value, "value");
            Object[] enumConstants = this.f8251p.getEnumConstants();
            Intrinsics.checkNotNullExpressionValue(enumConstants, "type.enumConstants");
            int length = enumConstants.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    obj = null;
                    break;
                }
                obj = enumConstants[i11];
                if (StringsKt.equals(((Enum) obj).name(), value, true)) {
                    break;
                }
                i11++;
            }
            Enum r32 = (Enum) obj;
            if (r32 != null) {
                return r32;
            }
            throw new IllegalArgumentException("Enum value " + value + " not found for type " + this.f8251p.getName() + '.');
        }
    }

    /* renamed from: androidx.navigation.q$n */
    public static final class n extends AbstractC2262q {

        /* renamed from: o */
        public final Class f8252o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(Class type) throws ClassNotFoundException {
            super(true);
            Intrinsics.checkNotNullParameter(type, "type");
            if (!Parcelable.class.isAssignableFrom(type)) {
                throw new IllegalArgumentException((type + " does not implement Parcelable.").toString());
            }
            try {
                Class<?> cls = Class.forName("[L" + type.getName() + ';');
                Intrinsics.checkNotNull(cls, "null cannot be cast to non-null type java.lang.Class<kotlin.Array<D of androidx.navigation.NavType.ParcelableArrayType>>");
                this.f8252o = cls;
            } catch (ClassNotFoundException e11) {
                throw new RuntimeException(e11);
            }
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: b */
        public String mo10851b() {
            String name = this.f8252o.getName();
            Intrinsics.checkNotNullExpressionValue(name, "arrayType.name");
            return name;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !Intrinsics.areEqual(n.class, obj.getClass())) {
                return false;
            }
            return Intrinsics.areEqual(this.f8252o, ((n) obj).f8252o);
        }

        public int hashCode() {
            return this.f8252o.hashCode();
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Parcelable[] mo10850a(Bundle bundle, String key) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(key, "key");
            return (Parcelable[]) bundle.get(key);
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public Parcelable[] mo10899j(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public void mo10857h(Bundle bundle, String key, Parcelable[] parcelableArr) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(key, "key");
            this.f8252o.cast(parcelableArr);
            bundle.putParcelableArray(key, parcelableArr);
        }
    }

    /* renamed from: androidx.navigation.q$o */
    public static final class o extends AbstractC2262q {

        /* renamed from: o */
        public final Class f8253o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(Class type) {
            super(true);
            Intrinsics.checkNotNullParameter(type, "type");
            if (Parcelable.class.isAssignableFrom(type) || Serializable.class.isAssignableFrom(type)) {
                this.f8253o = type;
                return;
            }
            throw new IllegalArgumentException((type + " does not implement Parcelable or Serializable.").toString());
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: a */
        public Object mo10850a(Bundle bundle, String key) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(key, "key");
            return bundle.get(key);
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: b */
        public String mo10851b() {
            String name = this.f8253o.getName();
            Intrinsics.checkNotNullExpressionValue(name, "type.name");
            return name;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !Intrinsics.areEqual(o.class, obj.getClass())) {
                return false;
            }
            return Intrinsics.areEqual(this.f8253o, ((o) obj).f8253o);
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: f */
        public Object mo10899j(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            throw new UnsupportedOperationException("Parcelables don't support default values.");
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: h */
        public void mo10857h(Bundle bundle, String key, Object obj) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(key, "key");
            this.f8253o.cast(obj);
            if (obj == null || (obj instanceof Parcelable)) {
                bundle.putParcelable(key, (Parcelable) obj);
            } else if (obj instanceof Serializable) {
                bundle.putSerializable(key, (Serializable) obj);
            }
        }

        public int hashCode() {
            return this.f8253o.hashCode();
        }
    }

    /* renamed from: androidx.navigation.q$p */
    public static final class p extends AbstractC2262q {

        /* renamed from: o */
        public final Class f8254o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(Class type) throws ClassNotFoundException {
            super(true);
            Intrinsics.checkNotNullParameter(type, "type");
            if (!Serializable.class.isAssignableFrom(type)) {
                throw new IllegalArgumentException((type + " does not implement Serializable.").toString());
            }
            try {
                Class<?> cls = Class.forName("[L" + type.getName() + ';');
                Intrinsics.checkNotNull(cls, "null cannot be cast to non-null type java.lang.Class<kotlin.Array<D of androidx.navigation.NavType.SerializableArrayType>>");
                this.f8254o = cls;
            } catch (ClassNotFoundException e11) {
                throw new RuntimeException(e11);
            }
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: b */
        public String mo10851b() {
            String name = this.f8254o.getName();
            Intrinsics.checkNotNullExpressionValue(name, "arrayType.name");
            return name;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !Intrinsics.areEqual(p.class, obj.getClass())) {
                return false;
            }
            return Intrinsics.areEqual(this.f8254o, ((p) obj).f8254o);
        }

        public int hashCode() {
            return this.f8254o.hashCode();
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Serializable[] mo10850a(Bundle bundle, String key) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(key, "key");
            return (Serializable[]) bundle.get(key);
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public Serializable[] mo10899j(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public void mo10857h(Bundle bundle, String key, Serializable[] serializableArr) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(key, "key");
            this.f8254o.cast(serializableArr);
            bundle.putSerializable(key, serializableArr);
        }
    }

    public AbstractC2262q(boolean z11) {
        this.f8249a = z11;
    }

    /* renamed from: a */
    public abstract Object mo10850a(Bundle bundle, String str);

    /* renamed from: b */
    public abstract String mo10851b();

    /* renamed from: c */
    public boolean m10852c() {
        return this.f8249a;
    }

    /* renamed from: d */
    public final Object m10853d(Bundle bundle, String key, String value) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Object objMo10899j = mo10899j(value);
        mo10857h(bundle, key, objMo10899j);
        return objMo10899j;
    }

    /* renamed from: e */
    public final Object m10854e(Bundle bundle, String key, String str, Object obj) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(key, "key");
        if (!bundle.containsKey(key)) {
            throw new IllegalArgumentException("There is no previous value in this bundle.");
        }
        if (str == null) {
            return obj;
        }
        Object objMo10856g = mo10856g(str, obj);
        mo10857h(bundle, key, objMo10856g);
        return objMo10856g;
    }

    /* renamed from: f */
    public abstract Object mo10899j(String str);

    /* renamed from: g */
    public Object mo10856g(String value, Object obj) {
        Intrinsics.checkNotNullParameter(value, "value");
        return mo10899j(value);
    }

    /* renamed from: h */
    public abstract void mo10857h(Bundle bundle, String str, Object obj);

    public String toString() {
        return mo10851b();
    }

    /* renamed from: androidx.navigation.q$q */
    public static class q extends AbstractC2262q {

        /* renamed from: o */
        public final Class f8255o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(Class type) {
            super(true);
            Intrinsics.checkNotNullParameter(type, "type");
            if (!Serializable.class.isAssignableFrom(type)) {
                throw new IllegalArgumentException((type + " does not implement Serializable.").toString());
            }
            if (!type.isEnum()) {
                this.f8255o = type;
                return;
            }
            throw new IllegalArgumentException((type + " is an Enum. You should use EnumType instead.").toString());
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: b */
        public String mo10851b() {
            String name = this.f8255o.getName();
            Intrinsics.checkNotNullExpressionValue(name, "type.name");
            return name;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof q) {
                return Intrinsics.areEqual(this.f8255o, ((q) obj).f8255o);
            }
            return false;
        }

        public int hashCode() {
            return this.f8255o.hashCode();
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Serializable mo10850a(Bundle bundle, String key) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(key, "key");
            return (Serializable) bundle.get(key);
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: j */
        public Serializable mo10899j(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            throw new UnsupportedOperationException("Serializables don't support default values.");
        }

        @Override // androidx.navigation.AbstractC2262q
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public void mo10857h(Bundle bundle, String key, Serializable value) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            this.f8255o.cast(value);
            bundle.putSerializable(key, value);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(boolean z11, Class type) {
            super(z11);
            Intrinsics.checkNotNullParameter(type, "type");
            if (Serializable.class.isAssignableFrom(type)) {
                this.f8255o = type;
                return;
            }
            throw new IllegalArgumentException((type + " does not implement Serializable.").toString());
        }
    }
}
