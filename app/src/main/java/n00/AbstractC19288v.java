package n00;

import android.os.StrictMode;

/* renamed from: n00.v */
/* loaded from: classes5.dex */
public abstract class AbstractC19288v {
    /* renamed from: a */
    public static StrictMode.VmPolicy m61954a() {
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        if (AbstractC19281o.m61940i()) {
            StrictMode.setVmPolicy(AbstractC19287u.m61953a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
        }
        return vmPolicy;
    }
}
