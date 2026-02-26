package com.alibaba.snsauth.user.p064vk;

import cc.AbstractC3653f;
import com.alibaba.snsauth.user.p064vk.C4511a;
import com.alibaba.snsauth.user.p064vk.VkUserPlugin;
import com.alibaba.snsauth.user.p064vk.bean.VkUserInfo;
import com.p130vk.api.sdk.C13333o;
import com.p130vk.api.sdk.InterfaceC13328j;
import com.p130vk.api.sdk.VKApiManager;
import com.p130vk.api.sdk.exceptions.VKApiIllegalResponseException;
import com.p130vk.api.sdk.internal.AbstractC13325a;
import com.p130vk.dto.common.p132id.UserId;
import d60.C13971a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alibaba.snsauth.user.vk.a */
/* loaded from: classes4.dex */
public final class C4511a extends AbstractC13325a {

    /* renamed from: b */
    public static final a f16308b = new a(null);

    /* renamed from: a */
    public final C13971a f16309a;

    /* renamed from: com.alibaba.snsauth.user.vk.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C4511a(C13971a vkAccessToken) {
        Intrinsics.checkNotNullParameter(vkAccessToken, "vkAccessToken");
        this.f16309a = vkAccessToken;
    }

    /* renamed from: f */
    public static final VkUserInfo m18922f(C4511a c4511a, String str, JSONObject it) throws JSONException, VKApiIllegalResponseException {
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            JSONArray jSONArray = it.getJSONArray("response");
            Intrinsics.checkNotNullExpressionValue(jSONArray, "getJSONArray(...)");
            if (jSONArray.length() <= 0) {
                return null;
            }
            Object obj = jSONArray.get(0);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
            JSONObject jSONObject = (JSONObject) obj;
            String strOptString = jSONObject.optString("id");
            String strOptString2 = jSONObject.optString("first_name");
            int iOptInt = jSONObject.optInt("sex", 0);
            String strOptString3 = jSONObject.optString("last_name");
            String strOptString4 = jSONObject.optString("country");
            String strOptString5 = jSONObject.optString("photo_200");
            String str2 = strOptString2 + " " + strOptString3;
            VkUserInfo vkUserInfo = new VkUserInfo();
            vkUserInfo.from = "vk";
            vkUserInfo.accessToken = c4511a.f16309a.m49475b();
            vkUserInfo.email = str;
            vkUserInfo.userId = strOptString;
            vkUserInfo.firstName = strOptString2;
            vkUserInfo.lastName = strOptString3;
            vkUserInfo.gender = iOptInt != 1 ? iOptInt != 2 ? "" : "M" : "F";
            vkUserInfo.name = str2;
            vkUserInfo.locale = strOptString4;
            vkUserInfo.link = strOptString5;
            VkUserPlugin.Companion companion = VkUserPlugin.INSTANCE;
            AbstractC3653f.m15846b(companion.m18914a(), "getUserInfo success origin Vk UserInfo: " + jSONObject);
            AbstractC3653f.m15846b(companion.m18914a(), "getUserInfo success transform UserInfo: " + vkUserInfo);
            return vkUserInfo;
        } catch (JSONException e11) {
            throw new VKApiIllegalResponseException(e11);
        }
    }

    @Override // com.p130vk.api.sdk.internal.AbstractC13325a
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public VkUserInfo mo18923c(VKApiManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        UserId userIdM49478e = this.f16309a.m49478e();
        final String strM49476c = this.f16309a.m49476c();
        if (strM49476c == null) {
            strM49476c = "";
        }
        AbstractC3653f.m15846b(VkUserPlugin.INSTANCE.m18914a(), "getUserInfo accessToken: email: " + strM49476c + " userId: " + userIdM49478e);
        return (VkUserInfo) manager.m47498d(new C13333o.a().m47597o("users.get").m47584b("fields", "id,first_name,last_name,email,sex,country,photo_200").m47598p(1).m47600r(manager.m47500f().m47488u()).m47586d(), new InterfaceC13328j() { // from class: dc.a
            @Override // com.p130vk.api.sdk.InterfaceC13328j
            /* renamed from: a */
            public final Object mo47554a(JSONObject jSONObject) {
                return C4511a.m18922f(this.f41514a, strM49476c, jSONObject);
            }
        });
    }
}
