package com.p125uc.webview.export.cyclone;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

@Constant
/* loaded from: classes5.dex */
public class UCSingleton<T> {
    private Class<?> mClazz;
    private Class<?>[] mConstructorParameterTypes;
    private Object mInst = null;

    public UCSingleton(Class<?> cls, Class<?>... clsArr) {
        this.mClazz = cls;
        this.mConstructorParameterTypes = clsArr;
    }

    public T getInst() {
        return (T) this.mInst;
    }

    public T initInst(Object... objArr) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        if (this.mInst == null) {
            synchronized (this) {
                try {
                    if (this.mInst == null) {
                        Constructor<?> constructor = this.mClazz.getConstructor(this.mConstructorParameterTypes);
                        if (!constructor.isAccessible()) {
                            constructor.setAccessible(true);
                        }
                        this.mInst = constructor.newInstance(objArr);
                    }
                } finally {
                }
            }
        }
        return (T) this.mInst;
    }
}
