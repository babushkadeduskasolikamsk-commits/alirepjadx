package com.taobao.tao.remotebusiness.handler;

import android.os.Handler;
import android.os.Looper;
import com.taobao.tao.remotebusiness.MtopBusiness;
import mtopsdk.mtop.common.AbstractC19217a;
import mtopsdk.mtop.common.InterfaceC19218b;

/* loaded from: classes.dex */
public class HandlerMgr extends Handler {
    public static final int ON_CACHED = 4;
    public static final int ON_DATA_RECEIVED = 1;
    public static final int ON_FINISHED = 3;
    public static final int ON_HEADER = 2;
    private static final String TAG = "mtopsdk.HandlerMgr";
    private static volatile Handler mHandler;

    private HandlerMgr(Looper looper) {
        super(looper);
    }

    public static HandlerParam getHandlerMsg(InterfaceC19218b interfaceC19218b, AbstractC19217a abstractC19217a, MtopBusiness mtopBusiness) {
        return new HandlerParam(interfaceC19218b, abstractC19217a, mtopBusiness);
    }

    public static Handler instance() {
        if (mHandler == null) {
            synchronized (HandlerMgr.class) {
                try {
                    if (mHandler == null) {
                        mHandler = new HandlerMgr(Looper.getMainLooper());
                    }
                } finally {
                }
            }
        }
        return mHandler;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0188  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00c0 -> B:94:0x003c). Please report as a decompilation issue!!! */
    @Override // android.os.Handler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void handleMessage(android.os.Message r17) {
        /*
            Method dump skipped, instructions count: 476
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.taobao.tao.remotebusiness.handler.HandlerMgr.handleMessage(android.os.Message):void");
    }
}
