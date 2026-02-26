package com.aliexpress.module.traffic;

import com.adjust.sdk.Constants;
import com.aliexpress.module.traffic.service.constants.TrafficConstants;
import dk.C14059a;

/* renamed from: com.aliexpress.module.traffic.l */
/* loaded from: classes.dex */
public class C8116l {

    /* renamed from: a */
    public static volatile C8116l f24991a;

    /* renamed from: d */
    public static C8116l m30533d() {
        if (f24991a == null) {
            synchronized (C8116l.class) {
                try {
                    if (f24991a == null) {
                        f24991a = new C8116l();
                    }
                } finally {
                }
            }
        }
        return f24991a;
    }

    /* renamed from: a */
    public String m30534a() {
        String strM49710g = C14059a.m49704b().m49710g(TrafficConstants.TRAFFIC_AIDL_INSTALL_REFERRER, "");
        return strM49710g == null ? "" : strM49710g;
    }

    /* renamed from: b */
    public String m30535b() {
        String strM49710g = C14059a.m49704b().m49710g(TrafficConstants.TRAFFIC_BROADCAST_INSTALL_REFERRER, "");
        return strM49710g == null ? "" : strM49710g;
    }

    /* renamed from: c */
    public String m30536c() {
        String strM49710g = C14059a.m49704b().m49710g(Constants.REFERRER, "");
        return strM49710g == null ? "" : strM49710g;
    }

    /* renamed from: e */
    public void m30537e(String str) {
        C14059a.m49704b().m49714k(TrafficConstants.TRAFFIC_AIDL_INSTALL_REFERRER, str);
    }

    /* renamed from: f */
    public void m30538f(String str) {
        C14059a.m49704b().m49714k(TrafficConstants.TRAFFIC_BROADCAST_INSTALL_REFERRER, str);
    }

    /* renamed from: g */
    public void m30539g(String str, IReferrerManager$Source iReferrerManager$Source) {
        if (iReferrerManager$Source == IReferrerManager$Source.AIDL) {
            m30537e(str);
        } else if (iReferrerManager$Source == IReferrerManager$Source.BROADCAST) {
            m30538f(str);
        }
        C14059a.m49704b().m49714k(Constants.REFERRER, str);
    }
}
