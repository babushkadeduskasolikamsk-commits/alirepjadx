package cc0;

import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.util.TBSdkLog;
import org.android.agoo.common.AgooConstants;
import vb0.InterfaceC22479b;

/* renamed from: cc0.b */
/* loaded from: classes3.dex */
public abstract class AbstractC3655b {

    /* renamed from: a */
    public static volatile InterfaceC22479b f12507a;

    /* renamed from: b */
    public static volatile AtomicBoolean f12508b = new AtomicBoolean(false);

    /* renamed from: a */
    public static void m15849a(String str, String str2, String str3) {
        if (f12507a == null) {
            return;
        }
        if (f12508b.compareAndSet(false, true)) {
            m15850b();
        }
        HashMap map = new HashMap();
        map.put("type", str);
        map.put("errorcode", str2);
        map.put(AgooConstants.MESSAGE_FLAG, str3);
        if (f12507a != null) {
            f12507a.mo71756a("mtopsdk", "signException", map, null);
        }
    }

    /* renamed from: b */
    public static void m15850b() {
        HashSet hashSet = new HashSet();
        hashSet.add("type");
        hashSet.add("errorcode");
        hashSet.add(AgooConstants.MESSAGE_FLAG);
        if (f12507a != null) {
            f12507a.mo71757b("mtopsdk", "signException", hashSet, null, false);
        }
    }

    /* renamed from: c */
    public static void m15851c(InterfaceC22479b interfaceC22479b) {
        f12507a = interfaceC22479b;
        TBSdkLog.m61550h("mtopsdk.SignStatistics", "set IUploadStats =" + interfaceC22479b);
    }
}
