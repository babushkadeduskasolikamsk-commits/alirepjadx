package com.p125uc.sandboxExport.helper;

import android.os.Process;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import java.lang.reflect.Method;

/* renamed from: com.uc.sandboxExport.helper.b */
/* loaded from: classes5.dex */
public final class C13072b {

    /* renamed from: a */
    private static boolean f38773a = false;

    /* renamed from: b */
    private static boolean f38774b = false;

    /* renamed from: c */
    private static final Object f38775c = new Object();

    /* renamed from: a */
    public static boolean m46829a() {
        if (!f38774b) {
            synchronized (f38775c) {
                try {
                    if (!f38774b) {
                        f38773a = m46830b();
                        f38774b = true;
                    }
                } finally {
                }
            }
        }
        return f38773a;
    }

    /* renamed from: b */
    private static boolean m46830b() {
        try {
            Method declaredMethod = Process.class.getDeclaredMethod("isIsolated", null);
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
                Object objInvoke = declaredMethod.invoke(null, null);
                if (objInvoke != null && (objInvoke instanceof Boolean)) {
                    return ((Boolean) objInvoke).booleanValue();
                }
            }
        } catch (Throwable unused) {
        }
        int iMyUid = Process.myUid() % SnsAuthErrorInfo.Huawei.GET_AUTH_FAILED;
        return iMyUid >= 99000 && iMyUid <= 99999;
    }
}
