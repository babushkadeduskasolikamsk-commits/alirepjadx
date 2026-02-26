package t30;

import i50.AbstractC15320d;
import i50.AbstractC15321e;
import i50.InterfaceC15322f;
import java.util.ArrayList;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import w30.AbstractC22640j;
import w30.C22646p;

/* renamed from: t30.e */
/* loaded from: classes5.dex */
public final class C21732e implements InterfaceC15322f {

    /* renamed from: a */
    public final C22646p f64146a;

    public C21732e(C22646p userMetadata) {
        Intrinsics.checkNotNullParameter(userMetadata, "userMetadata");
        this.f64146a = userMetadata;
    }

    @Override // i50.InterfaceC15322f
    /* renamed from: a */
    public void mo53307a(AbstractC15321e rolloutsState) {
        Intrinsics.checkNotNullParameter(rolloutsState, "rolloutsState");
        C22646p c22646p = this.f64146a;
        Set<AbstractC15320d> setMo53304b = rolloutsState.mo53304b();
        Intrinsics.checkNotNullExpressionValue(setMo53304b, "rolloutsState.rolloutAssignments");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(setMo53304b, 10));
        for (AbstractC15320d abstractC15320d : setMo53304b) {
            arrayList.add(AbstractC22640j.m72133b(abstractC15320d.mo53295d(), abstractC15320d.mo53293b(), abstractC15320d.mo53294c(), abstractC15320d.mo53297f(), abstractC15320d.mo53296e()));
        }
        c22646p.m72156r(arrayList);
        C21734g.m69545f().m69547b("Updated Crashlytics Rollout State");
    }
}
