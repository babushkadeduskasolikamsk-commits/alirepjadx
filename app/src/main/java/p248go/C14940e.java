package p248go;

import android.location.Location;
import android.location.LocationManager;
import android.os.Bundle;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.view.result.AbstractC0467d;
import androidx.view.result.InterfaceC0464a;
import com.aliexpress.aer.webview.data.pojo.LocationError;
import com.aliexpress.aer.webview.data.pojo.LocationResult;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.C18451o;
import kotlinx.coroutines.InterfaceC18443m;
import p350k0.C17623f;
import p665v2.AbstractC22331a;
import p665v2.InterfaceC22332b;

/* renamed from: go.e */
/* loaded from: classes4.dex */
public final class C14940e implements InterfaceC14937b, InterfaceC22332b {

    /* renamed from: f */
    public static final a f44099f = new a(null);

    /* renamed from: g */
    public static final String[] f44100g = {"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"};

    /* renamed from: a */
    public final Fragment f44101a;

    /* renamed from: b */
    public final Lazy f44102b;

    /* renamed from: c */
    public InterfaceC18443m f44103c;

    /* renamed from: d */
    public boolean f44104d;

    /* renamed from: e */
    public final AbstractC0467d f44105e;

    /* renamed from: go.e$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: go.e$b */
    public /* synthetic */ class b implements InterfaceC0464a, FunctionAdapter {
        public b() {
        }

        @Override // androidx.view.result.InterfaceC0464a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void mo1255a(Map p02) {
            Intrinsics.checkNotNullParameter(p02, "p0");
            C14940e.this.m52326r(p02);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC0464a) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return new FunctionReferenceImpl(1, C14940e.this, C14940e.class, "onRequestPermissionsResult", "onRequestPermissionsResult(Ljava/util/Map;)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    public C14940e(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.f44101a = fragment;
        this.f44102b = LazyKt.lazy(new Function0() { // from class: go.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C14940e.m52321o(this.f44098a);
            }
        });
        AbstractC0467d abstractC0467dMo1131M0 = fragment.mo1131M0(new C17623f(), new b());
        Intrinsics.checkNotNullExpressionValue(abstractC0467dMo1131M0, "registerForActivityResult(...)");
        this.f44105e = abstractC0467dMo1131M0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public final boolean m52319l() {
        String[] strArr = f44100g;
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(Integer.valueOf(ContextCompat.m6897a(this.f44101a.m9619r4(), str)));
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (((Number) it.next()).intValue() == 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public final boolean m52320n() {
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{"gps", "network"});
        if ((listListOf instanceof Collection) && listListOf.isEmpty()) {
            return false;
        }
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            if (m52325m().isProviderEnabled((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: o */
    public static final LocationManager m52321o(C14940e c14940e) {
        Object systemService = c14940e.f44101a.m9619r4().getSystemService("location");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.location.LocationManager");
        return (LocationManager) systemService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public final void m52322p(LocationResult locationResult) {
        InterfaceC18443m interfaceC18443m = this.f44103c;
        if (interfaceC18443m == null || interfaceC18443m.isActive()) {
            InterfaceC18443m interfaceC18443m2 = this.f44103c;
            if (interfaceC18443m2 != null) {
                interfaceC18443m2.resumeWith(Result.m74317constructorimpl(locationResult));
            }
            this.f44103c = null;
        }
    }

    /* renamed from: q */
    private final void m52323q(boolean z11) {
        if (this.f44104d) {
            if (z11) {
                m52324s();
            } else {
                m52322p(new LocationResult.Error(LocationError.DENIED));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public final void m52324s() {
        if (!m52319l()) {
            m52322p(new LocationResult.Error(LocationError.DENIED));
        } else {
            m52325m().requestLocationUpdates("gps", 20000L, 30.0f, this);
            m52325m().requestLocationUpdates("network", 20000L, 30.0f, this);
        }
    }

    @Override // p248go.InterfaceC14937b
    /* renamed from: a */
    public Object mo52295a(Continuation continuation) {
        C18451o c18451o = new C18451o(IntrinsicsKt.intercepted(continuation), 1);
        c18451o.m59156I();
        this.f44103c = c18451o;
        this.f44104d = true;
        if (!m52319l()) {
            this.f44105e.m1256a(f44100g);
        } else if (m52320n()) {
            m52324s();
        } else {
            m52322p(new LocationResult.Error(LocationError.DISABLED));
        }
        Object objM59153B = c18451o.m59153B();
        if (objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objM59153B;
    }

    /* renamed from: m */
    public final LocationManager m52325m() {
        return (LocationManager) this.f44102b.getValue();
    }

    @Override // android.location.LocationListener
    public /* synthetic */ void onFlushComplete(int i11) {
        AbstractC22331a.m71231a(this, i11);
    }

    @Override // android.location.LocationListener
    public /* synthetic */ void onLocationChanged(List list) {
        AbstractC22331a.m71232b(this, list);
    }

    @Override // android.location.LocationListener
    public /* synthetic */ void onProviderDisabled(String str) {
        AbstractC22331a.m71233c(this, str);
    }

    @Override // android.location.LocationListener
    public /* synthetic */ void onProviderEnabled(String str) {
        AbstractC22331a.m71234d(this, str);
    }

    @Override // android.location.LocationListener
    public /* synthetic */ void onStatusChanged(String str, int i11, Bundle bundle) {
        AbstractC22331a.m71235e(this, str, i11, bundle);
    }

    /* renamed from: r */
    public final void m52326r(Map map) {
        if (m52320n()) {
            m52323q(MapsKt.any(map));
        } else {
            m52322p(new LocationResult.Error(LocationError.DISABLED));
        }
    }

    @Override // android.location.LocationListener
    public void onLocationChanged(Location androidLocation) {
        Intrinsics.checkNotNullParameter(androidLocation, "androidLocation");
        m52322p(new LocationResult.Success(new com.aliexpress.aer.webview.data.pojo.Location(androidLocation)));
        m52325m().removeUpdates(this);
    }
}
