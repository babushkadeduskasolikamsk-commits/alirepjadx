package com.aliexpress.aer.webview.domain.bridge;

import com.aliexpress.aer.core.analytics.aer.AbstractC4737k;
import com.taobao.process.interaction.utils.MonitorContants;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import pe.C20168e;
import pe.C20171h;

/* loaded from: classes4.dex */
public final class CaptchaResultEventHandler implements InterfaceC7519d {

    /* renamed from: c */
    public static final C7504a f23288c = new C7504a(null);

    /* renamed from: a */
    public final Function1 f23289a;

    /* renamed from: b */
    public final String f23290b;

    /* renamed from: com.aliexpress.aer.webview.domain.bridge.CaptchaResultEventHandler$a */
    public static final class C7504a {
        public /* synthetic */ C7504a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C7504a() {
        }
    }

    public CaptchaResultEventHandler(Function1 onCaptchaVerifySuccessEventHandler) {
        Intrinsics.checkNotNullParameter(onCaptchaVerifySuccessEventHandler, "onCaptchaVerifySuccessEventHandler");
        this.f23289a = onCaptchaVerifySuccessEventHandler;
        this.f23290b = "BAXIA_SLIDER_VERIFY";
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.webview.domain.bridge.InterfaceC7519d
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo28497a(com.aliexpress.aer.webview.data.pojo.Event r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.aliexpress.aer.webview.domain.bridge.CaptchaResultEventHandler$handleEvent$1
            if (r0 == 0) goto L13
            r0 = r7
            com.aliexpress.aer.webview.domain.bridge.CaptchaResultEventHandler$handleEvent$1 r0 = (com.aliexpress.aer.webview.domain.bridge.CaptchaResultEventHandler$handleEvent$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.webview.domain.bridge.CaptchaResultEventHandler$handleEvent$1 r0 = new com.aliexpress.aer.webview.domain.bridge.CaptchaResultEventHandler$handleEvent$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 != r4) goto L2e
            java.lang.Object r6 = r0.L$0
            com.aliexpress.aer.webview.data.pojo.Event r6 = (com.aliexpress.aer.webview.data.pojo.Event) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L6c
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            kotlin.ResultKt.throwOnFailure(r7)
            java.util.Map r7 = r6.getPayload()
            java.lang.String r2 = "status"
            java.lang.Object r7 = r7.get(r2)
            boolean r2 = r7 instanceof java.lang.String
            if (r2 == 0) goto L4a
            java.lang.String r7 = (java.lang.String) r7
            goto L4b
        L4a:
            r7 = r3
        L4b:
            if (r7 == 0) goto L71
            r5.m28498b(r7)
            java.lang.String r2 = "success"
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r2)
            if (r7 == 0) goto L6c
            android.webkit.CookieManager r7 = android.webkit.CookieManager.getInstance()
            r7.flush()
            kotlin.jvm.functions.Function1 r7 = r5.f23289a
            r0.L$0 = r6
            r0.label = r4
            java.lang.Object r7 = r7.invoke(r0)
            if (r7 != r1) goto L6c
            return r1
        L6c:
            com.aliexpress.aer.webview.data.pojo.Event r6 = com.aliexpress.aer.webview.data.pojo.Event.makeSuccess$default(r6, r3, r4, r3)
            return r6
        L71:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "status field is required"
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.webview.domain.bridge.CaptchaResultEventHandler.mo28497a(com.aliexpress.aer.webview.data.pojo.Event, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: b */
    public final void m28498b(String str) {
        AbstractC4737k.m19789b(new C20168e("passage_captcha", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "captcha"), TuplesKt.m57998to("status", Intrinsics.areEqual(str, "success") ? "successful" : MonitorContants.IpcPhaseFail)), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }
}
