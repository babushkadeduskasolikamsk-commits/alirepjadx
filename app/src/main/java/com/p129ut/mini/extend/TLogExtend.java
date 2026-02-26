package com.p129ut.mini.extend;

import com.p129ut.mini.internal.LogAdapter;
import p326j9.AbstractC17461k;

/* loaded from: classes.dex */
public class TLogExtend {
    public static void registerTLog() {
        if (UTExtendSwitch.bTlogExtend) {
            AbstractC17461k.m57061r(new LogAdapter());
        }
    }
}
