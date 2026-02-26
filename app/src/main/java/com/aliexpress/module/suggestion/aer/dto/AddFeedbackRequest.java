package com.aliexpress.module.suggestion.aer.dto;

import ad.InterfaceC0180a;
import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import com.taobao.accs.common.Constants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.android.agoo.common.AgooConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p185ed.InterfaceC14221a;

@Metadata(m57990d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0011\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001b\u001a\u00020\u001a8\u0016X\u0096D¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010 \u001a\u00020\u001f8\u0016X\u0096D¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010$\u001a\u00020\u001a8\u0016X\u0096D¢\u0006\f\n\u0004\b$\u0010\u001c\u001a\u0004\b%\u0010\u001eR&\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0&8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006+"}, m57991d2 = {"Lcom/aliexpress/module/suggestion/aer/dto/AddFeedbackRequest;", "Lad/a;", "Lcom/aliexpress/module/suggestion/aer/dto/AddFeedbackRequestBody;", AgooConstants.MESSAGE_BODY, "Led/a;", "callback", "<init>", "(Lcom/aliexpress/module/suggestion/aer/dto/AddFeedbackRequestBody;Led/a;)V", "Lcom/aliexpress/module/suggestion/aer/dto/AddFeedbackRequestBody;", "getBody", "()Lcom/aliexpress/module/suggestion/aer/dto/AddFeedbackRequestBody;", "Led/a;", "getCallback", "()Led/a;", "setCallback", "(Led/a;)V", "Lcom/aliexpress/aer/aernetwork/core/Method;", "method", "Lcom/aliexpress/aer/aernetwork/core/Method;", "getMethod", "()Lcom/aliexpress/aer/aernetwork/core/Method;", "Ljava/lang/Class;", "responseClass", "Ljava/lang/Class;", "getResponseClass", "()Ljava/lang/Class;", "", "url", "Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", "", Constants.KEY_BUSINESSID, "I", "getBusinessId", "()I", ExperimentGroupDO.COLUMN_KEY, "getKey", "", "headers", "Ljava/util/Map;", "getHeaders", "()Ljava/util/Map;", "module-suggestion_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class AddFeedbackRequest implements InterfaceC0180a {

    @NotNull
    private final AddFeedbackRequestBody body;
    private final int businessId;

    @Nullable
    private InterfaceC14221a callback;

    @NotNull
    private final Map<String, String> headers;

    @NotNull
    private final String key;

    @NotNull
    private final Method method;

    @NotNull
    private final Class<?> responseClass;

    @NotNull
    private final String url;

    public AddFeedbackRequest(@NotNull AddFeedbackRequestBody body, @Nullable InterfaceC14221a interfaceC14221a) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.body = body;
        this.callback = interfaceC14221a;
        this.method = Method.POST;
        this.responseClass = AddFeedbackResponse.class;
        this.url = "api/crm-api-feedback/api/v1/feedback/add";
        this.businessId = 205;
        this.key = "AddFeedback";
        this.headers = MapsKt.emptyMap();
    }

    @Override // ad.InterfaceC0180a
    public int getBusinessId() {
        return this.businessId;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    @NotNull
    public CachePolicy getCachePolicy() {
        return InterfaceC0180a.a.m602a(this);
    }

    @Override // ad.InterfaceC0180a
    @Nullable
    public InterfaceC14221a getCallback() {
        return this.callback;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    @NotNull
    public Map<String, String> getHeaders() {
        return this.headers;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    @NotNull
    public String getKey() {
        return this.key;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    @NotNull
    public Method getMethod() {
        return this.method;
    }

    @Override // ad.InterfaceC0180a
    @NotNull
    public Class<?> getResponseClass() {
        return this.responseClass;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    @NotNull
    public C5225a getRetryPolicy() {
        return InterfaceC0180a.a.m603b(this);
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    @NotNull
    public String getUrl() {
        return this.url;
    }

    @Override // ad.InterfaceC0180a
    public void setCallback(@Nullable InterfaceC14221a interfaceC14221a) {
        this.callback = interfaceC14221a;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    @NotNull
    public AddFeedbackRequestBody getBody() {
        return this.body;
    }

    public /* synthetic */ AddFeedbackRequest(AddFeedbackRequestBody addFeedbackRequestBody, InterfaceC14221a interfaceC14221a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(addFeedbackRequestBody, (i11 & 2) != 0 ? null : interfaceC14221a);
    }
}
