package com.aliexpress.aer.webview.domain.bridge;

import com.aliexpress.aer.webview.data.pojo.Event;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.webview.domain.bridge.b */
/* loaded from: classes4.dex */
public final class C7517b implements InterfaceC7519d {

    /* renamed from: a */
    public final Function0 f23332a;

    /* renamed from: b */
    public final String f23333b;

    public C7517b(Function0 onBackPressedEventHandler) {
        Intrinsics.checkNotNullParameter(onBackPressedEventHandler, "onBackPressedEventHandler");
        this.f23332a = onBackPressedEventHandler;
        this.f23333b = "ON_BACK_PRESSED";
    }

    @Override // com.aliexpress.aer.webview.domain.bridge.InterfaceC7519d
    /* renamed from: a */
    public Object mo28497a(Event event, Continuation continuation) {
        this.f23332a.invoke();
        return Event.makeSuccess$default(event, null, 1, null);
    }
}
