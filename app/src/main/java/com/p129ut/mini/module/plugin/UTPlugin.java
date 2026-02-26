package com.p129ut.mini.module.plugin;

import java.util.Map;

/* loaded from: classes5.dex */
public abstract class UTPlugin {
    public static boolean isEventIDInRange(int[] iArr, int i11) {
        if (iArr != null) {
            if (iArr[0] == -1) {
                return true;
            }
            for (int i12 : iArr) {
                if (i12 == i11) {
                    return true;
                }
            }
        }
        return false;
    }

    public abstract int[] getAttentionEventIds();

    public String getPluginName() {
        return "";
    }

    public Map<String, String> onEventDispatch(String str, int i11, String str2, String str3, String str4) {
        return null;
    }

    public Map<String, String> onEventDispatch(String str, int i11, String str2, String str3, String str4, Map<String, String> map) {
        return onEventDispatch(str, i11, str2, str3, str4);
    }
}
