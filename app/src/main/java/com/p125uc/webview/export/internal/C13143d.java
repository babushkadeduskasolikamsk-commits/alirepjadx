package com.p125uc.webview.export.internal;

import com.p125uc.webview.export.internal.interfaces.InvokeObject;
import com.p125uc.webview.export.internal.utility.Log;
import java.util.Arrays;

/* renamed from: com.uc.webview.export.internal.d */
/* loaded from: classes5.dex */
public class C13143d implements InvokeObject {

    /* renamed from: a */
    private static String f39059a = "d";

    /* renamed from: b */
    private static C13143d f39060b;

    /* renamed from: c */
    private InvokeObject f39061c;

    private C13143d(InvokeObject invokeObject) {
        this.f39061c = invokeObject;
        invokeObject.invoke(101, new Object[]{this});
    }

    /* renamed from: a */
    public static void m46976a(InvokeObject invokeObject) {
        if (f39060b == null) {
            f39060b = new C13143d(invokeObject);
        }
    }

    @Override // com.p125uc.webview.export.internal.interfaces.InvokeObject
    public Object invoke(int i11, Object[] objArr) {
        Log.m47241d(f39059a, "invoke.case.id: " + i11 + " params: " + Arrays.toString(objArr));
        if (i11 == 201) {
            if (objArr != null && objArr.length == 1) {
                int iIntValue = ((Integer) objArr[0]).intValue();
                Log.m47241d(f39059a, "onCoreClearRecord value: " + iIntValue);
            }
            return null;
        }
        if (i11 == 202 && objArr != null && objArr.length == 1) {
            boolean zBooleanValue = ((Boolean) objArr[0]).booleanValue();
            Log.m47241d(f39059a, "onProxySettingChanged value: " + zBooleanValue);
        }
        return null;
    }
}
