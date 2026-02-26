package io.appmetrica.analytics.impl;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.adjust.sdk.Constants;
import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.util.HashSet;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.ng */
/* loaded from: classes6.dex */
public final class C16459ng extends AbstractC16534qg {
    public C16459ng(C16348j5 c16348j5) {
        super(c16348j5);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC16534qg
    /* renamed from: a */
    public final boolean mo53706a(@NonNull C15954T5 c15954t5) {
        String value = c15954t5.getValue();
        if (TextUtils.isEmpty(value)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            if (!"open".equals(jSONObject.optString("type"))) {
                return false;
            }
            C16741yn c16741yn = this.f48404a.f47973v;
            synchronized (c16741yn) {
                c16741yn.m55602c(c16741yn.m55599b() + 1);
            }
            if (!m55168a(jSONObject.optString("link"))) {
                return false;
            }
            c15954t5.f46880n = Boolean.TRUE;
            m55169b();
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: b */
    public final void m55169b() {
        C16741yn c16741yn = this.f48404a.f47973v;
        synchronized (c16741yn) {
            c16741yn.m55596a(c16741yn.m55595a() + 1);
        }
        this.f48404a.m55013z();
        C15693I8 c15693i8 = this.f48404a.f47964m;
        if (c15693i8.f46237c == null) {
            c15693i8.m53882a();
        }
        C15742K8 c15742k8 = c15693i8.f46237c;
        c15742k8.getClass();
        c15742k8.f46387b = new HashSet();
        c15742k8.f46389d = 0;
        C15742K8 c15742k82 = c15693i8.f46237c;
        c15742k82.f46386a = true;
        C15814N8 c15814n8 = c15693i8.f46236b;
        IBinaryDataHelper iBinaryDataHelper = c15814n8.f46580c;
        C15790M8 c15790m8 = c15814n8.f46579b;
        c15814n8.f46578a.getClass();
        C16527q9 c16527q9M53985a = C15766L8.m53985a(c15742k82);
        c15790m8.getClass();
        iBinaryDataHelper.insert("event_hashes", MessageNano.toByteArray(c16527q9M53985a));
    }

    /* renamed from: a */
    public final boolean m55168a(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                String queryParameter = Uri.parse(str).getQueryParameter(Constants.REFERRER);
                if (!TextUtils.isEmpty(queryParameter)) {
                    C16595t2 c16595t2 = this.f48404a.m55007t().f48441z;
                    for (String str2 : queryParameter.split("&")) {
                        int iIndexOf = str2.indexOf("=");
                        if (iIndexOf >= 0 && m55167a(Uri.decode(str2.substring(0, iIndexOf)), Uri.decode(str2.substring(iIndexOf + 1)), c16595t2)) {
                            return true;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m55167a(String str, String str2, C16595t2 c16595t2) {
        Object obj;
        if ("reattribution".equals(str) && "1".equals(str2)) {
            return true;
        }
        if (c16595t2 == null) {
            return false;
        }
        for (Pair pair : c16595t2.f48605a) {
            if (AbstractC16391kn.m55073a(pair.first, str) && ((obj = pair.second) == null || ((C16570s2) obj).f48519a.equals(str2))) {
                return true;
            }
        }
        return false;
    }
}
