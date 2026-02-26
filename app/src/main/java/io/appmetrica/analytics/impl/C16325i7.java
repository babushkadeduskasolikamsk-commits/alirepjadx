package io.appmetrica.analytics.impl;

import android.content.Context;
import android.location.Location;
import android.net.ConnectivityManager;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.i7 */
/* loaded from: classes6.dex */
public final class C16325i7 {

    /* renamed from: a */
    public final Context f47880a;

    /* renamed from: b */
    public final int f47881b;

    /* renamed from: c */
    public final C15862P8 f47882c;

    /* renamed from: d */
    public final C16676w8 f47883d;

    /* renamed from: e */
    public final C16193d0 f47884e;

    /* renamed from: f */
    public final C15618F8 f47885f;

    /* renamed from: g */
    public final C16400l7 f47886g;

    /* renamed from: h */
    public final C15954T5 f47887h;

    public C16325i7(Context context, C16112Zj c16112Zj, int i11, C15862P8 c15862p8, C16676w8 c16676w8, C16193d0 c16193d0, C15618F8 c15618f8, C16400l7 c16400l7) {
        this.f47880a = context;
        this.f47881b = i11;
        this.f47882c = c15862p8;
        this.f47883d = c16676w8;
        this.f47884e = c16193d0;
        this.f47885f = c15618f8;
        this.f47886g = c16400l7;
        this.f47887h = c16676w8.f48810a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static String m54948b() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C16615tm c16615tmM54880y = C16278ga.f47728C.m54880y();
        C16300h7 c16300h7 = new C16300h7(objectRef);
        synchronized (c16615tmM54880y) {
            c16615tmM54880y.f48654b.mo54376a(c16300h7);
        }
        return (String) objectRef.element;
    }

    /* renamed from: a */
    public final C16225e7 m54949a() throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        C15708In c15708In;
        Location location;
        Integer numValueOf = Integer.valueOf(this.f47887h.f46871e);
        String name = this.f47887h.getName();
        String value = this.f47887h.getValue();
        C15862P8 c15862p8 = this.f47882c;
        int i11 = this.f47881b;
        C16741yn c16741yn = c15862p8.f46657a.f46733a;
        synchronized (c16741yn) {
            jSONObjectOptJSONObject = c16741yn.f48915a.m55623a().optJSONObject("numbers_of_type");
        }
        long jOptLong = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optLong(String.valueOf(i11)) : 0L;
        c15862p8.f46657a.m54145a(i11, 1 + jOptLong);
        Long lValueOf = Long.valueOf(jOptLong);
        C16400l7 c16400l7 = this.f47886g;
        C15798Mg c15798Mg = c16400l7.f48083a;
        Location location2 = c15798Mg.f46522e;
        if (location2 != null) {
            int i12 = C15708In.f46301b;
            Location location3 = new Location(location2);
            String provider = location3.getProvider();
            location3.setProvider("");
            c15708In = new C15708In(location3, provider);
        } else {
            c15708In = (!c15798Mg.f46521d || (location = C16278ga.f47728C.m54865j().getLocation()) == null) ? null : new C15708In(new Location(location), "");
        }
        boolean z11 = c16400l7.f48083a.f46521d;
        Double dValueOf = c15708In != null ? Double.valueOf(c15708In.getLatitude()) : null;
        Double dValueOf2 = c15708In != null ? Double.valueOf(c15708In.getLongitude()) : null;
        Long lValueOf2 = c15708In != null ? Long.valueOf(c15708In.getTime()) : null;
        Integer numValueOf2 = c15708In != null ? Integer.valueOf((int) c15708In.getAccuracy()) : null;
        C16350j7 c16350j7 = new C16350j7(Boolean.valueOf(z11), dValueOf2, dValueOf, c15708In != null ? Integer.valueOf((int) c15708In.getAltitude()) : null, c15708In != null ? Integer.valueOf((int) c15708In.getBearing()) : null, numValueOf2, c15708In != null ? Integer.valueOf((int) c15708In.getSpeed()) : null, lValueOf2, c15708In != null ? c15708In.getProvider() : null, c15708In != null ? c15708In.f46302a : null);
        String str = this.f47887h.f46869c;
        C16193d0 c16193d0 = this.f47884e;
        String str2 = c16193d0.f47497a;
        Long lValueOf3 = Long.valueOf(c16193d0.f47498b);
        Integer numValueOf3 = Integer.valueOf(this.f47887h.f46873g);
        Context context = this.f47880a;
        SafePackageManager safePackageManager = AbstractC16157be.f47389a;
        Integer num = (Integer) AbstractC16157be.f47392d.m55208a((EnumC16131ae) SystemServiceUtils.accessSystemServiceSafelyOrDefault((ConnectivityManager) context.getSystemService("connectivity"), "getting connection type", "ConnectivityManager", EnumC16131ae.UNDEFINED, new C16106Zd()));
        num.intValue();
        String strM54948b = m54948b();
        EnumC15593E8 enumC15593E8 = this.f47883d.f48811b;
        C15954T5 c15954t5 = this.f47887h;
        return new C16225e7(numValueOf, name, value, lValueOf, c16350j7, str, str2, lValueOf3, numValueOf3, num, strM54948b, enumC15593E8, c15954t5.f46874h, c15954t5.f46877k, c15954t5.f46878l, c15954t5.f46880n, c15954t5.f46881o, this.f47885f.fromModel(c15954t5.f46882p));
    }

    public /* synthetic */ C16325i7(Context context, C16112Zj c16112Zj, int i11, C15862P8 c15862p8, C16676w8 c16676w8, C15798Mg c15798Mg, C16193d0 c16193d0) {
        this(context, c16112Zj, i11, c15862p8, c16676w8, c16193d0, new C15618F8(), new C16400l7(c15798Mg));
    }
}
