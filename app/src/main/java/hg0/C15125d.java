package hg0;

import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import p315j$.util.DesugarTimeZone;
import ru.mail.libverify.p582o0.AbstractC21229m;
import ru.mail.libverify.p588t.InterfaceC21267y;
import ru.mail.verify.core.storage.InstanceConfig$PropertyType;

/* renamed from: hg0.d */
/* loaded from: classes6.dex */
public final class C15125d implements InterfaceC15123b {

    /* renamed from: a */
    public final InterfaceC21267y f44770a;

    public C15125d(InterfaceC21267y interfaceC21267y) {
        this.f44770a = interfaceC21267y;
    }

    @Override // hg0.InterfaceC15123b
    /* renamed from: a */
    public final void mo52849a(HashMap map) {
        Resources resources = this.f44770a.getContext().getResources();
        String stringProperty = this.f44770a.getStringProperty(InstanceConfig$PropertyType.ADVERTISING_ID);
        if (stringProperty == null || stringProperty.length() == 0) {
            stringProperty = null;
        }
        if (stringProperty != null) {
            map.put("advertising_id", stringProperty);
        }
        map.put("advertising_tracking_enabled", Boolean.valueOf(stringProperty != null));
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f44770a.getContext().getSystemService("connectivity")).getActiveNetworkInfo();
        map.put("connection_type", (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) ? "none" : activeNetworkInfo.getType() == 1 ? "wifi" : "mobile");
        map.put("device_id", this.f44770a.getStringProperty(InstanceConfig$PropertyType.SYSTEM_ID));
        map.put("device_width", this.f44770a.getStringProperty(InstanceConfig$PropertyType.SCREEN_WIDTH));
        map.put("device_height", this.f44770a.getStringProperty(InstanceConfig$PropertyType.SCREEN_HEIGHT));
        map.put("lang", AbstractC21229m.m68277g(this.f44770a.getCurrentLocale()));
        map.put(CommonUrlParts.OS_VERSION, this.f44770a.getStringProperty(InstanceConfig$PropertyType.OS_VERSION));
        map.put("timezone", new SimpleDateFormat("ZZZZ", Locale.getDefault()).format(Calendar.getInstance(DesugarTimeZone.getTimeZone("GMT"), Locale.getDefault()).getTime()));
        map.put("device_model", this.f44770a.getStringProperty(InstanceConfig$PropertyType.DEVICE_VENDOR) + ' ' + this.f44770a.getStringProperty(InstanceConfig$PropertyType.DEVICE_NAME));
        map.put("sim_mcc", Integer.valueOf(resources.getConfiguration().mcc));
        map.put("sim_mnc", Integer.valueOf(resources.getConfiguration().mnc));
        map.put("libverify_build", this.f44770a.getStringProperty(InstanceConfig$PropertyType.LIB_BUILD_NUMBER));
        map.put("libverify_version", this.f44770a.getStringProperty(InstanceConfig$PropertyType.LIB_VERSION_NUMBER));
        map.put("application", this.f44770a.getApplicationName());
    }
}
