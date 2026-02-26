package com.aliexpress.aer.webview.domain.bridge;

import com.aliexpress.aer.webview.data.pojo.Event;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.webview.domain.bridge.c */
/* loaded from: classes4.dex */
public final class C7518c implements InterfaceC7519d {

    /* renamed from: c */
    public static final a f23334c = new a(null);

    /* renamed from: a */
    public final Function1 f23335a;

    /* renamed from: b */
    public final String f23336b;

    /* renamed from: com.aliexpress.aer.webview.domain.bridge.c$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C7518c(Function1 onCallPhoneEventHandler) {
        Intrinsics.checkNotNullParameter(onCallPhoneEventHandler, "onCallPhoneEventHandler");
        this.f23335a = onCallPhoneEventHandler;
        this.f23336b = "CALL_PHONE";
    }

    @Override // com.aliexpress.aer.webview.domain.bridge.InterfaceC7519d
    /* renamed from: a */
    public Object mo28497a(Event event, Continuation continuation) {
        Object obj = event.getPayload().get("phoneNumber");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            throw new IllegalArgumentException("phoneNumber field is required");
        }
        this.f23335a.invoke(str);
        return Event.makeSuccess$default(event, null, 1, null);
    }
}
