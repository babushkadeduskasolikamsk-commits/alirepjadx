package com.p129ut.mini.core;

import java.util.Map;
import p244g9.C14789g;
import p326j9.AbstractC17461k;
import p773y8.AbstractC23155c;
import p808z8.C23364o;

/* loaded from: classes5.dex */
public class UTLogTransferMain {
    private static UTLogTransferMain s_instance = new UTLogTransferMain();
    public C14789g mMonitor = new C14789g();

    private UTLogTransferMain() {
    }

    public static UTLogTransferMain getInstance() {
        return s_instance;
    }

    public void transferLog(Map<String, String> map) {
        if (map != null) {
            try {
                if (C23364o.m73964e().m73967g(map)) {
                    AbstractC23155c.m73325a(map);
                } else {
                    AbstractC17461k.m57056m("log discard", "aLogMap", map);
                }
            } catch (Throwable th2) {
                AbstractC17461k.m57051h(null, th2, new Object[0]);
            }
        }
    }
}
