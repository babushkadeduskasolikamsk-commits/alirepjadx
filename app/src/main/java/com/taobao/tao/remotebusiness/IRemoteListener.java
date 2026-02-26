package com.taobao.tao.remotebusiness;

import mtopsdk.mtop.common.InterfaceC19218b;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.domain.MtopResponse;

@Deprecated
/* loaded from: classes.dex */
public interface IRemoteListener extends InterfaceC19218b {
    void onError(int i11, MtopResponse mtopResponse, Object obj);

    void onSuccess(int i11, MtopResponse mtopResponse, BaseOutDo baseOutDo, Object obj);
}
