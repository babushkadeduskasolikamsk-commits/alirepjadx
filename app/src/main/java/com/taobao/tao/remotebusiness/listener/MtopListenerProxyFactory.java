package com.taobao.tao.remotebusiness.listener;

import com.taobao.tao.remotebusiness.IRemoteCacheListener;
import com.taobao.tao.remotebusiness.IRemoteProcessListener;
import com.taobao.tao.remotebusiness.MtopBusiness;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import mtopsdk.mtop.common.InterfaceC19218b;
import mtopsdk.mtop.common.MtopCallback$MtopCacheListener;
import mtopsdk.mtop.common.MtopCallback$MtopFinishListener;
import mtopsdk.mtop.common.MtopCallback$MtopHeaderListener;
import mtopsdk.mtop.common.MtopCallback$MtopProgressListener;

/* loaded from: classes.dex */
public class MtopListenerProxyFactory {
    public static InterfaceC19218b getMtopListenerProxy(MtopBusiness mtopBusiness, InterfaceC19218b interfaceC19218b) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(MtopCallback$MtopFinishListener.class);
        if (interfaceC19218b instanceof IRemoteProcessListener) {
            arrayList.add(MtopCallback$MtopProgressListener.class);
            arrayList.add(MtopCallback$MtopHeaderListener.class);
        }
        if ((interfaceC19218b instanceof IRemoteCacheListener) || mtopBusiness.mtopProp.useCache) {
            arrayList.add(MtopCallback$MtopCacheListener.class);
        }
        return (InterfaceC19218b) Proxy.newProxyInstance(InterfaceC19218b.class.getClassLoader(), (Class[]) arrayList.toArray(new Class[arrayList.size()]), new DynamicProxyHandler(mtopBusiness, interfaceC19218b));
    }
}
