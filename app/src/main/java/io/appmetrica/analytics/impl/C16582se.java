package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.se */
/* loaded from: classes6.dex */
public final class C16582se extends AbstractC16156bd implements InterfaceC15558Cn {

    /* renamed from: d */
    public static final long f48559d = 0;

    /* renamed from: e */
    public static final int f48560e = -1;

    /* renamed from: f */
    public static final String f48561f = "";

    /* renamed from: g */
    public static final String f48562g = "";

    /* renamed from: h */
    public static final C16632ue f48563h = new C16632ue("PERMISSIONS_CHECK_TIME", null);

    /* renamed from: i */
    public static final C16632ue f48564i = new C16632ue("PROFILE_ID", null);

    /* renamed from: j */
    public static final C16632ue f48565j = new C16632ue("APP_ENVIRONMENT", null);

    /* renamed from: k */
    public static final C16632ue f48566k = new C16632ue("APP_ENVIRONMENT_REVISION", null);

    /* renamed from: l */
    public static final C16632ue f48567l = new C16632ue("LAST_APP_VERSION_WITH_FEATURES", null);

    /* renamed from: m */
    public static final C16632ue f48568m = new C16632ue("APPLICATION_FEATURES", null);

    /* renamed from: n */
    public static final C16632ue f48569n = new C16632ue("CERTIFICATES_SHA1_FINGERPRINTS", null);

    /* renamed from: o */
    public static final C16632ue f48570o = new C16632ue("VITAL_DATA", null);

    /* renamed from: p */
    public static final C16632ue f48571p = new C16632ue("SENT_EXTERNAL_ATTRIBUTIONS", null);

    /* renamed from: q */
    public static final String f48572q = "SESSION_";

    public C16582se(InterfaceC15495Aa interfaceC15495Aa) {
        super(interfaceC15495Aa);
    }

    /* renamed from: a */
    public final C16582se m55378a(C16193d0 c16193d0) {
        synchronized (this) {
            m55439b(f48565j.f48697b, c16193d0.f47497a);
            m55438b(f48566k.f48697b, c16193d0.f47498b);
        }
        return this;
    }

    @Override // io.appmetrica.analytics.impl.AbstractC16607te
    @NonNull
    /* renamed from: c */
    public final Set<String> mo55381c() {
        return this.f48618a.mo53636a();
    }

    /* renamed from: d */
    public final C16193d0 m55382d() {
        C16193d0 c16193d0;
        synchronized (this) {
            c16193d0 = new C16193d0(this.f48618a.getString(f48565j.f48697b, "{}"), this.f48618a.getLong(f48566k.f48697b, 0L));
        }
        return c16193d0;
    }

    /* renamed from: e */
    public final String m55384e() {
        return this.f48618a.getString(f48568m.f48697b, "");
    }

    @NonNull
    /* renamed from: f */
    public final List<String> m55385f() {
        String str = f48569n.f48697b;
        List list = Collections.EMPTY_LIST;
        String[] strArr = list == null ? null : (String[]) list.toArray(new String[list.size()]);
        String string = this.f48618a.getString(str, null);
        if (!TextUtils.isEmpty(string)) {
            try {
                JSONArray jSONArray = new JSONArray(string);
                strArr = new String[jSONArray.length()];
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    strArr[i11] = jSONArray.optString(i11);
                }
            } catch (Throwable unused) {
            }
        }
        if (strArr == null) {
            return null;
        }
        return Arrays.asList(strArr);
    }

    /* renamed from: g */
    public final int m55386g() {
        return this.f48618a.getInt(f48567l.f48697b, -1);
    }

    /* renamed from: h */
    public final long m55387h() {
        return this.f48618a.getLong(f48563h.f48697b, 0L);
    }

    /* renamed from: i */
    public final C16582se m55389i(String str) {
        return (C16582se) m55439b(f48568m.f48697b, str);
    }

    /* renamed from: j */
    public final C16582se m55391j(@Nullable String str) {
        return (C16582se) m55439b(f48564i.f48697b, str);
    }

    /* renamed from: h */
    public final String m55388h(String str) {
        return this.f48618a.getString(new C16632ue(f48572q, str).f48697b, "");
    }

    @Nullable
    /* renamed from: i */
    public final String m55390i() {
        return this.f48618a.getString(f48564i.f48697b, null);
    }

    @NonNull
    /* renamed from: j */
    public final Map<Integer, String> m55392j() {
        HashMap map = new HashMap();
        try {
            String string = this.f48618a.getString(f48571p.f48697b, null);
            if (string != null) {
                JSONObject jSONObject = new JSONObject(string);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(Integer.valueOf(Integer.parseInt(next)), jSONObject.getString(next));
                }
            }
        } catch (Throwable unused) {
        }
        return map;
    }

    /* renamed from: e */
    public final C16582se m55383e(String str, String str2) {
        return (C16582se) m55439b(new C16632ue(f48572q, str).f48697b, str2);
    }

    /* renamed from: a */
    public final C16582se m55377a(long j11) {
        return (C16582se) m55438b(f48563h.f48697b, j11);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC16156bd
    @NonNull
    /* renamed from: f */
    public final String mo54637f(@NonNull String str) {
        return new C16632ue(str, null).f48697b;
    }

    /* renamed from: a */
    public final C16582se m55376a(int i11) {
        return (C16582se) m55437b(f48567l.f48697b, i11);
    }

    /* renamed from: a */
    public final C16582se m55379a(List<String> list) {
        return (C16582se) m55433a(f48569n.f48697b, list);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15558Cn
    @Nullable
    /* renamed from: a */
    public final String mo53723a() {
        return this.f48618a.getString(f48570o.f48697b, null);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15558Cn
    /* renamed from: a */
    public final void mo53724a(@NonNull String str) {
        m55439b(f48570o.f48697b, str);
    }

    /* renamed from: a */
    public final void m55380a(@NonNull Map<Integer, String> map) {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            try {
                jSONObject.put(entry.getKey().toString(), entry.getValue());
            } catch (Throwable unused) {
            }
        }
        m55439b(f48571p.f48697b, jSONObject.toString());
    }
}
