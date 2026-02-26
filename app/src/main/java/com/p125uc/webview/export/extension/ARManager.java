package com.p125uc.webview.export.extension;

import com.p125uc.webview.export.annotations.Api;
import com.p125uc.webview.export.extension.IARDetector;
import com.p125uc.webview.export.internal.p127uc.CoreFactory;
import com.p125uc.webview.export.internal.utility.ReflectionUtil;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;

@Api
/* loaded from: classes5.dex */
public abstract class ARManager implements IARDetector.ResultListener {

    /* renamed from: a */
    private static ARManager f38963a;

    /* renamed from: b */
    private static Method f38964b;

    public static ARManager getInstance() {
        if (f38963a == null) {
            try {
                ARManager aRManagerM47153g = CoreFactory.m47153g();
                f38963a = aRManagerM47153g;
                f38964b = ReflectionUtil.getMethod(aRManagerM47153g.getClass(), "invoke");
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return f38963a;
    }

    public void registerARDetector(String str, String str2) {
        ARManager aRManager = f38963a;
        if (aRManager == null) {
            return;
        }
        aRManager.registerARDetector(str, str2);
    }

    public void registerARDetector(String str, String str2, HashMap<String, String> map) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Method method;
        ARManager aRManager = f38963a;
        if (aRManager == null || (method = f38964b) == null) {
            return;
        }
        try {
            method.invoke(aRManager, 2, new Object[]{str, str2, map});
        } catch (IllegalAccessException e11) {
            e11.printStackTrace();
        } catch (RuntimeException e12) {
            e12.printStackTrace();
        } catch (InvocationTargetException e13) {
            e13.printStackTrace();
        }
    }

    public void registerARDetector(Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Method method;
        ARManager aRManager = f38963a;
        if (aRManager == null || (method = f38964b) == null) {
            return;
        }
        try {
            method.invoke(aRManager, 3, new Object[]{obj});
        } catch (IllegalAccessException e11) {
            e11.printStackTrace();
        } catch (RuntimeException e12) {
            e12.printStackTrace();
        } catch (InvocationTargetException e13) {
            e13.printStackTrace();
        }
    }
}
