package com.taobao.process.interaction.extension;

import android.util.Log;
import com.taobao.process.interaction.annotation.DefaultImpl;
import com.taobao.process.interaction.extension.Extension;
import com.taobao.process.interaction.extension.invoke.RemoteNormalExtensionInvoker;
import com.taobao.process.interaction.extension.invoke.ResolveExtensionInvoker;
import com.taobao.process.interaction.extension.invoke.ScheduleExtensionInvoker;
import com.taobao.process.interaction.extension.resolver.ResultResolver;
import com.taobao.process.interaction.utils.executor.ExecutorType;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p315j$.util.Objects;
import p315j$.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class ExtensionPoint<T extends Extension> {
    private static final String TAG = "ExtensionPoint";
    private static Map<Class<? extends Extension>, Extension> sDefaultMap = new ConcurrentHashMap();
    private static ExtensionManager sExtensionManager;
    private Class<T> mExtensionClazz;
    private ExtensionManager mExtensionManager;
    private boolean mNullable;
    private ResultResolver mResultResolver;
    private Object mDefaultValue = null;
    private ExecutorType mCurPolicy = ExecutorType.SYNC;
    private Map<Action, ExecutorType> mActionPolicyHashMap = new HashMap();
    private InvocationHandler invocationHandlerDoNothing = new InvocationHandler() { // from class: com.taobao.process.interaction.extension.ExtensionPoint.1
        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            return ExtensionPoint.this.mDefaultValue;
        }
    };

    private ExtensionPoint(Class<T> cls) {
        this.mExtensionClazz = cls;
    }

    /* renamed from: as */
    public static <T extends Extension> ExtensionPoint<T> m46641as(Class<T> cls) {
        return new ExtensionPoint<>(cls);
    }

    public static void bind(ExtensionManager extensionManager) {
        sExtensionManager = extensionManager;
    }

    private T getDefaultImpl() {
        try {
            if (sDefaultMap.containsKey(this.mExtensionClazz)) {
                return (T) sDefaultMap.get(this.mExtensionClazz);
            }
            DefaultImpl defaultImpl = (DefaultImpl) this.mExtensionClazz.getAnnotation(DefaultImpl.class);
            if (defaultImpl == null) {
                return null;
            }
            String strValue = defaultImpl.value();
            Objects.toString(this.mExtensionClazz);
            T t11 = (T) Class.forName(strValue).newInstance();
            sDefaultMap.put(this.mExtensionClazz, t11);
            return t11;
        } catch (Throwable th2) {
            Log.e(TAG, "getDefaultImpl exception!", th2);
            return null;
        }
    }

    public ExtensionPoint<T> actionOn(ExecutorType executorType) {
        this.mCurPolicy = executorType;
        return this;
    }

    public T create() {
        Extension defaultImpl;
        InvocationHandler invocationHandler;
        ExtensionManager extensionManager = this.mExtensionManager;
        if (extensionManager == null) {
            extensionManager = sExtensionManager;
        }
        if (extensionManager == null) {
            return null;
        }
        List<Extension> extensionByPoint = extensionManager.getExtensionByPoint(this.mExtensionClazz);
        if ((extensionByPoint == null || extensionByPoint.size() == 0) && (defaultImpl = getDefaultImpl()) != null) {
            extensionByPoint = Collections.singletonList(defaultImpl);
        }
        if (extensionByPoint == null || extensionByPoint.isEmpty()) {
            Objects.toString(this.mExtensionClazz);
            if (this.mNullable) {
                return null;
            }
            invocationHandler = this.invocationHandlerDoNothing;
        } else {
            ScheduleExtensionInvoker scheduleExtensionInvoker = new ScheduleExtensionInvoker(new ResolveExtensionInvoker(this.mResultResolver, new RemoteNormalExtensionInvoker(extensionManager.getRemoteController(), null)));
            scheduleExtensionInvoker.attacheTargetExtensions(extensionByPoint);
            invocationHandler = scheduleExtensionInvoker;
        }
        return (T) Proxy.newProxyInstance(getClass().getClassLoader(), new Class[]{this.mExtensionClazz}, invocationHandler);
    }

    public ExtensionPoint<T> defaultValue(Object obj) {
        this.mDefaultValue = obj;
        return this;
    }

    public ExtensionPoint<T> extensionManager(ExtensionManager extensionManager) {
        this.mExtensionManager = extensionManager;
        return this;
    }

    public ExtensionPoint<T> nullable() {
        this.mNullable = true;
        return this;
    }

    public ExtensionPoint<T> resolve(ResultResolver resultResolver) {
        this.mResultResolver = resultResolver;
        return this;
    }

    public ExtensionPoint<T> when(Action action) {
        this.mActionPolicyHashMap.put(action, this.mCurPolicy);
        return this;
    }
}
