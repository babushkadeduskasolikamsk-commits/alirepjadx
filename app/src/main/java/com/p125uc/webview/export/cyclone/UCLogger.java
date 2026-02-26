package com.p125uc.webview.export.cyclone;

import android.util.Pair;
import java.util.ArrayList;

@Constant
/* loaded from: classes5.dex */
public class UCLogger {
    private static ArrayList<Pair<Pair<String, String>, UCLogger>> sCachedLoggers;
    private int mLevel;
    private String mTag;

    private UCLogger(String str, String str2) {
        this.mLevel = getLogLevel(str);
        this.mTag = str2;
    }

    public static UCLogger create(String str, String str2) {
        if (Log.enabled()) {
            return new UCLogger(str, str2);
        }
        return null;
    }

    public static int createToken(String str, String str2) {
        if (sCachedLoggers == null) {
            synchronized (UCLogger.class) {
                try {
                    if (sCachedLoggers == null) {
                        sCachedLoggers = new ArrayList<>(20);
                    }
                } finally {
                }
            }
        }
        try {
            synchronized (sCachedLoggers) {
                try {
                    size = sCachedLoggers.add(new Pair<>(new Pair(str, str2), create(str, str2))) ? sCachedLoggers.size() - 1 : -1;
                } finally {
                }
            }
            return size;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return size;
        }
    }

    public static boolean enable(String str, String str2) {
        return Log.enabled();
    }

    private int getLogLevel(String str) {
        str.getClass();
        switch (str) {
            case "e":
                return 3;
            case "i":
                return 1;
            case "w":
                return 2;
            default:
                return 0;
        }
    }

    public static boolean print(int i11, String str, Throwable... thArr) {
        UCLogger uCLogger;
        if (i11 < 0 || !Log.enabled() || (uCLogger = (UCLogger) sCachedLoggers.get(i11).second) == null) {
            return false;
        }
        uCLogger.print(str, thArr);
        return true;
    }

    public void print(String str, Throwable... thArr) {
        Throwable th2;
        if (Log.enabled()) {
            if (thArr == null || thArr.length <= 0 || (th2 = thArr[0]) == null) {
                th2 = null;
            }
            Log.print(this.mLevel, this.mTag, str, th2);
        }
    }
}
