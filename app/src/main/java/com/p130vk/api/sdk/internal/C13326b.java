package com.p130vk.api.sdk.internal;

import android.os.Bundle;
import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.p130vk.api.sdk.exceptions.VKApiException;
import com.p130vk.api.sdk.exceptions.VKApiExecutionException;
import com.p130vk.api.sdk.exceptions.VKApiIllegalResponseException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.vk.api.sdk.internal.b */
/* loaded from: classes5.dex */
public final class C13326b {

    /* renamed from: a */
    public static final C13326b f39679a = new C13326b();

    /* renamed from: g */
    public static /* synthetic */ VKApiException m47545g(C13326b c13326b, JSONObject jSONObject, String str, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        if ((i11 & 4) != 0) {
            str2 = null;
        }
        return c13326b.m47551f(jSONObject, str, str2);
    }

    /* renamed from: a */
    public final Set m47546a(JSONObject jSONObject) throws JSONException {
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("execute_errors");
        int length = jSONArray.length();
        for (int i11 = 0; i11 < length; i11++) {
            hashSet.add(Integer.valueOf(jSONArray.getJSONObject(i11).getInt("error_code")));
        }
        return hashSet;
    }

    /* renamed from: b */
    public final boolean m47547b(JSONObject response, int[] iArr) throws JSONException {
        Intrinsics.checkNotNullParameter(response, "response");
        if (!response.has("execute_errors")) {
            return false;
        }
        if (iArr == null) {
            return true;
        }
        Set setM47546a = m47546a(response);
        int length = iArr.length;
        int i11 = 0;
        while (i11 < length) {
            int i12 = iArr[i11];
            i11++;
            setM47546a.remove(Integer.valueOf(i12));
        }
        return !setM47546a.isEmpty();
    }

    /* renamed from: c */
    public final boolean m47548c(JSONObject response) {
        Intrinsics.checkNotNullParameter(response, "response");
        return response.has("error");
    }

    /* renamed from: d */
    public final VKApiException m47549d(JSONArray jSONArray, String str, int[] iArr) throws JSONException {
        try {
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            int i11 = 0;
            while (i11 < length) {
                int i12 = i11 + 1;
                JSONObject jSONObject = jSONArray.getJSONObject(i11);
                Intrinsics.checkNotNullExpressionValue(jSONObject, "errorsJson.getJSONObject(i)");
                VKApiException vKApiExceptionM47545g = m47545g(this, jSONObject, null, null, 6, null);
                if (!(vKApiExceptionM47545g instanceof VKApiExecutionException)) {
                    return vKApiExceptionM47545g;
                }
                int code = ((VKApiExecutionException) vKApiExceptionM47545g).getCode();
                if (code == 1 || code == 14 || code == 17 || code == 4 || code == 5 || code == 6 || code == 9 || code == 10 || code == 24 || code == 25) {
                    return vKApiExceptionM47545g;
                }
                if (iArr == null || !ArraysKt.contains(iArr, ((VKApiExecutionException) vKApiExceptionM47545g).getCode())) {
                    arrayList.add(vKApiExceptionM47545g);
                }
                i11 = i12;
            }
            return new VKApiExecutionException(Integer.MIN_VALUE, str, false, "", null, arrayList, null, null, 0, 448, null);
        } catch (JSONException e11) {
            return new VKApiIllegalResponseException(e11);
        }
    }

    /* renamed from: e */
    public final VKApiException m47550e(JSONObject response, String method, int[] iArr) throws JSONException {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(method, "method");
        JSONArray jSONArray = response.getJSONArray("execute_errors");
        Intrinsics.checkNotNullExpressionValue(jSONArray, "response.getJSONArray(VK…des.PARAM_EXECUTE_ERRORS)");
        return m47549d(jSONArray, method, iArr);
    }

    /* renamed from: f */
    public final VKApiException m47551f(JSONObject errorJson, String str, String str2) {
        Intrinsics.checkNotNullParameter(errorJson, "errorJson");
        try {
            int iOptInt = errorJson.optInt("error_code");
            Bundle bundle = null;
            if (iOptInt == 5) {
                JSONObject jSONObjectOptJSONObject = errorJson.optJSONObject("ban_info");
                if (jSONObjectOptJSONObject != null) {
                    bundle = new Bundle();
                    bundle.putString("user_ban_info", jSONObjectOptJSONObject.toString());
                }
            } else if (iOptInt == 14) {
                bundle = new Bundle();
                bundle.putString("captcha_sid", errorJson.getString("captcha_sid"));
                bundle.putString("captcha_img", errorJson.getString("captcha_img"));
            } else if (iOptInt == 17) {
                bundle = new Bundle();
                bundle.putString("validation_url", errorJson.getString("redirect_uri"));
            } else if (iOptInt == 24) {
                bundle = new Bundle();
                bundle.putString("confirmation_text", errorJson.getString("confirmation_text"));
            } else if (iOptInt == 3609) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("extend_hash", errorJson.optString("extend_hash", null));
                bundle = bundle2;
            }
            if (str2 != null) {
                if (bundle == null) {
                    bundle = new Bundle(1);
                }
                bundle.putString(InsAccessToken.ACCESS_TOKEN, str2);
            }
            return VKApiExecutionException.INSTANCE.m47538a(errorJson, str, bundle);
        } catch (Exception e11) {
            String string = errorJson.toString();
            Intrinsics.checkNotNullExpressionValue(string, "errorJson.toString()");
            return new VKApiIllegalResponseException(string, e11);
        }
    }
}
