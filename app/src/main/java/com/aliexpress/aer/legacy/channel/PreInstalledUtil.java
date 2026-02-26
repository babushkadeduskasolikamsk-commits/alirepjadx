package com.aliexpress.aer.legacy.channel;

import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class PreInstalledUtil {

    public enum GetChannelType {
        NORMAL,
        FRAUD_DETECTOR
    }

    /* renamed from: a */
    public static String m22637a() {
        return m22638b(GetChannelType.NORMAL);
    }

    /* renamed from: b */
    public static String m22638b(GetChannelType getChannelType) {
        C5632d.m22646e("PreInstalledUtil", "getPreInstalledChannel type: " + getChannelType, new Object[0]);
        Iterator it = AbstractC5647s.m22679b().iterator();
        String strMo22661e = null;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            strMo22661e = ((AbstractC5645q) it.next()).mo22661e();
            if (strMo22661e != null && !strMo22661e.trim().isEmpty()) {
                C5632d.m22646e("PreInstalledUtil", "preinstalled channel: " + strMo22661e, new Object[0]);
                break;
            }
        }
        C5632d.m22646e("PreInstalledUtil", "getPreInstalledChannel channel: " + strMo22661e, new Object[0]);
        return strMo22661e;
    }
}
