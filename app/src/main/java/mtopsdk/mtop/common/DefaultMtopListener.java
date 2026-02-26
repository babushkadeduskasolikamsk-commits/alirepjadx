package mtopsdk.mtop.common;

import mtopsdk.common.util.TBSdkLog;

/* loaded from: classes6.dex */
public class DefaultMtopListener extends DefaultMtopCallback implements MtopCallback$MtopCacheListener {
    private static final String TAG = "mtopsdk.DefaultMtopListener";

    @Override // mtopsdk.mtop.common.MtopCallback$MtopCacheListener
    public void onCached(MtopCacheEvent mtopCacheEvent, Object obj) {
        if (mtopCacheEvent == null || mtopCacheEvent.getMtopResponse() == null || !TBSdkLog.m61552j(TBSdkLog.LogEnable.DebugEnable)) {
            return;
        }
        TBSdkLog.m61545c(TAG, mtopCacheEvent.seqNo, "[onCached]" + mtopCacheEvent.getMtopResponse().toString());
    }
}
