package ru.aliexpress.mixer;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ru.aliexpress.mixer.d */
/* loaded from: classes3.dex */
public final class C20898d implements InterfaceC20897c {

    /* renamed from: a */
    public final List f61957a;

    public C20898d(InterfaceC20897c... analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.f61957a = ArraysKt.toMutableList(analytics);
    }

    @Override // ru.aliexpress.mixer.InterfaceC20897c
    /* renamed from: a */
    public void mo20580a(String renderId, long j11, String templatePath, Integer num, Integer num2, boolean z11, String str) {
        Intrinsics.checkNotNullParameter(renderId, "renderId");
        Intrinsics.checkNotNullParameter(templatePath, "templatePath");
        Iterator it = this.f61957a.iterator();
        while (it.hasNext()) {
            ((InterfaceC20897c) it.next()).mo20580a(renderId, j11, templatePath, num, num2, z11, str);
        }
    }

    @Override // ru.aliexpress.mixer.InterfaceC20897c
    /* renamed from: b */
    public void mo20581b(String renderId, long j11, String widgetUuid, String str, String str2, String str3, long j12) {
        Intrinsics.checkNotNullParameter(renderId, "renderId");
        Intrinsics.checkNotNullParameter(widgetUuid, "widgetUuid");
        String widgetName = str;
        Intrinsics.checkNotNullParameter(widgetName, "widgetName");
        String widgetVersion = str2;
        Intrinsics.checkNotNullParameter(widgetVersion, "widgetVersion");
        Iterator it = this.f61957a.iterator();
        while (it.hasNext()) {
            ((InterfaceC20897c) it.next()).mo20581b(renderId, j11, widgetUuid, widgetName, widgetVersion, str3, j12);
            widgetName = str;
            widgetVersion = str2;
        }
    }

    @Override // ru.aliexpress.mixer.InterfaceC20897c
    /* renamed from: c */
    public void mo20582c(String renderId, long j11, String templatePath) {
        Intrinsics.checkNotNullParameter(renderId, "renderId");
        Intrinsics.checkNotNullParameter(templatePath, "templatePath");
        Iterator it = this.f61957a.iterator();
        while (it.hasNext()) {
            ((InterfaceC20897c) it.next()).mo20582c(renderId, j11, templatePath);
        }
    }

    @Override // ru.aliexpress.mixer.InterfaceC20897c
    /* renamed from: d */
    public void mo20583d(String renderId, long j11, String str, Long l11, Long l12, Long l13) {
        Intrinsics.checkNotNullParameter(renderId, "renderId");
        Iterator it = this.f61957a.iterator();
        while (it.hasNext()) {
            ((InterfaceC20897c) it.next()).mo20583d(renderId, j11, str, l11, l12, l13);
        }
    }

    /* renamed from: e */
    public final void m66874e(InterfaceC20897c analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.f61957a.add(analytics);
    }
}
