package kf0;

import android.os.Bundle;
import hh0.AbstractC15131a;
import java.util.ArrayList;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import ru.mail.libverify.p580n.EnumC21175a;
import ru.mail.libverify.p580n.InterfaceC21178d;
import ru.p590ok.tracer.lite.crash.report.TracerCrashReportLite;

/* renamed from: kf0.a */
/* loaded from: classes6.dex */
public final class C17762a implements InterfaceC21178d {

    /* renamed from: a */
    public final TracerCrashReportLite f52749a;

    public C17762a(TracerCrashReportLite tracerCrashReportLite) {
        this.f52749a = tracerCrashReportLite;
    }

    @Override // ru.mail.libverify.p580n.InterfaceC21178d
    /* renamed from: a */
    public final void mo57886a(Throwable th2, boolean z11) {
        try {
            this.f52749a.m68472g(th2, "Libverify_".concat(z11 ? "SilentException" : "FatalException"));
        } catch (Throwable th3) {
            AbstractC15131a.m52858g("FirebaseEventSender", "sendError", th3);
        }
    }

    @Override // ru.mail.libverify.p580n.InterfaceC21178d
    /* renamed from: b */
    public final void mo57887b(EnumC21175a enumC21175a, Bundle bundle) {
        try {
            Set<String> setKeySet = bundle.keySet();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(setKeySet, 10));
            for (String str : setKeySet) {
                arrayList.add(str + '=' + bundle.get(str));
            }
            this.f52749a.m68471f(enumC21175a.name() + ' ' + arrayList);
        } catch (Throwable th2) {
            AbstractC15131a.m52858g("FirebaseEventSender", "sendLog", th2);
        }
    }
}
