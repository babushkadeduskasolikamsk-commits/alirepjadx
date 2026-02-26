package com.aliexpress.aer.webview.domain.bridge;

import com.aliexpress.aer.webview.data.pojo.Event;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p625tp.AbstractC21914b;

/* renamed from: com.aliexpress.aer.webview.domain.bridge.n */
/* loaded from: classes4.dex */
public final class C7529n implements InterfaceC7519d {

    /* renamed from: a */
    public final Function0 f23358a;

    /* renamed from: b */
    public final String f23359b;

    public C7529n(Function0 onUpdatePassportDataEventHandler) {
        Intrinsics.checkNotNullParameter(onUpdatePassportDataEventHandler, "onUpdatePassportDataEventHandler");
        this.f23358a = onUpdatePassportDataEventHandler;
        this.f23359b = "UPDATE_PASSPORT_DATA";
    }

    @Override // com.aliexpress.aer.webview.domain.bridge.InterfaceC7519d
    /* renamed from: a */
    public Object mo28497a(Event event, Continuation continuation) {
        EventCenter.m30729a().m30733e(EventBean.build(EventType.build(AbstractC21914b.f65248a, 102)));
        this.f23358a.invoke();
        return Event.makeSuccess$default(event, null, 1, null);
    }
}
