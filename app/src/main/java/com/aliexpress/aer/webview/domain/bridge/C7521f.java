package com.aliexpress.aer.webview.domain.bridge;

import com.aliexpress.aer.webview.data.pojo.Event;
import com.aliexpress.aer.webview.domain.usecase.AerWebViewParameters;
import com.aliexpress.module.share.service.ShareConstants;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.webview.domain.bridge.f */
/* loaded from: classes4.dex */
public final class C7521f implements InterfaceC7519d {

    /* renamed from: c */
    public static final a f23338c = new a(null);

    /* renamed from: a */
    public final Function1 f23339a;

    /* renamed from: b */
    public final String f23340b;

    /* renamed from: com.aliexpress.aer.webview.domain.bridge.f$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C7521f(Function1 onNewToolbarConfigEventHandler) {
        Intrinsics.checkNotNullParameter(onNewToolbarConfigEventHandler, "onNewToolbarConfigEventHandler");
        this.f23339a = onNewToolbarConfigEventHandler;
        this.f23340b = "SET_TOOLBAR_CONFIG";
    }

    @Override // com.aliexpress.aer.webview.domain.bridge.InterfaceC7519d
    /* renamed from: a */
    public Object mo28497a(Event event, Continuation continuation) {
        Object obj = event.getPayload().get(ShareConstants.SHARE_TITLE);
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            throw new IllegalArgumentException("title field is required");
        }
        this.f23339a.invoke(new AerWebViewParameters.C7533c(str));
        return Event.makeSuccess$default(event, null, 1, null);
    }
}
