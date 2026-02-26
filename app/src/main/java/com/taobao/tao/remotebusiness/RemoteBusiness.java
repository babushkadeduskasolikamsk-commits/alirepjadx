package com.taobao.tao.remotebusiness;

import android.content.Context;
import mb0.InterfaceC19086a;
import mtopsdk.mtop.common.InterfaceC19218b;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.intf.Mtop;

@Deprecated
/* loaded from: classes5.dex */
public class RemoteBusiness extends MtopBusiness {
    public RemoteBusiness(Mtop mtop, InterfaceC19086a interfaceC19086a, String str) {
        super(mtop, interfaceC19086a, str);
    }

    public static RemoteBusiness build(InterfaceC19086a interfaceC19086a, String str) {
        return new RemoteBusiness(Mtop.instance((Context) null, str), interfaceC19086a, str);
    }

    @Deprecated
    public static void init(Context context, String str) {
        Mtop.instance(context, str);
    }

    @Deprecated
    public RemoteBusiness registeListener(InterfaceC19218b interfaceC19218b) {
        return (RemoteBusiness) super.registerListener(interfaceC19218b);
    }

    @Override // com.taobao.tao.remotebusiness.MtopBusiness
    @Deprecated
    public void setErrorNotifyNeedAfterCache(boolean z11) {
        super.setErrorNotifyAfterCache(z11);
    }

    public RemoteBusiness(Mtop mtop, MtopRequest mtopRequest, String str) {
        super(mtop, mtopRequest, str);
    }

    public static RemoteBusiness build(InterfaceC19086a interfaceC19086a) {
        return build(interfaceC19086a, (String) null);
    }

    @Deprecated
    public RemoteBusiness registeListener(IRemoteListener iRemoteListener) {
        return (RemoteBusiness) super.registerListener(iRemoteListener);
    }

    @Override // com.taobao.tao.remotebusiness.MtopBusiness
    @Deprecated
    public RemoteBusiness setErrorNotifyAfterCache(boolean z11) {
        return (RemoteBusiness) super.setErrorNotifyAfterCache(z11);
    }

    @Override // com.taobao.tao.remotebusiness.MtopBusiness
    @Deprecated
    public RemoteBusiness showLoginUI(boolean z11) {
        return (RemoteBusiness) super.showLoginUI(z11);
    }

    public static RemoteBusiness build(MtopRequest mtopRequest, String str) {
        return new RemoteBusiness(Mtop.instance((Context) null, str), mtopRequest, str);
    }

    @Override // com.taobao.tao.remotebusiness.MtopBusiness, mtopsdk.mtop.intf.MtopBuilder
    @Deprecated
    public RemoteBusiness addListener(InterfaceC19218b interfaceC19218b) {
        return (RemoteBusiness) super.addListener(interfaceC19218b);
    }

    @Override // com.taobao.tao.remotebusiness.MtopBusiness, mtopsdk.mtop.intf.MtopBuilder
    @Deprecated
    public RemoteBusiness reqContext(Object obj) {
        return (RemoteBusiness) super.reqContext(obj);
    }

    @Override // com.taobao.tao.remotebusiness.MtopBusiness, mtopsdk.mtop.intf.MtopBuilder
    public RemoteBusiness retryTime(int i11) {
        return (RemoteBusiness) super.retryTime(i11);
    }

    @Override // com.taobao.tao.remotebusiness.MtopBusiness, mtopsdk.mtop.intf.MtopBuilder
    @Deprecated
    public RemoteBusiness setBizId(int i11) {
        return (RemoteBusiness) super.setBizId(i11);
    }

    public static RemoteBusiness build(MtopRequest mtopRequest) {
        return build(mtopRequest, (String) null);
    }

    @Deprecated
    public static RemoteBusiness build(Context context, InterfaceC19086a interfaceC19086a, String str) {
        init(context, str);
        return build(interfaceC19086a, str);
    }

    @Deprecated
    public static RemoteBusiness build(Context context, MtopRequest mtopRequest, String str) {
        init(context, str);
        return build(mtopRequest, str);
    }
}
