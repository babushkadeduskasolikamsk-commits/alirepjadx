package com.p118ta.utdid2.android.utils;

import android.os.Build;

/* loaded from: classes.dex */
public class BuildCompatUtils {
    public static boolean isAtLeastQ() {
        if (Build.VERSION.SDK_INT < 29) {
            String str = Build.VERSION.CODENAME;
            if (str.length() != 1 || str.charAt(0) < 'Q' || str.charAt(0) > 'Z') {
                return false;
            }
        }
        return true;
    }
}
