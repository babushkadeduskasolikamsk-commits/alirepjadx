package com.taobao.tao.remotebusiness;

import mtopsdk.mtop.common.InterfaceC19218b;
import mtopsdk.mtop.domain.MtopResponse;

/* loaded from: classes.dex */
public interface IRemoteParserListener extends InterfaceC19218b {
    void parseResponse(MtopResponse mtopResponse);
}
