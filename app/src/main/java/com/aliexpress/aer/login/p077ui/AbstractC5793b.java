package com.aliexpress.aer.login.p077ui;

import com.alibaba.aliexpress.masonry.track.TrackUtil;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.ui.b */
/* loaded from: classes4.dex */
public abstract class AbstractC5793b implements InterfaceC5792a {
    @Override // com.aliexpress.aer.login.p077ui.InterfaceC5792a
    /* renamed from: i */
    public void mo23383i(String page, String eventName) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        TrackUtil.commitExposureEvent(page, "Page_" + page + "_" + eventName, new LinkedHashMap());
    }
}
