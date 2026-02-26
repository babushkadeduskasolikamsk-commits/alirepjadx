package com.taobao.tao.remotebusiness.listener;

import com.taobao.tao.remotebusiness.MtopBusiness;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import mtopsdk.mtop.common.InterfaceC19218b;

/* loaded from: classes.dex */
class DynamicProxyHandler implements InvocationHandler {
    private MtopCacheListenerImpl cacheListener;
    private MtopFinishListenerImpl finishListener;
    private InterfaceC19218b listener;
    private MtopBusiness mtopBusiness;
    private MtopProgressListenerImpl progressListener;

    public DynamicProxyHandler(MtopBusiness mtopBusiness, InterfaceC19218b interfaceC19218b) {
        this.finishListener = new MtopFinishListenerImpl(mtopBusiness, interfaceC19218b);
        this.mtopBusiness = mtopBusiness;
        this.listener = interfaceC19218b;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        String name = method.getName();
        name.getClass();
        switch (name) {
            case "onDataReceived":
            case "onHeader":
                if (this.progressListener == null) {
                    this.progressListener = new MtopProgressListenerImpl(this.mtopBusiness, this.listener);
                }
                return method.invoke(this.progressListener, objArr);
            case "onCached":
                if (this.cacheListener == null) {
                    this.cacheListener = new MtopCacheListenerImpl(this.mtopBusiness, this.listener);
                }
                return method.invoke(this.cacheListener, objArr);
            case "onFinished":
                return method.invoke(this.finishListener, objArr);
            default:
                return null;
        }
    }
}
