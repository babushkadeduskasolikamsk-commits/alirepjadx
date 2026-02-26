package com.taobao.tao.remotebusiness.handler;

import com.taobao.tao.remotebusiness.MtopBusiness;
import java.io.Serializable;
import mtopsdk.mtop.common.AbstractC19217a;
import mtopsdk.mtop.common.InterfaceC19218b;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.domain.MtopResponse;

/* loaded from: classes.dex */
public class HandlerParam implements Serializable {
    private static final long serialVersionUID = 9196408638670689787L;
    public AbstractC19217a event;
    public InterfaceC19218b listener;
    public MtopBusiness mtopBusiness;
    public MtopResponse mtopResponse;
    public BaseOutDo pojo;

    public HandlerParam(InterfaceC19218b interfaceC19218b, AbstractC19217a abstractC19217a, MtopBusiness mtopBusiness) {
        this.listener = interfaceC19218b;
        this.event = abstractC19217a;
        this.mtopBusiness = mtopBusiness;
    }
}
