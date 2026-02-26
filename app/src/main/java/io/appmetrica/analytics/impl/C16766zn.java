package io.appmetrica.analytics.impl;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.zn */
/* loaded from: classes6.dex */
public final class C16766zn {

    /* renamed from: a */
    public final InterfaceC15558Cn f48939a;

    /* renamed from: b */
    public final InterfaceC15558Cn f48940b;

    /* renamed from: c */
    public final InterfaceC15508An f48941c;

    /* renamed from: d */
    public JSONObject f48942d;

    public C16766zn(InterfaceC15558Cn interfaceC15558Cn, C16006V9 c16006v9, InterfaceC15508An interfaceC15508An) {
        this.f48939a = interfaceC15558Cn;
        this.f48940b = c16006v9;
        this.f48941c = interfaceC15508An;
    }

    /* renamed from: a */
    public final synchronized JSONObject m55623a() {
        JSONObject jSONObject;
        try {
            if (this.f48942d == null) {
                JSONObject jSONObjectMo53654a = this.f48941c.mo53654a(m55622a(this.f48939a), m55622a(this.f48940b));
                this.f48942d = jSONObjectMo53654a;
                m55624a(jSONObjectMo53654a);
            }
            jSONObject = this.f48942d;
            if (jSONObject == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fileContents");
                jSONObject = null;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return jSONObject;
    }

    /* renamed from: a */
    public static JSONObject m55622a(InterfaceC15558Cn interfaceC15558Cn) {
        try {
            String strMo53723a = interfaceC15558Cn.mo53723a();
            return strMo53723a != null ? new JSONObject(strMo53723a) : new JSONObject();
        } catch (Throwable unused) {
            return new JSONObject();
        }
    }

    /* renamed from: a */
    public final synchronized void m55624a(JSONObject jSONObject) {
        String string = jSONObject.toString();
        try {
            this.f48939a.mo53724a(string);
        } catch (Throwable unused) {
        }
        try {
            this.f48940b.mo53724a(string);
        } catch (Throwable unused2) {
        }
    }
}
