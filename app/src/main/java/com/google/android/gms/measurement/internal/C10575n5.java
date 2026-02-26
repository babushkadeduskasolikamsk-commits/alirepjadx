package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import d00.AbstractC13910m;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.n5 */
/* loaded from: classes5.dex */
public final class C10575n5 {

    /* renamed from: b */
    public static final AtomicReference f31953b = new AtomicReference();

    /* renamed from: c */
    public static final AtomicReference f31954c = new AtomicReference();

    /* renamed from: d */
    public static final AtomicReference f31955d = new AtomicReference();

    /* renamed from: a */
    public final InterfaceC10559m5 f31956a;

    public C10575n5(InterfaceC10559m5 interfaceC10559m5) {
        this.f31956a = interfaceC10559m5;
    }

    /* renamed from: g */
    public static final String m37260g(String str, String[] strArr, String[] strArr2, AtomicReference atomicReference) {
        String str2;
        AbstractC13910m.m49335l(strArr);
        AbstractC13910m.m49335l(strArr2);
        AbstractC13910m.m49335l(atomicReference);
        AbstractC13910m.m49324a(strArr.length == strArr2.length);
        for (int i11 = 0; i11 < strArr.length; i11++) {
            if (Objects.equals(str, strArr[i11])) {
                synchronized (atomicReference) {
                    try {
                        String[] strArr3 = (String[]) atomicReference.get();
                        if (strArr3 == null) {
                            strArr3 = new String[strArr2.length];
                            atomicReference.set(strArr3);
                        }
                        str2 = strArr3[i11];
                        if (str2 == null) {
                            str2 = strArr2[i11] + "(" + strArr[i11] + ")";
                            strArr3[i11] = str2;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return str2;
            }
        }
        return str;
    }

    /* renamed from: a */
    public final String m37261a(String str) {
        if (str == null) {
            return null;
        }
        return !this.f31956a.zza() ? str : m37260g(str, AbstractC10562m8.f31933c, AbstractC10562m8.f31931a, f31953b);
    }

    /* renamed from: b */
    public final String m37262b(String str) {
        if (str == null) {
            return null;
        }
        return !this.f31956a.zza() ? str : m37260g(str, AbstractC10578n8.f31963b, AbstractC10578n8.f31962a, f31954c);
    }

    /* renamed from: c */
    public final String m37263c(String str) {
        if (str == null) {
            return null;
        }
        if (!this.f31956a.zza()) {
            return str;
        }
        if (!str.startsWith("_exp_")) {
            return m37260g(str, AbstractC10594o8.f32015b, AbstractC10594o8.f32014a, f31955d);
        }
        return "experiment_id(" + str + ")";
    }

    /* renamed from: d */
    public final String m37264d(zzbg zzbgVar) {
        InterfaceC10559m5 interfaceC10559m5 = this.f31956a;
        if (!interfaceC10559m5.zza()) {
            return zzbgVar.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("origin=");
        sb2.append(zzbgVar.f32554c);
        sb2.append(",name=");
        sb2.append(m37261a(zzbgVar.f32552a));
        sb2.append(",params=");
        zzbe zzbeVar = zzbgVar.f32553b;
        sb2.append(zzbeVar == null ? null : !interfaceC10559m5.zza() ? zzbeVar.toString() : m37265e(zzbeVar.m37704Q0()));
        return sb2.toString();
    }

    /* renamed from: e */
    public final String m37265e(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        if (!this.f31956a.zza()) {
            return bundle.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Bundle[{");
        for (String str : bundle.keySet()) {
            if (sb2.length() != 8) {
                sb2.append(AVFSCacheConstants.COMMA_SEP);
            }
            sb2.append(m37262b(str));
            sb2.append("=");
            Object obj = bundle.get(str);
            sb2.append(obj instanceof Bundle ? m37266f(new Object[]{obj}) : obj instanceof Object[] ? m37266f((Object[]) obj) : obj instanceof ArrayList ? m37266f(((ArrayList) obj).toArray()) : String.valueOf(obj));
        }
        sb2.append("}]");
        return sb2.toString();
    }

    /* renamed from: f */
    public final String m37266f(Object[] objArr) {
        if (objArr == null) {
            return "[]";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[");
        for (Object obj : objArr) {
            String strM37265e = obj instanceof Bundle ? m37265e((Bundle) obj) : String.valueOf(obj);
            if (strM37265e != null) {
                if (sb2.length() != 1) {
                    sb2.append(AVFSCacheConstants.COMMA_SEP);
                }
                sb2.append(strM37265e);
            }
        }
        sb2.append("]");
        return sb2.toString();
    }
}
