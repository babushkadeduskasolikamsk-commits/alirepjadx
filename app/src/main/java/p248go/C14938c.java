package p248go;

import android.app.Activity;
import android.location.Location;
import android.location.LocationManager;
import android.os.Bundle;
import androidx.core.app.AbstractC1528b;
import androidx.core.content.ContextCompat;
import com.aliexpress.aer.webview.data.pojo.LocationError;
import com.aliexpress.aer.webview.data.pojo.LocationResult;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.C18451o;
import kotlinx.coroutines.InterfaceC18443m;
import p665v2.AbstractC22331a;
import p665v2.InterfaceC22332b;

/* renamed from: go.c */
/* loaded from: classes4.dex */
public final class C14938c implements InterfaceC14937b, InterfaceC22332b, AbstractC1528b.h {

    /* renamed from: e */
    public static final a f44092e = new a(null);

    /* renamed from: f */
    public static final String[] f44093f = {"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"};

    /* renamed from: a */
    public final Activity f44094a;

    /* renamed from: b */
    public LocationManager f44095b;

    /* renamed from: c */
    public InterfaceC18443m f44096c;

    /* renamed from: d */
    public boolean f44097d;

    /* renamed from: go.c$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C14938c(Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f44094a = context;
        Object systemService = context.getSystemService("location");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.location.LocationManager");
        this.f44095b = (LocationManager) systemService;
    }

    @Override // p248go.InterfaceC14937b
    /* renamed from: a */
    public Object mo52295a(Continuation continuation) {
        C18451o c18451o = new C18451o(IntrinsicsKt.intercepted(continuation), 1);
        c18451o.m59156I();
        this.f44096c = c18451o;
        this.f44097d = true;
        if (!m52303i()) {
            AbstractC1528b.m6729x(m52304j(), f44093f, 1666);
        } else if (m52305k()) {
            m52308n();
        } else {
            m52306l(new LocationResult.Error(LocationError.DISABLED));
        }
        Object objM59153B = c18451o.m59153B();
        if (objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objM59153B;
    }

    /* renamed from: i */
    public final boolean m52303i() {
        String[] strArr = f44093f;
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(Integer.valueOf(ContextCompat.m6897a(this.f44094a, str)));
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

    /* renamed from: j */
    public final Activity m52304j() {
        return this.f44094a;
    }

    /* renamed from: k */
    public final boolean m52305k() {
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{"gps", "network"});
        if ((listListOf instanceof Collection) && listListOf.isEmpty()) {
            return false;
        }
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            if (this.f44095b.isProviderEnabled((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: l */
    public final void m52306l(LocationResult locationResult) {
        InterfaceC18443m interfaceC18443m = this.f44096c;
        if (interfaceC18443m == null || interfaceC18443m.isActive()) {
            InterfaceC18443m interfaceC18443m2 = this.f44096c;
            if (interfaceC18443m2 != null) {
                interfaceC18443m2.resumeWith(Result.m74317constructorimpl(locationResult));
            }
            this.f44096c = null;
        }
    }

    /* renamed from: m */
    public final void m52307m(boolean z11) {
        if (this.f44097d) {
            if (z11) {
                m52308n();
            } else {
                m52306l(new LocationResult.Error(LocationError.DENIED));
            }
        }
    }

    /* renamed from: n */
    public final void m52308n() {
        if (!m52303i()) {
            m52306l(new LocationResult.Error(LocationError.DENIED));
        } else {
            this.f44095b.requestLocationUpdates("gps", 20000L, 30.0f, this);
            this.f44095b.requestLocationUpdates("network", 20000L, 30.0f, this);
        }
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

    @Override // androidx.core.app.AbstractC1528b.h
    public void onRequestPermissionsResult(int i11, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        if (i11 != 1666) {
            return;
        }
        if (!m52305k()) {
            m52306l(new LocationResult.Error(LocationError.DISABLED));
            return;
        }
        int length = grantResults.length;
        boolean z11 = false;
        int i12 = 0;
        while (true) {
            if (i12 >= length) {
                break;
            }
            if (grantResults[i12] == 0) {
                z11 = true;
                break;
            }
            i12++;
        }
        m52307m(z11);
    }

    @Override // android.location.LocationListener
    public /* synthetic */ void onStatusChanged(String str, int i11, Bundle bundle) {
        AbstractC22331a.m71235e(this, str, i11, bundle);
    }

    @Override // android.location.LocationListener
    public void onLocationChanged(Location androidLocation) {
        Intrinsics.checkNotNullParameter(androidLocation, "androidLocation");
        m52306l(new LocationResult.Success(new com.aliexpress.aer.webview.data.pojo.Location(androidLocation)));
        this.f44095b.removeUpdates(this);
    }
}
