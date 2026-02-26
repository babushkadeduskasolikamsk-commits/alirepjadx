package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.adjust.sdk.Constants;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.networktasks.internal.NetworkResponseHandler;
import io.appmetrica.analytics.networktasks.internal.ResponseDataHolder;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import org.android.agoo.common.AgooConstants;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.al */
/* loaded from: classes6.dex */
public final class C16138al implements NetworkResponseHandler {

    /* renamed from: a */
    public final C16314hl f47340a;

    /* renamed from: b */
    public final C16646v3 f47341b;

    public C16138al() {
        this(new C16314hl(), new C16646v3());
    }

    @Override // io.appmetrica.analytics.networktasks.internal.NetworkResponseHandler
    @Nullable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16439ml handle(@NonNull ResponseDataHolder responseDataHolder) {
        String strOptString;
        String strOptString2;
        if (200 == responseDataHolder.getResponseCode()) {
            byte[] responseData = responseDataHolder.getResponseData();
            Map<String, List<String>> responseHeaders = responseDataHolder.getResponseHeaders();
            List list = responseHeaders != null ? (List) CollectionUtils.getFromMapIgnoreCase(responseHeaders, "Content-Encoding") : null;
            if (!AbstractC16391kn.m55074a((Collection) list) && AgooConstants.MESSAGE_ENCRYPTED.equals(list.get(0))) {
                responseData = this.f47341b.m55486a(responseDataHolder.getResponseData());
            }
            if (responseData != null) {
                C16314hl c16314hl = this.f47340a;
                c16314hl.getClass();
                C16439ml c16439ml = new C16439ml();
                try {
                    c16314hl.f47850i.getClass();
                    C16031Wa c16031Wa = new C16031Wa(new String(responseData, Constants.ENCODING));
                    JSONObject jSONObjectOptJSONObject = c16031Wa.optJSONObject("device_id");
                    if (jSONObjectOptJSONObject != null) {
                        strOptString = jSONObjectOptJSONObject.optString("hash");
                        strOptString2 = jSONObjectOptJSONObject.optString("value");
                    } else {
                        strOptString = "";
                        strOptString2 = "";
                    }
                    c16439ml.f48174h = strOptString2;
                    c16439ml.f48175i = strOptString;
                    c16314hl.m54936a(c16439ml, c16031Wa);
                    c16439ml.f48167a = 2;
                } catch (Throwable unused) {
                    c16439ml = new C16439ml();
                    c16439ml.f48167a = 1;
                }
                if (2 == c16439ml.f48167a) {
                    return c16439ml;
                }
            }
        }
        return null;
    }

    public C16138al(C16314hl c16314hl, C16646v3 c16646v3) {
        this.f47340a = c16314hl;
        this.f47341b = c16646v3;
    }
}
