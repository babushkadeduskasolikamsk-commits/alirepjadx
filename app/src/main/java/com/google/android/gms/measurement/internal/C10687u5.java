package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import android.util.Log;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import d00.AbstractC13910m;

/* renamed from: com.google.android.gms.measurement.internal.u5 */
/* loaded from: classes5.dex */
public final class C10687u5 extends AbstractC10498i8 {

    /* renamed from: c */
    public char f32192c;

    /* renamed from: d */
    public long f32193d;

    /* renamed from: e */
    public String f32194e;

    /* renamed from: f */
    public final C10655s5 f32195f;

    /* renamed from: g */
    public final C10655s5 f32196g;

    /* renamed from: h */
    public final C10655s5 f32197h;

    /* renamed from: i */
    public final C10655s5 f32198i;

    /* renamed from: j */
    public final C10655s5 f32199j;

    /* renamed from: k */
    public final C10655s5 f32200k;

    /* renamed from: l */
    public final C10655s5 f32201l;

    /* renamed from: m */
    public final C10655s5 f32202m;

    /* renamed from: n */
    public final C10655s5 f32203n;

    public C10687u5(C10433e7 c10433e7) {
        super(c10433e7);
        this.f32192c = (char) 0;
        this.f32193d = -1L;
        this.f32195f = new C10655s5(this, 6, false, false);
        this.f32196g = new C10655s5(this, 6, true, false);
        this.f32197h = new C10655s5(this, 6, false, true);
        this.f32198i = new C10655s5(this, 5, false, false);
        this.f32199j = new C10655s5(this, 5, true, false);
        this.f32200k = new C10655s5(this, 5, false, true);
        this.f32201l = new C10655s5(this, 4, false, false);
        this.f32202m = new C10655s5(this, 3, false, false);
        this.f32203n = new C10655s5(this, 2, false, false);
    }

    /* renamed from: A */
    public static String m37572A(boolean z11, String str, Object obj, Object obj2, Object obj3) {
        String strM37573B = m37573B(z11, obj);
        String strM37573B2 = m37573B(z11, obj2);
        String strM37573B3 = m37573B(z11, obj3);
        StringBuilder sb2 = new StringBuilder();
        String str2 = "";
        if (str == null) {
            str = "";
        }
        if (!TextUtils.isEmpty(str)) {
            sb2.append(str);
            str2 = ": ";
        }
        boolean zIsEmpty = TextUtils.isEmpty(strM37573B);
        String str3 = AVFSCacheConstants.COMMA_SEP;
        if (!zIsEmpty) {
            sb2.append(str2);
            sb2.append(strM37573B);
            str2 = AVFSCacheConstants.COMMA_SEP;
        }
        if (TextUtils.isEmpty(strM37573B2)) {
            str3 = str2;
        } else {
            sb2.append(str2);
            sb2.append(strM37573B2);
        }
        if (!TextUtils.isEmpty(strM37573B3)) {
            sb2.append(str3);
            sb2.append(strM37573B3);
        }
        return sb2.toString();
    }

    /* renamed from: B */
    public static String m37573B(boolean z11, Object obj) {
        String className;
        if (obj == null) {
            return "";
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).intValue());
        }
        int i11 = 0;
        if (obj instanceof Long) {
            if (!z11) {
                return obj.toString();
            }
            Long l11 = (Long) obj;
            if (Math.abs(l11.longValue()) < 100) {
                return obj.toString();
            }
            char cCharAt = obj.toString().charAt(0);
            String strValueOf = String.valueOf(Math.abs(l11.longValue()));
            long jRound = Math.round(Math.pow(10.0d, strValueOf.length() - 1));
            long jRound2 = Math.round(Math.pow(10.0d, strValueOf.length()) - 1.0d);
            int length = String.valueOf(jRound).length();
            String str = cCharAt == '-' ? "-" : "";
            StringBuilder sb2 = new StringBuilder(str.length() + length + 3 + str.length() + String.valueOf(jRound2).length());
            sb2.append(str);
            sb2.append(jRound);
            sb2.append("...");
            sb2.append(str);
            sb2.append(jRound2);
            return sb2.toString();
        }
        if (obj instanceof Boolean) {
            return obj.toString();
        }
        if (!(obj instanceof Throwable)) {
            return obj instanceof C10671t5 ? ((C10671t5) obj).m37566a() : z11 ? "-" : obj.toString();
        }
        Throwable th2 = (Throwable) obj;
        StringBuilder sb3 = new StringBuilder(z11 ? th2.getClass().getName() : th2.toString());
        String strM37574C = m37574C(C10433e7.class.getCanonicalName());
        StackTraceElement[] stackTrace = th2.getStackTrace();
        int length2 = stackTrace.length;
        while (true) {
            if (i11 >= length2) {
                break;
            }
            StackTraceElement stackTraceElement = stackTrace[i11];
            if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null && m37574C(className).equals(strM37574C)) {
                sb3.append(": ");
                sb3.append(stackTraceElement);
                break;
            }
            i11++;
        }
        return sb3.toString();
    }

    /* renamed from: C */
    public static String m37574C(String str) {
        int iLastIndexOf;
        return (TextUtils.isEmpty(str) || (iLastIndexOf = str.lastIndexOf(46)) == -1) ? "" : str.substring(0, iLastIndexOf);
    }

    /* renamed from: x */
    public static Object m37575x(String str) {
        if (str == null) {
            return null;
        }
        return new C10671t5(str);
    }

    /* renamed from: D */
    public final /* synthetic */ char m37576D() {
        return this.f32192c;
    }

    /* renamed from: E */
    public final /* synthetic */ void m37577E(char c11) {
        this.f32192c = c11;
    }

    /* renamed from: F */
    public final /* synthetic */ long m37578F() {
        return this.f32193d;
    }

    /* renamed from: G */
    public final /* synthetic */ void m37579G(long j11) {
        this.f32193d = 130000L;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC10498i8
    /* renamed from: i */
    public final boolean mo36699i() {
        return false;
    }

    /* renamed from: o */
    public final C10655s5 m37580o() {
        return this.f32195f;
    }

    /* renamed from: p */
    public final C10655s5 m37581p() {
        return this.f32196g;
    }

    /* renamed from: q */
    public final C10655s5 m37582q() {
        return this.f32197h;
    }

    /* renamed from: r */
    public final C10655s5 m37583r() {
        return this.f32198i;
    }

    /* renamed from: s */
    public final C10655s5 m37584s() {
        return this.f32199j;
    }

    /* renamed from: t */
    public final C10655s5 m37585t() {
        return this.f32200k;
    }

    /* renamed from: u */
    public final C10655s5 m37586u() {
        return this.f32201l;
    }

    /* renamed from: v */
    public final C10655s5 m37587v() {
        return this.f32202m;
    }

    /* renamed from: w */
    public final C10655s5 m37588w() {
        return this.f32203n;
    }

    /* renamed from: y */
    public final void m37589y(int i11, boolean z11, boolean z12, String str, Object obj, Object obj2, Object obj3) {
        if (!z11 && Log.isLoggable(m37590z(), i11)) {
            Log.println(i11, m37590z(), m37572A(false, str, obj, obj2, obj3));
        }
        if (z12 || i11 < 5) {
            return;
        }
        AbstractC13910m.m49335l(str);
        C10369a7 c10369a7M36872A = this.f31753a.m36872A();
        if (c10369a7M36872A == null) {
            Log.println(6, m37590z(), "Scheduler not set. Not logging error/warn");
        } else if (c10369a7M36872A.m37091k()) {
            c10369a7M36872A.m36705t(new RunnableC10639r5(this, i11 >= 9 ? 8 : i11, str, obj, obj2, obj3));
        } else {
            Log.println(6, m37590z(), "Scheduler not initialized. Not logging error/warn");
        }
    }

    /* renamed from: z */
    public final String m37590z() {
        String str;
        synchronized (this) {
            try {
                if (this.f32194e == null) {
                    this.f32194e = this.f31753a.m36904w().m37160u();
                }
                AbstractC13910m.m49335l(this.f32194e);
                str = this.f32194e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return str;
    }
}
