package fj;

import com.alibaba.aliexpress.masonry.track.TrackUtil;
import java.util.Properties;
import kotlin.Unit;
import p326j9.AbstractC17461k;

/* renamed from: fj.a */
/* loaded from: classes.dex */
public final class C14503a {

    /* renamed from: a */
    public static final C14503a f42880a = new C14503a();

    /* renamed from: b */
    public static final Object f42881b = new Object();

    /* renamed from: a */
    public final void m51046a(String str) {
        synchronized (f42881b) {
            f42880a.m51047b(str, "");
            Unit unit = Unit.INSTANCE;
        }
    }

    /* renamed from: b */
    public final void m51047b(String str, String str2) {
        AbstractC17461k.m57049f("diamond_monitor_flow", str + " " + str2);
        try {
            TrackUtil.commitEvent(str, new Properties());
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    public final void m51048c() {
        m51046a("diamond_monitor_flow_start");
    }
}
