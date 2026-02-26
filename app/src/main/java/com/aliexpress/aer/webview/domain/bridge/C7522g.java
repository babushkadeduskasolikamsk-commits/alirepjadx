package com.aliexpress.aer.webview.domain.bridge;

import com.aliexpress.aer.webview.data.pojo.Event;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.webview.domain.bridge.g */
/* loaded from: classes4.dex */
public final class C7522g implements InterfaceC7519d {

    /* renamed from: c */
    public static final a f23341c = new a(null);

    /* renamed from: a */
    public final Function1 f23342a;

    /* renamed from: b */
    public final String f23343b;

    /* renamed from: com.aliexpress.aer.webview.domain.bridge.g$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C7522g(Function1 onOpenUrlEventHandler) {
        Intrinsics.checkNotNullParameter(onOpenUrlEventHandler, "onOpenUrlEventHandler");
        this.f23342a = onOpenUrlEventHandler;
        this.f23343b = "OPEN_URL";
    }

    @Override // com.aliexpress.aer.webview.domain.bridge.InterfaceC7519d
    /* renamed from: a */
    public Object mo28497a(Event event, Continuation continuation) {
        Object obj = event.getPayload().get("url");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            throw new IllegalArgumentException("url field is required");
        }
        this.f23342a.invoke(str);
        return Event.makeSuccess$default(event, null, 1, null);
    }
}
