package com.aliexpress.aer.core.analytics.aer;

import android.util.Log;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p315j$.util.Objects;
import p623te.C21850b;
import pe.C20168e;

/* renamed from: com.aliexpress.aer.core.analytics.aer.m */
/* loaded from: classes.dex */
public final class C4739m implements InterfaceC4738l {

    /* renamed from: a */
    public static final C4739m f17068a = new C4739m();

    @Override // com.aliexpress.aer.core.analytics.aer.InterfaceC4738l
    /* renamed from: a */
    public void mo19792a(boolean z11, List eventsIds) {
        Intrinsics.checkNotNullParameter(eventsIds, "eventsIds");
        if (z11) {
            Objects.toString(eventsIds);
        } else {
            Objects.toString(eventsIds);
        }
    }

    @Override // com.aliexpress.aer.core.analytics.aer.InterfaceC4738l
    /* renamed from: b */
    public void mo19793b(int i11, String sendTrigger) {
        Intrinsics.checkNotNullParameter(sendTrigger, "sendTrigger");
    }

    @Override // com.aliexpress.aer.core.analytics.aer.InterfaceC4738l
    /* renamed from: c */
    public void mo19794c(String sendTrigger, int i11, int i12, int i13, boolean z11) {
        Intrinsics.checkNotNullParameter(sendTrigger, "sendTrigger");
        String str = "SendTrigger: " + sendTrigger + "; Expected count: " + i11 + "; Cleared: " + i12 + "; Still: " + i13 + "; HasInvalidId: " + z11;
        Log.e("TRACKER", str);
        C21850b.f64903a.m69824d(str);
    }

    @Override // com.aliexpress.aer.core.analytics.aer.InterfaceC4738l
    /* renamed from: d */
    public void mo19795d(Throwable t11) {
        Intrinsics.checkNotNullParameter(t11, "t");
        Log.e("TRACKER", "Error retrieve events", t11);
        C21850b.f64903a.m69830k(t11.getMessage(), t11);
    }

    @Override // com.aliexpress.aer.core.analytics.aer.InterfaceC4738l
    /* renamed from: e */
    public void mo19796e(Exception e11) {
        Intrinsics.checkNotNullParameter(e11, "e");
        Log.e("TRACKER", "Failed save event", e11);
        C21850b.f64903a.m69831l(e11.getMessage(), e11);
    }

    @Override // com.aliexpress.aer.core.analytics.aer.InterfaceC4738l
    /* renamed from: f */
    public void mo19797f(String str, int i11) {
    }

    @Override // com.aliexpress.aer.core.analytics.aer.InterfaceC4738l
    /* renamed from: g */
    public void mo19798g(String str, Exception e11) {
        Intrinsics.checkNotNullParameter(e11, "e");
        String str2 = "Error sending analytics (" + str + ")";
        Log.e("TRACKER", str2, e11);
        C21850b.f64903a.m69832m(str2, e11);
    }

    @Override // com.aliexpress.aer.core.analytics.aer.InterfaceC4738l
    /* renamed from: h */
    public void mo19799h(List lastEvents, String str, String str2, C20168e event, int i11) {
        Intrinsics.checkNotNullParameter(lastEvents, "lastEvents");
        Intrinsics.checkNotNullParameter(event, "event");
        String str3 = "No pv for " + event + "\nLast tracked page: pageViewId = " + str + "\tpageName = " + str2 + "\nLast " + i11 + " tracked events = " + lastEvents;
        Log.e("TRACKER", str3);
        C21850b.f64903a.m69828i(str3);
    }
}
