package com.alibaba.wireless.security.open.middletier.p066fc;

import com.alibaba.wireless.security.open.middletier.p066fc.FCAction;
import java.util.HashMap;

/* loaded from: classes.dex */
public interface IFCActionCallback {
    void onAction(long j11, FCAction.FCMainAction fCMainAction, long j12, HashMap map);

    void onPreAction(long j11, boolean z11);
}
