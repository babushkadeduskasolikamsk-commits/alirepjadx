package eg0;

import android.content.Context;
import android.location.Criteria;
import android.location.LocationManager;

/* renamed from: eg0.e */
/* loaded from: classes6.dex */
public final class C14245e implements InterfaceC14244d {
    public C14245e(Context context) {
        LocationManager locationManager = (LocationManager) context.getSystemService("location");
        Criteria criteria = new Criteria();
        criteria.setCostAllowed(false);
        if (locationManager == null) {
            return;
        }
        locationManager.getProviders(criteria, false);
    }
}
