package com.aliexpress.aer.legacy.channel;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.aliexpress.aer.legacy.channel.s */
/* loaded from: classes.dex */
public abstract class AbstractC5647s {

    /* renamed from: a */
    public static final List f19290a;

    static {
        ArrayList arrayList = new ArrayList();
        f19290a = arrayList;
        arrayList.add(new C5641m());
        arrayList.add(new C5652x());
        arrayList.add(new C5642n());
    }

    /* renamed from: a */
    public static void m22678a(String str) throws ChannelNotValidException {
        if (str != null) {
            Iterator it = f19290a.iterator();
            while (it.hasNext()) {
                if (str.equals(((AbstractC5645q) it.next()).mo22674c())) {
                    C5632d.m22646e("PreInstalledConfig", "valid preinstalled channel", new Object[0]);
                    return;
                }
            }
        }
        C5632d.m22646e("PreInstalledConfig", "Invalid preinstalled channel", new Object[0]);
        throw new ChannelNotValidException("Invalid preinstalled channel");
    }

    /* renamed from: b */
    public static final List m22679b() {
        return f19290a;
    }
}
