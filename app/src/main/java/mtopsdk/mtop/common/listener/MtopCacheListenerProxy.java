package mtopsdk.mtop.common.listener;

import mtopsdk.mtop.common.InterfaceC19218b;
import mtopsdk.mtop.common.MtopCacheEvent;
import mtopsdk.mtop.common.MtopCallback$MtopCacheListener;

/* loaded from: classes6.dex */
public class MtopCacheListenerProxy extends MtopBaseListenerProxy implements MtopCallback$MtopCacheListener {
    private static final String TAG = "mtopsdk.MtopCacheListenerProxy";

    public MtopCacheListenerProxy(InterfaceC19218b interfaceC19218b) {
        super(interfaceC19218b);
    }

    @Override // mtopsdk.mtop.common.MtopCallback$MtopCacheListener
    public void onCached(MtopCacheEvent mtopCacheEvent, Object obj) {
        InterfaceC19218b interfaceC19218b = this.listener;
        if (interfaceC19218b instanceof MtopCallback$MtopCacheListener) {
            ((MtopCallback$MtopCacheListener) interfaceC19218b).onCached(mtopCacheEvent, obj);
            this.isCached = true;
        }
    }
}
