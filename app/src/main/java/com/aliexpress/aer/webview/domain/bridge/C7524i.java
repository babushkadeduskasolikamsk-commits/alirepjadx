package com.aliexpress.aer.webview.domain.bridge;

import com.aliexpress.aer.webview.data.pojo.Event;
import kotlin.coroutines.Continuation;

/* renamed from: com.aliexpress.aer.webview.domain.bridge.i */
/* loaded from: classes4.dex */
public final class C7524i implements InterfaceC7519d {

    /* renamed from: a */
    public final String f23346a = "PING";

    @Override // com.aliexpress.aer.webview.domain.bridge.InterfaceC7519d
    /* renamed from: a */
    public Object mo28497a(Event event, Continuation continuation) {
        return Event.makeSuccess$default(event, null, 1, null);
    }
}
