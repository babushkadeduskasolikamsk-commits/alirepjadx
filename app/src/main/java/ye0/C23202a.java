package ye0;

import android.text.TextUtils;
import anet.channel.AbstractC3018e;
import bb0.InterfaceC3343b;
import com.alibaba.aliexpress.gundam.ocean.netscene.AbstractC4077e;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.aliexpress.gundam.ocean.netscene.InterfaceC4079g;
import com.aliexpress.aer.core.analytics.aer.page.AbstractC4750c;
import com.aliexpress.aer.core.firebase.utils.FirebaseMtopTracker;
import dk.C14059a;
import fb0.InterfaceC14463a;
import java.util.LinkedList;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mtopsdk.mtop.intf.Mtop;
import p035b7.C3316g;
import p374ku.C18780e;
import pe.C20167d;
import ru.aliexpress.mtop_router.filter.C21022a;
import ru.aliexpress.mtop_router.filter.CustomHeadersFilter;

/* renamed from: ye0.a */
/* loaded from: classes3.dex */
public final class C23202a implements InterfaceC4079g {

    /* renamed from: a */
    public static final a f69145a = new a(null);

    /* renamed from: b */
    public static volatile boolean f69146b;

    /* renamed from: ye0.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.InterfaceC4079g
    /* renamed from: a */
    public boolean mo17139a(AbstractC4077e scene) {
        String str;
        String str2;
        FirebaseMtopTracker.NetworkType networkTypeValueOf;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (C18780e.m60429b().m60430a().mo30726d()) {
            m73526f();
        }
        if (scene instanceof GdmOceanNetScene) {
            GdmOceanNetScene gdmOceanNetScene = (GdmOceanNetScene) scene;
            String mtopApiName = gdmOceanNetScene.getMtopApiName();
            if (mtopApiName == null) {
                mtopApiName = gdmOceanNetScene.getApiName();
            }
            String mtopApiVersion = gdmOceanNetScene.getMtopApiVersion();
            if (mtopApiVersion == null) {
                mtopApiVersion = gdmOceanNetScene.getApiVersion();
            }
            C23203b c23203b = C23203b.f69147a;
            Intrinsics.checkNotNull(mtopApiName);
            Intrinsics.checkNotNull(mtopApiVersion);
            C23205d c23205dM73528b = c23203b.m73528b(mtopApiName, mtopApiVersion);
            if (c23205dM73528b != null) {
                if (!TextUtils.isEmpty(c23205dM73528b.m73536a())) {
                    gdmOceanNetScene.setMtopApiName(c23205dM73528b.m73536a());
                    gdmOceanNetScene.setApiName(c23205dM73528b.m73536a());
                }
                if (!TextUtils.isEmpty(c23205dM73528b.m73538c())) {
                    gdmOceanNetScene.setMtopApiVersion(c23205dM73528b.m73538c());
                    gdmOceanNetScene.setApiVersion(c23205dM73528b.m73538c());
                }
                if (!TextUtils.isEmpty(c23205dM73528b.m73537b()) && Intrinsics.areEqual(m73525e(), "ONLINE")) {
                    gdmOceanNetScene.setHost(c23205dM73528b.m73537b());
                }
            }
            str = mtopApiName;
            str2 = mtopApiVersion;
        } else {
            str = null;
            str2 = null;
        }
        String strM17131a = scene.f13900rr.f13893a.m17131a("NETWORK_TYPE");
        if (strM17131a == null || (networkTypeValueOf = FirebaseMtopTracker.NetworkType.valueOf(strM17131a)) == null) {
            networkTypeValueOf = FirebaseMtopTracker.NetworkType.UNDEFINED;
        }
        FirebaseMtopTracker.NetworkType networkType = networkTypeValueOf;
        String url = scene.getUrl();
        String strM75816getChinaNameimpl = C20167d.m75816getChinaNameimpl(AbstractC4750c.m19865a().m19817g());
        Map mapM17133c = scene.f13900rr.f13893a.m17133c();
        Intrinsics.checkNotNullExpressionValue(mapM17133c, "getParam(...)");
        FirebaseMtopTracker.m20305a(url, str, str2, networkType, strM75816getChinaNameimpl, mapM17133c);
        return false;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.InterfaceC4079g
    /* renamed from: b */
    public boolean mo17140b(AbstractC4077e scene, C3316g c3316g) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return false;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.InterfaceC4079g
    /* renamed from: c */
    public boolean mo17141c(AbstractC4077e scene, Object obj) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return false;
    }

    /* renamed from: d */
    public final void m73524d(InterfaceC14463a interfaceC14463a, InterfaceC3343b interfaceC3343b) throws IllegalAccessException, IllegalArgumentException {
        Object obj = AbstractC23204c.m73534a(interfaceC14463a.getClass(), "beforeFilters", true).get(interfaceC14463a);
        LinkedList linkedList = obj instanceof LinkedList ? (LinkedList) obj : null;
        if (linkedList != null && linkedList.size() >= 2) {
            linkedList.add(linkedList.size() - 2, interfaceC3343b);
        }
    }

    /* renamed from: e */
    public final String m73525e() {
        String strM49710g = C14059a.m49704b().m49710g("app_switch_config", "ONLINE");
        Intrinsics.checkNotNullExpressionValue(strM49710g, "getString(...)");
        return strM49710g;
    }

    /* renamed from: f */
    public final synchronized void m73526f() {
        try {
            Result.Companion companion = Result.INSTANCE;
        } finally {
        }
        if (f69146b) {
            return;
        }
        InterfaceC14463a interfaceC14463a = Mtop.instance("INNER", AbstractC3018e.m14179c(), AbstractC3018e.m14182f()).m61607h().f56974K;
        if (interfaceC14463a == null) {
            return;
        }
        m73524d(interfaceC14463a, C21022a.f62355a);
        m73524d(interfaceC14463a, CustomHeadersFilter.f62352a);
        f69146b = true;
        Result.m74317constructorimpl(Unit.INSTANCE);
    }
}
