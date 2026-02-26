package com.alibaba.one.android.sdk;

import android.app.Application;
import android.content.Context;
import java.util.HashMap;

/* loaded from: classes.dex */
public class OneMain {
    public static Context mContext;

    /* loaded from: classes4.dex */
    public interface UpdateListener {
        void onUpdated(int i11, int i12, String str);
    }

    public static void init(Application application, HashMap<String, Object> map) {
    }

    private static native void initNative(Context context);

    public static void initialize(Context context) {
        mContext = context;
        initNative(context);
    }

    public static Object play(int i11, int i12, int i13, Object obj) {
        try {
            if (mContext == null) {
                return null;
            }
            return playNative(i11, i12, i13, obj);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static native Object playNative(int i11, int i12, int i13, Object obj);
}
