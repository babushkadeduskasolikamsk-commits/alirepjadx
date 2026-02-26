package com.aliexpress.aer.webview.domain.bridge;

import com.aliexpress.aer.webview.data.pojo.Event;
import com.aliexpress.aer.webview.domain.usecase.C7547d;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p194eo.C14276a;

/* renamed from: com.aliexpress.aer.webview.domain.bridge.a */
/* loaded from: classes4.dex */
public final class C7516a implements InterfaceC7519d {

    /* renamed from: c */
    public static final a f23329c = new a(null);

    /* renamed from: a */
    public final C7547d f23330a;

    /* renamed from: b */
    public final String f23331b;

    /* renamed from: com.aliexpress.aer.webview.domain.bridge.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C7516a(C7547d onGetAppInfoEventHandler) {
        Intrinsics.checkNotNullParameter(onGetAppInfoEventHandler, "onGetAppInfoEventHandler");
        this.f23330a = onGetAppInfoEventHandler;
        this.f23331b = "APP_INFO";
    }

    @Override // com.aliexpress.aer.webview.domain.bridge.InterfaceC7519d
    /* renamed from: a */
    public Object mo28497a(Event event, Continuation continuation) {
        C14276a c14276aM28596a = this.f23330a.m28596a();
        return event.makeSuccess(MapsKt.mapOf(TuplesKt.m57998to("network", c14276aM28596a.m50412e()), TuplesKt.m57998to("version", c14276aM28596a.m50409b()), TuplesKt.m57998to("versionNum", c14276aM28596a.m50408a()), TuplesKt.m57998to("deviceId", c14276aM28596a.m50410c()), TuplesKt.m57998to("deviceModel", c14276aM28596a.m50411d())));
    }
}
