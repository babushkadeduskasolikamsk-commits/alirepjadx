package com.aliexpress.aer.webview.domain.bridge;

import com.aliexpress.aer.webview.data.pojo.Event;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p194eo.C14280e;

/* renamed from: com.aliexpress.aer.webview.domain.bridge.l */
/* loaded from: classes4.dex */
public final class C7527l implements InterfaceC7519d {

    /* renamed from: c */
    public static final a f23352c = new a(null);

    /* renamed from: a */
    public final Function1 f23353a;

    /* renamed from: b */
    public final String f23354b;

    /* renamed from: com.aliexpress.aer.webview.domain.bridge.l$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C7527l(Function1 onPageViewParamsUpdatedEventHandler) {
        Intrinsics.checkNotNullParameter(onPageViewParamsUpdatedEventHandler, "onPageViewParamsUpdatedEventHandler");
        this.f23353a = onPageViewParamsUpdatedEventHandler;
        this.f23354b = "SET_PAGE_VIEW_EVENT_PARAMETERS";
    }

    @Override // com.aliexpress.aer.webview.domain.bridge.InterfaceC7519d
    /* renamed from: a */
    public Object mo28497a(Event event, Continuation continuation) {
        Object obj = event.getPayload().get(DictionaryKeys.V2_PAGENAME);
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            throw new IllegalArgumentException("pageName field is required");
        }
        Function1 function1 = this.f23353a;
        Object obj2 = event.getPayload().get("spmB");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        Object obj3 = event.getPayload().get("parameters");
        function1.invoke(new C14280e(str, str2, obj3 instanceof Map ? (Map) obj3 : null));
        return Event.makeSuccess$default(event, null, 1, null);
    }
}
