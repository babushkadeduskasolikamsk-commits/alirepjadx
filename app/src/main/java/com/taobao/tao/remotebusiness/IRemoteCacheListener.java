package com.taobao.tao.remotebusiness;

import mtopsdk.mtop.common.InterfaceC19218b;
import mtopsdk.mtop.common.MtopCacheEvent;
import mtopsdk.mtop.domain.BaseOutDo;

/* loaded from: classes.dex */
public interface IRemoteCacheListener extends InterfaceC19218b {
    void onCached(MtopCacheEvent mtopCacheEvent, BaseOutDo baseOutDo, Object obj);
}
