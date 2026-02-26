package com.aliexpress.aer.webview.domain.bridge;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GeolocationEventHandler implements InterfaceC7519d {

    /* renamed from: c */
    public static final C7506a f23296c = new C7506a(null);

    /* renamed from: a */
    public final Function1 f23297a;

    /* renamed from: b */
    public final String f23298b;

    /* renamed from: com.aliexpress.aer.webview.domain.bridge.GeolocationEventHandler$a */
    public static final class C7506a {
        public /* synthetic */ C7506a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C7506a() {
        }
    }

    public GeolocationEventHandler(Function1 onGeolocationEventHandler) {
        Intrinsics.checkNotNullParameter(onGeolocationEventHandler, "onGeolocationEventHandler");
        this.f23297a = onGeolocationEventHandler;
        this.f23298b = "GEOLOCATION";
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.webview.domain.bridge.InterfaceC7519d
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo28497a(com.aliexpress.aer.webview.data.pojo.Event r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.aliexpress.aer.webview.domain.bridge.GeolocationEventHandler$handleEvent$1
            if (r0 == 0) goto L13
            r0 = r8
            com.aliexpress.aer.webview.domain.bridge.GeolocationEventHandler$handleEvent$1 r0 = (com.aliexpress.aer.webview.domain.bridge.GeolocationEventHandler$handleEvent$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.webview.domain.bridge.GeolocationEventHandler$handleEvent$1 r0 = new com.aliexpress.aer.webview.domain.bridge.GeolocationEventHandler$handleEvent$1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r7 = r0.L$0
            com.aliexpress.aer.webview.data.pojo.Event r7 = (com.aliexpress.aer.webview.data.pojo.Event) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L45
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlin.jvm.functions.Function1 r8 = r6.f23297a
            r0.L$0 = r7
            r0.label = r3
            java.lang.Object r8 = r8.invoke(r0)
            if (r8 != r1) goto L45
            return r1
        L45:
            com.aliexpress.aer.webview.data.pojo.LocationResult r8 = (com.aliexpress.aer.webview.data.pojo.LocationResult) r8
            boolean r0 = r8 instanceof com.aliexpress.aer.webview.data.pojo.LocationResult.Success
            if (r0 == 0) goto L97
            com.aliexpress.aer.webview.data.pojo.LocationResult$Success r8 = (com.aliexpress.aer.webview.data.pojo.LocationResult.Success) r8
            com.aliexpress.aer.webview.data.pojo.Location r0 = r8.getLocation()
            int r0 = r0.getAccuracy()
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
            java.lang.String r1 = "accuracy"
            kotlin.Pair r0 = kotlin.TuplesKt.m57998to(r1, r0)
            com.aliexpress.aer.webview.data.pojo.Location r1 = r8.getLocation()
            double r1 = r1.getLatitude()
            java.lang.Double r1 = kotlin.coroutines.jvm.internal.Boxing.boxDouble(r1)
            java.lang.String r2 = "latitude"
            kotlin.Pair r1 = kotlin.TuplesKt.m57998to(r2, r1)
            com.aliexpress.aer.webview.data.pojo.Location r8 = r8.getLocation()
            double r4 = r8.getLongitude()
            java.lang.Double r8 = kotlin.coroutines.jvm.internal.Boxing.boxDouble(r4)
            java.lang.String r2 = "longitude"
            kotlin.Pair r8 = kotlin.TuplesKt.m57998to(r2, r8)
            r2 = 3
            kotlin.Pair[] r2 = new kotlin.Pair[r2]
            r4 = 0
            r2[r4] = r0
            r2[r3] = r1
            r0 = 2
            r2[r0] = r8
            java.util.Map r8 = kotlin.collections.MapsKt.mapOf(r2)
            com.aliexpress.aer.webview.data.pojo.Event r7 = r7.makeSuccess(r8)
            return r7
        L97:
            boolean r0 = r8 instanceof com.aliexpress.aer.webview.data.pojo.LocationResult.Error
            if (r0 == 0) goto Laa
            com.aliexpress.aer.webview.data.pojo.LocationResult$Error r8 = (com.aliexpress.aer.webview.data.pojo.LocationResult.Error) r8
            com.aliexpress.aer.webview.data.pojo.LocationError r8 = r8.getError()
            java.lang.String r8 = r8.name()
            com.aliexpress.aer.webview.data.pojo.Event r7 = r7.makeError(r8)
            return r7
        Laa:
            kotlin.NoWhenBranchMatchedException r7 = new kotlin.NoWhenBranchMatchedException
            r7.<init>()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.webview.domain.bridge.GeolocationEventHandler.mo28497a(com.aliexpress.aer.webview.data.pojo.Event, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
