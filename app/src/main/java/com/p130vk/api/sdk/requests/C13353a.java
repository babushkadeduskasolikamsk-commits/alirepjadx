package com.p130vk.api.sdk.requests;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: com.vk.api.sdk.requests.a */
/* loaded from: classes5.dex */
public class C13353a extends AbstractC13354b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13353a(String method) {
        super(method, null, 2, null);
        Intrinsics.checkNotNullParameter(method, "method");
    }

    @Override // com.p130vk.api.sdk.InterfaceC13328j
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public Boolean mo47554a(JSONObject responseJson) {
        Intrinsics.checkNotNullParameter(responseJson, "responseJson");
        return Boolean.TRUE;
    }
}
