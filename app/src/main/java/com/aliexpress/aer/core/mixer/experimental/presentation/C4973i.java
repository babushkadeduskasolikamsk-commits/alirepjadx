package com.aliexpress.aer.core.mixer.experimental.presentation;

import kotlin.jvm.internal.Intrinsics;
import ru.aliexpress.mixer.InterfaceC20897c;
import ru.aliexpress.mobile.performance.InterfaceC21017v;

/* renamed from: com.aliexpress.aer.core.mixer.experimental.presentation.i */
/* loaded from: classes.dex */
public final class C4973i implements InterfaceC20897c {

    /* renamed from: a */
    public final InterfaceC21017v f17588a;

    public C4973i(InterfaceC21017v measurer) {
        Intrinsics.checkNotNullParameter(measurer, "measurer");
        this.f17588a = measurer;
    }

    @Override // ru.aliexpress.mixer.InterfaceC20897c
    /* renamed from: a */
    public void mo20580a(String renderId, long j11, String templatePath, Integer num, Integer num2, boolean z11, String str) {
        Intrinsics.checkNotNullParameter(renderId, "renderId");
        Intrinsics.checkNotNullParameter(templatePath, "templatePath");
        this.f17588a.mo67229a(str != null);
    }

    @Override // ru.aliexpress.mixer.InterfaceC20897c
    /* renamed from: b */
    public void mo20581b(String renderId, long j11, String widgetUuid, String widgetName, String widgetVersion, String str, long j12) {
        Intrinsics.checkNotNullParameter(renderId, "renderId");
        Intrinsics.checkNotNullParameter(widgetUuid, "widgetUuid");
        Intrinsics.checkNotNullParameter(widgetName, "widgetName");
        Intrinsics.checkNotNullParameter(widgetVersion, "widgetVersion");
    }

    @Override // ru.aliexpress.mixer.InterfaceC20897c
    /* renamed from: c */
    public void mo20582c(String renderId, long j11, String templatePath) {
        Intrinsics.checkNotNullParameter(renderId, "renderId");
        Intrinsics.checkNotNullParameter(templatePath, "templatePath");
        this.f17588a.mo67232d();
    }

    @Override // ru.aliexpress.mixer.InterfaceC20897c
    /* renamed from: d */
    public void mo20583d(String renderId, long j11, String str, Long l11, Long l12, Long l13) {
        Intrinsics.checkNotNullParameter(renderId, "renderId");
        this.f17588a.mo67233e();
    }
}
