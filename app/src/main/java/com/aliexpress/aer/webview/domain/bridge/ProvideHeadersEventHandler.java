package com.aliexpress.aer.webview.domain.bridge;

import com.aliexpress.aer.webview.data.HttpClient;
import com.aliexpress.aer.webview.data.pojo.Event;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18380h;
import kotlinx.coroutines.C18527z0;

/* loaded from: classes4.dex */
public final class ProvideHeadersEventHandler implements InterfaceC7519d {

    /* renamed from: c */
    public static final C7512a f23315c = new C7512a(null);

    /* renamed from: a */
    public final HttpClient f23316a;

    /* renamed from: b */
    public final String f23317b;

    /* renamed from: com.aliexpress.aer.webview.domain.bridge.ProvideHeadersEventHandler$a */
    public static final class C7512a {
        public /* synthetic */ C7512a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C7512a() {
        }
    }

    public ProvideHeadersEventHandler(HttpClient httpClient) {
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        this.f23316a = httpClient;
        this.f23317b = "PROVIDE_HEADERS";
    }

    @Override // com.aliexpress.aer.webview.domain.bridge.InterfaceC7519d
    /* renamed from: a */
    public Object mo28497a(Event event, Continuation continuation) {
        return AbstractC18380h.m58946g(C18527z0.m59437b(), new ProvideHeadersEventHandler$handleEvent$2(this, event, null), continuation);
    }
}
