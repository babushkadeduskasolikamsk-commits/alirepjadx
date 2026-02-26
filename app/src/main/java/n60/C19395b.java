package n60;

import android.content.Context;
import io.appmetrica.analytics.AppMetrica;
import io.appmetrica.analytics.IReporter;
import io.appmetrica.analytics.ReporterConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import o60.AbstractC19579b;
import o60.InterfaceC19580c;
import org.json.JSONObject;
import q60.AbstractC20388a;
import r60.AbstractC20678a;
import r70.AbstractC20680a;

/* renamed from: n60.b */
/* loaded from: classes4.dex */
public final class C19395b implements InterfaceC19580c {

    /* renamed from: a */
    public final Lazy f56897a;

    public C19395b(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f56897a = LazyKt.lazy(new Function0() { // from class: n60.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C19395b.m62149e(context);
            }
        });
    }

    /* renamed from: e */
    public static final IReporter m62149e(Context context) {
        Intrinsics.checkNotNullParameter(context, "$context");
        ReporterConfig.Builder builderNewConfigBuilder = ReporterConfig.newConfigBuilder("281bdee0-f9c2-40cb-9863-888a83534f91");
        if (AbstractC20680a.m66170a()) {
            builderNewConfigBuilder.withLogs();
        }
        ReporterConfig reporterConfigBuild = builderNewConfigBuilder.build();
        Intrinsics.checkNotNullExpressionValue(reporterConfigBuild, "build(...)");
        AppMetrica.activateReporter(context, reporterConfigBuild);
        return AppMetrica.getReporter(context, "281bdee0-f9c2-40cb-9863-888a83534f91");
    }

    @Override // o60.InterfaceC19580c
    /* renamed from: a */
    public void mo62150a(Throwable exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        m62153f().reportUnhandledException(exception);
    }

    @Override // o60.InterfaceC19580c
    /* renamed from: b */
    public void mo62151b(AbstractC19579b event, Map baseParams) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(baseParams, "baseParams");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(baseParams);
        linkedHashMap.putAll(event.mo48054a());
        event.mo62598b();
        m62153f().reportEvent(event.mo48055c(), linkedHashMap);
    }

    @Override // o60.InterfaceC19580c
    /* renamed from: c */
    public void mo62152c(AbstractC20388a error, Map baseParams) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(baseParams, "baseParams");
        m62153f().reportError(AbstractC20678a.m66166a(error), new JSONObject(baseParams).toString(), error.mo65280b());
    }

    /* renamed from: f */
    public final IReporter m62153f() {
        Object value = this.f56897a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (IReporter) value;
    }
}
