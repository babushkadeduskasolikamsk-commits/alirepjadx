package com.aliexpress.aer.webview.domain.bridge;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p248go.C14936a;

/* loaded from: classes4.dex */
public final class SharingEventHandler implements InterfaceC7519d {

    /* renamed from: d */
    public static final C7513a f23318d = new C7513a(null);

    /* renamed from: a */
    public final Function2 f23319a;

    /* renamed from: b */
    public final C14936a f23320b;

    /* renamed from: c */
    public final String f23321c;

    /* renamed from: com.aliexpress.aer.webview.domain.bridge.SharingEventHandler$a */
    public static final class C7513a {
        public /* synthetic */ C7513a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C7513a() {
        }
    }

    public SharingEventHandler(Function2 onShareEventHandler, C14936a analyticsService) {
        Intrinsics.checkNotNullParameter(onShareEventHandler, "onShareEventHandler");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        this.f23319a = onShareEventHandler;
        this.f23320b = analyticsService;
        this.f23321c = "SHARE";
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.webview.domain.bridge.InterfaceC7519d
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo28497a(com.aliexpress.aer.webview.data.pojo.Event r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instructions count: 223
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.webview.domain.bridge.SharingEventHandler.mo28497a(com.aliexpress.aer.webview.data.pojo.Event, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
