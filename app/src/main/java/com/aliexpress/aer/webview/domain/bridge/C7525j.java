package com.aliexpress.aer.webview.domain.bridge;

import com.aliexpress.aer.webview.data.pojo.Event;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.webview.domain.bridge.j */
/* loaded from: classes4.dex */
public final class C7525j implements InterfaceC7519d {

    /* renamed from: c */
    public static final a f23347c = new a(null);

    /* renamed from: a */
    public final Function1 f23348a;

    /* renamed from: b */
    public final String f23349b;

    /* renamed from: com.aliexpress.aer.webview.domain.bridge.j$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C7525j(Function1 onSetProgressVisibilityEventHandler) {
        Intrinsics.checkNotNullParameter(onSetProgressVisibilityEventHandler, "onSetProgressVisibilityEventHandler");
        this.f23348a = onSetProgressVisibilityEventHandler;
        this.f23349b = "SET_PROGRESS_VISIBILITY";
    }

    @Override // com.aliexpress.aer.webview.domain.bridge.InterfaceC7519d
    /* renamed from: a */
    public Object mo28497a(Event event, Continuation continuation) {
        Object obj = event.getPayload().get("isVisible");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool == null) {
            throw new IllegalArgumentException("isVisible field is required");
        }
        this.f23348a.invoke(bool);
        return Event.makeSuccess$default(event, null, 1, null);
    }
}
