package ru.aliexpress.mixer;

import fe0.C14475b;
import fe0.InterfaceC14474a;
import java.util.List;
import java.util.UUID;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.TimeMark;
import ru.aliexpress.mixer.data.MixerRequestMeta;
import ve0.AbstractC22492a;

/* renamed from: ru.aliexpress.mixer.e */
/* loaded from: classes3.dex */
public final class C20901e {

    /* renamed from: a */
    public final InterfaceC20897c f61974a;

    /* renamed from: b */
    public TimeMark f61975b;

    /* renamed from: c */
    public UUID f61976c;

    public C20901e(InterfaceC20897c analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.f61974a = analytics;
    }

    /* renamed from: a */
    public final Long m66900a(List list) {
        if (list.isEmpty()) {
            return null;
        }
        return list.size() % 2 == 0 ? Long.valueOf((((Number) list.get((list.size() / 2) - 1)).longValue() + ((Number) list.get(list.size() / 2)).longValue()) / 2) : (Long) list.get(list.size() / 2);
    }

    /* renamed from: b */
    public final TimeMark m66901b() {
        return AbstractC22492a.m71779a();
    }

    /* renamed from: c */
    public final void m66902c() {
        UUID uuidRandomUUID = UUID.randomUUID();
        Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID()");
        this.f61976c = uuidRandomUUID;
        this.f61975b = m66901b();
    }

    /* renamed from: d */
    public final void m66903d(List preRenderTimesMillis, String str) {
        TimeMark timeMark;
        Intrinsics.checkNotNullParameter(preRenderTimesMillis, "preRenderTimesMillis");
        UUID uuid = this.f61976c;
        if (uuid == null || (timeMark = this.f61975b) == null) {
            return;
        }
        List listSorted = CollectionsKt.sorted(preRenderTimesMillis);
        InterfaceC20897c interfaceC20897c = this.f61974a;
        String string = uuid.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        List list = listSorted;
        interfaceC20897c.mo20583d(string, AbstractC22492a.m71781c(timeMark), str, (Long) CollectionsKt.minOrNull((Iterable) list), (Long) CollectionsKt.maxOrNull((Iterable) list), m66900a(listSorted));
    }

    /* renamed from: e */
    public final void m66904e(MixerRequestMeta requestMeta, C14475b c14475b, String str) {
        TimeMark timeMark;
        Intrinsics.checkNotNullParameter(requestMeta, "requestMeta");
        UUID uuid = this.f61976c;
        if (uuid == null || (timeMark = this.f61975b) == null) {
            return;
        }
        String strM66885k = requestMeta.m66885k();
        InterfaceC20897c interfaceC20897c = this.f61974a;
        String string = uuid.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        interfaceC20897c.mo20580a(string, AbstractC22492a.m71781c(timeMark), strM66885k, c14475b != null ? Integer.valueOf(c14475b.m50959b()) : null, c14475b != null ? Integer.valueOf(c14475b.m50958a()) : null, c14475b != null, str);
    }

    /* renamed from: f */
    public final void m66905f(MixerRequestMeta requestMeta) {
        TimeMark timeMark;
        Intrinsics.checkNotNullParameter(requestMeta, "requestMeta");
        UUID uuid = this.f61976c;
        if (uuid == null || (timeMark = this.f61975b) == null) {
            return;
        }
        String strM66885k = requestMeta.m66885k();
        InterfaceC20897c interfaceC20897c = this.f61974a;
        String string = uuid.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        interfaceC20897c.mo20582c(string, AbstractC22492a.m71781c(timeMark), strM66885k);
    }

    /* renamed from: g */
    public final void m66906g(InterfaceC14474a widget, String widgetVersion, String str, long j11) {
        TimeMark timeMark;
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(widgetVersion, "widgetVersion");
        UUID uuid = this.f61976c;
        if (uuid == null || (timeMark = this.f61975b) == null) {
            return;
        }
        InterfaceC20897c interfaceC20897c = this.f61974a;
        String string = uuid.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        interfaceC20897c.mo20581b(string, AbstractC22492a.m71781c(timeMark), widget.mo50957b(), widget.getName(), widgetVersion, str, j11);
    }
}
