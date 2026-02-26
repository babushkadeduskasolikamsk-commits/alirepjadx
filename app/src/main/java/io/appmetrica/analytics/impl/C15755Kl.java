package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.networktasks.internal.ConfigProvider;
import io.appmetrica.analytics.networktasks.internal.FullUrlFormer;
import io.appmetrica.analytics.networktasks.internal.RequestDataHolder;
import io.appmetrica.analytics.networktasks.internal.ResponseDataHolder;
import io.appmetrica.analytics.networktasks.internal.RetryPolicyConfig;
import io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask;
import javax.net.ssl.SSLSocketFactory;
import org.android.agoo.common.AgooConstants;

/* renamed from: io.appmetrica.analytics.impl.Kl */
/* loaded from: classes6.dex */
public final class C15755Kl implements UnderlyingNetworkTask {

    /* renamed from: a */
    public final C15803Ml f46409a;

    /* renamed from: b */
    public C16439ml f46410b;

    /* renamed from: c */
    public EnumC15945Sk f46411c;

    /* renamed from: d */
    public final RequestDataHolder f46412d;

    /* renamed from: e */
    public final ConfigProvider f46413e;

    /* renamed from: f */
    public final ResponseDataHolder f46414f;

    /* renamed from: g */
    public final FullUrlFormer f46415g;

    /* renamed from: h */
    public final C16138al f46416h;

    public C15755Kl(@NonNull C15803Ml c15803Ml, @NonNull FullUrlFormer<C16389kl> fullUrlFormer, @NonNull RequestDataHolder requestDataHolder, @NonNull ResponseDataHolder responseDataHolder, @NonNull ConfigProvider<C16389kl> configProvider) {
        this(c15803Ml, new C16138al(), fullUrlFormer, requestDataHolder, responseDataHolder, configProvider);
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    @NonNull
    public final String description() {
        return "Startup task for component: " + this.f46409a.f46559b.toString();
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    @NonNull
    public final FullUrlFormer<?> getFullUrlFormer() {
        return this.f46415g;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    @NonNull
    public final RequestDataHolder getRequestDataHolder() {
        return this.f46412d;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    @NonNull
    public final ResponseDataHolder getResponseDataHolder() {
        return this.f46414f;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    @Nullable
    public final RetryPolicyConfig getRetryPolicyConfig() {
        return ((C16389kl) this.f46413e.getConfig()).getRetryPolicyConfig();
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    @Nullable
    public final SSLSocketFactory getSslSocketFactory() {
        ((C15730Jk) C16278ga.f47728C.m54879x()).getClass();
        return null;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final boolean onCreateTask() {
        this.f46412d.setHeader("Accept-Encoding", AgooConstants.MESSAGE_ENCRYPTED);
        return this.f46409a.m54070f();
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onPerformRequest() {
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onPostRequestComplete(boolean z11) {
        if (z11) {
            return;
        }
        this.f46411c = EnumC15945Sk.PARSE;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final boolean onRequestComplete() {
        C16439ml c16439mlM54600a = this.f46416h.handle(this.f46414f);
        this.f46410b = c16439mlM54600a;
        return c16439mlM54600a != null;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onRequestError(@Nullable Throwable th2) {
        this.f46411c = EnumC15945Sk.NETWORK;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onShouldNotExecute() {
        this.f46411c = EnumC15945Sk.NETWORK;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onSuccessfulTaskFinished() {
        if (this.f46410b == null || this.f46414f.getResponseHeaders() == null) {
            return;
        }
        this.f46409a.m54062a(this.f46410b, (C16389kl) this.f46413e.getConfig(), this.f46414f.getResponseHeaders());
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onTaskAdded() {
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onTaskFinished() {
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onTaskRemoved() {
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onUnsuccessfulTaskFinished() {
        if (this.f46411c == null) {
            this.f46411c = EnumC15945Sk.UNKNOWN;
        }
        this.f46409a.m54060a(this.f46411c);
    }

    public C15755Kl(C15803Ml c15803Ml, C16138al c16138al, FullUrlFormer fullUrlFormer, RequestDataHolder requestDataHolder, ResponseDataHolder responseDataHolder, ConfigProvider configProvider) {
        this.f46409a = c15803Ml;
        this.f46416h = c16138al;
        this.f46412d = requestDataHolder;
        this.f46414f = responseDataHolder;
        this.f46413e = configProvider;
        this.f46415g = fullUrlFormer;
        fullUrlFormer.setHosts(((C16389kl) configProvider.getConfig()).m55062k());
    }
}
