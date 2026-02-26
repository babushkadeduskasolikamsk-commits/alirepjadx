package com.taobao.tao.remotebusiness;

import mtopsdk.mtop.common.InterfaceC19218b;
import mtopsdk.mtop.common.MtopHeaderEvent;
import mtopsdk.mtop.common.MtopProgressEvent;

/* loaded from: classes.dex */
public interface IRemoteProcessListener extends InterfaceC19218b {
    void onDataReceived(MtopProgressEvent mtopProgressEvent, Object obj);

    void onHeader(MtopHeaderEvent mtopHeaderEvent, Object obj);
}
