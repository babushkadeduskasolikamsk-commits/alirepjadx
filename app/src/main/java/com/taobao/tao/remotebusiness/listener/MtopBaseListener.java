package com.taobao.tao.remotebusiness.listener;

import com.taobao.tao.remotebusiness.MtopBusiness;
import mtopsdk.mtop.common.InterfaceC19218b;

/* loaded from: classes.dex */
abstract class MtopBaseListener {
    protected InterfaceC19218b listener;
    protected MtopBusiness mtopBusiness;

    public MtopBaseListener(MtopBusiness mtopBusiness, InterfaceC19218b interfaceC19218b) {
        this.mtopBusiness = mtopBusiness;
        this.listener = interfaceC19218b;
    }
}
