package f00;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.internal.TelemetryData;
import y00.AbstractC23088a;
import y00.AbstractC23090c;

/* renamed from: f00.a */
/* loaded from: classes5.dex */
public final class C14334a extends AbstractC23088a implements IInterface {
    public C14334a(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService");
    }

    /* renamed from: E2 */
    public final void m50569E2(TelemetryData telemetryData) {
        Parcel parcelM73057u = m73057u();
        AbstractC23090c.m73059b(parcelM73057u, telemetryData);
        m73056D2(1, parcelM73057u);
    }
}
