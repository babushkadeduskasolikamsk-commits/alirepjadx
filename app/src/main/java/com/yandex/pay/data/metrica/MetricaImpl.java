package com.yandex.pay.data.metrica;

import android.content.Context;
import com.yandex.pay.base.api.MerchantData;
import com.yandex.pay.core.network.metrica.Metrica;
import f70.C14451a;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import n70.AbstractC19398a;
import o60.AbstractC19579b;
import o60.InterfaceC19580c;
import o60.InterfaceC19581d;
import o60.InterfaceC19582e;
import q60.AbstractC20388a;
import q70.InterfaceC20394b;
import r70.AbstractC20680a;

/* loaded from: classes4.dex */
public final class MetricaImpl extends Metrica {

    /* renamed from: g */
    public static final C13714a f40913g = new C13714a(null);

    /* renamed from: a */
    public final InterfaceC19580c f40914a;

    /* renamed from: b */
    public final C14451a f40915b;

    /* renamed from: c */
    public final InterfaceC19581d f40916c;

    /* renamed from: d */
    public final InterfaceC20394b f40917d;

    /* renamed from: e */
    public final Map f40918e;

    /* renamed from: f */
    public final Map f40919f;

    /* renamed from: com.yandex.pay.data.metrica.MetricaImpl$a */
    public static final class C13714a {
        public /* synthetic */ C13714a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C13714a() {
        }
    }

    public MetricaImpl(Context context, MerchantData merchantData, InterfaceC19580c metricaReporter, C14451a sessionId, InterfaceC19581d rumReporter, InterfaceC20394b scopes) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(merchantData, "merchantData");
        Intrinsics.checkNotNullParameter(metricaReporter, "metricaReporter");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(rumReporter, "rumReporter");
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        this.f40914a = metricaReporter;
        this.f40915b = sessionId;
        this.f40916c = rumReporter;
        this.f40917d = scopes;
        C13716b c13716b = C13716b.f40926a;
        String packageName = context.getApplicationInfo().packageName;
        Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
        this.f40918e = c13716b.m48777a(packageName);
        this.f40919f = c13716b.m48778b(merchantData);
    }

    @Override // com.yandex.pay.core.network.metrica.Metrica
    /* renamed from: d */
    public void mo48052d(AbstractC19579b event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.putAll(this.f40919f);
        mapCreateMapBuilder.putAll(this.f40918e);
        mapCreateMapBuilder.put("session_id", this.f40915b.m50879a());
        mapCreateMapBuilder.put("time", String.valueOf(AbstractC19398a.m62160a().m51940b()));
        this.f40914a.mo62151b(event, MapsKt.build(mapCreateMapBuilder));
        if (event instanceof InterfaceC19582e) {
            m48773g(event);
        }
    }

    @Override // com.yandex.pay.core.network.metrica.Metrica
    /* renamed from: e */
    public void mo48053e(AbstractC20388a rtmError) {
        Intrinsics.checkNotNullParameter(rtmError, "rtmError");
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.putAll(this.f40919f);
        mapCreateMapBuilder.putAll(this.f40918e);
        mapCreateMapBuilder.put("session_id", this.f40915b.m50879a());
        this.f40914a.mo62152c(rtmError, MapsKt.build(mapCreateMapBuilder));
    }

    /* renamed from: g */
    public final void m48773g(AbstractC19579b abstractC19579b) {
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.putAll(this.f40919f);
        mapCreateMapBuilder.put("is_internal", String.valueOf(AbstractC20680a.m66171b()));
        mapCreateMapBuilder.put("session_id", this.f40915b.m50879a());
        AbstractC18431j.m59116d(this.f40917d.mo65289a(), null, null, new MetricaImpl$sendRumEvent$1(this, abstractC19579b, MapsKt.build(mapCreateMapBuilder), null), 3, null);
    }
}
