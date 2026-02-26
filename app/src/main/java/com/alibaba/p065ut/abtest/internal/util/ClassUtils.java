package com.alibaba.p065ut.abtest.internal.util;

import com.aliexpress.service.utils.concurrent.FixedSizeBlockingDeque;
import kotlin.text.Typography;
import p551rc.AbstractC20730f;
import p551rc.AbstractC20734j;

/* loaded from: classes4.dex */
public abstract class ClassUtils {

    public static final class ClassNotFoundError extends Error {
        private static final long serialVersionUID = -1070936889459514628L;

        public ClassNotFoundError(Throwable th2) {
            super(th2);
        }

        public ClassNotFoundError(String str, Throwable th2) {
            super(str, th2);
        }
    }

    /* renamed from: a */
    public static Class m18937a(String str, ClassLoader classLoader) {
        if (classLoader == null) {
            classLoader = ClassUtils.class.getClassLoader();
        }
        try {
            return m18939c(classLoader, str, false);
        } catch (ClassNotFoundException e11) {
            throw new ClassNotFoundError(e11);
        }
    }

    /* renamed from: b */
    public static Class m18938b(String str, ClassLoader classLoader) {
        try {
            return m18937a(str, classLoader);
        } catch (ClassNotFoundError unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static Class m18939c(ClassLoader classLoader, String str, boolean z11) throws ClassNotFoundException {
        try {
            return Class.forName(m18940d(str), z11, classLoader);
        } catch (ClassNotFoundException e11) {
            int iLastIndexOf = str.lastIndexOf(46);
            if (iLastIndexOf != -1) {
                try {
                    return m18939c(classLoader, str.substring(0, iLastIndexOf) + Typography.dollar + str.substring(iLastIndexOf + 1), z11);
                } catch (ClassNotFoundException unused) {
                    throw e11;
                }
            }
            throw e11;
        }
    }

    /* renamed from: d */
    public static String m18940d(String str) {
        String strM66394c = AbstractC20734j.m66394c(str);
        AbstractC20730f.m66375g(strM66394c, "className must not be null.");
        if (!strM66394c.endsWith("[]")) {
            return strM66394c;
        }
        StringBuilder sb2 = new StringBuilder();
        while (strM66394c.endsWith("[]")) {
            strM66394c = strM66394c.substring(0, strM66394c.length() - 2);
            sb2.append("[");
        }
        sb2.append("L");
        sb2.append(strM66394c);
        sb2.append(FixedSizeBlockingDeque.SEPERATOR_1);
        return sb2.toString();
    }
}
