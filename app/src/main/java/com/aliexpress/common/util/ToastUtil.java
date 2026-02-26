package com.aliexpress.common.util;

import android.content.Context;
import android.text.TextUtils;
import android.widget.Toast;

/* loaded from: classes4.dex */
public abstract class ToastUtil {

    public enum ToastType {
        INFO("toast_info"),
        ERROR("toast_error"),
        FATAL("toast_fatal");

        String iconName;

        ToastType(String str) {
            this.iconName = str;
        }

        public String getIconName() {
            return this.iconName;
        }
    }

    /* renamed from: a */
    public static void m29423a(Context context, String str, int i11) {
        Toast toastMakeText;
        if (TextUtils.isEmpty(str) || context == null || (toastMakeText = Toast.makeText(context.getApplicationContext(), str, i11)) == null) {
            return;
        }
        toastMakeText.show();
    }

    /* renamed from: b */
    public static void m29424b(Context context, String str, ToastType toastType, int i11) {
        Toast toastMakeText;
        if (TextUtils.isEmpty(str) || context == null || (toastMakeText = Toast.makeText(context.getApplicationContext(), str, i11)) == null) {
            return;
        }
        toastMakeText.show();
    }

    /* renamed from: c */
    public static void m29425c(Context context, int i11, ToastType toastType) {
        m29424b(context, context.getResources().getString(i11), toastType, 1);
    }

    /* renamed from: d */
    public static void m29426d(Context context, int i11, ToastType toastType) {
        m29424b(context, context.getResources().getString(i11), toastType, 0);
    }

    /* renamed from: e */
    public static void m29427e(Context context, String str, ToastType toastType) {
        m29424b(context, str, toastType, 0);
    }
}
