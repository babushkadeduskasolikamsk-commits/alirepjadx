package com.aliexpress.aer.core.mixer.experimental.view.functions;

import com.aliexpress.aer.core.mixer.experimental.view.C5020d0;
import com.aliexpress.aer.core.mixer.experimental.view.InterfaceC5091o0;
import com.aliexpress.aer.core.navigation.presenter.C5140c;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5175j;
import com.fusion.functions.InterfaceC8684c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18803m;
import kw.InterfaceC18801k;
import p219fg.AbstractC14487f;
import p364kf.C17759a;

/* renamed from: com.aliexpress.aer.core.mixer.experimental.view.functions.d */
/* loaded from: classes.dex */
public final class C5029d implements InterfaceC8684c {

    /* renamed from: a */
    public final InterfaceC5091o0 f17756a;

    /* renamed from: b */
    public final InterfaceC5175j f17757b;

    public C5029d(InterfaceC5091o0 interfaceC5091o0, InterfaceC5175j presenterProvider) {
        Intrinsics.checkNotNullParameter(presenterProvider, "presenterProvider");
        this.f17756a = interfaceC5091o0;
        this.f17757b = presenterProvider;
    }

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public InterfaceC18801k mo20860a(InterfaceC8684c.a args, InterfaceC8684c.b uiController) {
        List listMo20759e;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        if (C17759a.m57808F0()) {
            List listM20989a = this.f17757b.mo20627C0().mo20999h().m20989a();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listM20989a, 10));
            Iterator it = listM20989a.iterator();
            while (it.hasNext()) {
                arrayList.add(AbstractC14487f.m50987a((C5140c) it.next()));
            }
            return AbstractC18803m.m60500a(arrayList);
        }
        InterfaceC5091o0 interfaceC5091o0 = this.f17756a;
        if (interfaceC5091o0 == null || (listMo20759e = interfaceC5091o0.mo20759e()) == null) {
            return null;
        }
        List list = listMo20759e;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((C5020d0) it2.next()).m20836a());
        }
        return AbstractC18803m.m60500a(arrayList2);
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return "getBackstackEntries";
    }
}
