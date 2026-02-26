package com.p129ut.mini.internal;

import com.p129ut.mini.UTHitBuilders;
import java.util.Map;
import p326j9.AbstractC17472v;

/* loaded from: classes.dex */
public class UTOriginalCustomHitBuilder extends UTHitBuilders.UTHitBuilder {
    public UTOriginalCustomHitBuilder(String str, int i11, String str2, String str3, String str4, Map<String, String> map) {
        if (!AbstractC17472v.m57098f(str)) {
            super.setProperty(UTHitBuilders.UTHitBuilder.FIELD_PAGE, str);
        }
        super.setProperty(UTHitBuilders.UTHitBuilder.FIELD_EVENT_ID, "" + i11);
        if (!AbstractC17472v.m57098f(str2)) {
            super.setProperty(UTHitBuilders.UTHitBuilder.FIELD_ARG1, str2);
        }
        if (!AbstractC17472v.m57098f(str3)) {
            super.setProperty(UTHitBuilders.UTHitBuilder.FIELD_ARG2, str3);
        }
        if (!AbstractC17472v.m57098f(str4)) {
            super.setProperty(UTHitBuilders.UTHitBuilder.FIELD_ARG3, str4);
        }
        super.setProperties(map);
    }
}
