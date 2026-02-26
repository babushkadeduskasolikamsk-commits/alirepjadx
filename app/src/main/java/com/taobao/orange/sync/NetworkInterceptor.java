package com.taobao.orange.sync;

import android.text.TextUtils;
import anetwork.channel.aidl.DefaultFinishEvent;
import com.taobao.orange.GlobalOrange;
import com.taobao.orange.OConstant;
import com.taobao.orange.OThreadFactory;
import com.taobao.orange.util.AndroidUtil;
import com.taobao.orange.util.OLog;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import p033b5.C3288a;
import p052c6.InterfaceC3614a;
import p052c6.InterfaceC3615b;
import p383l5.C18868c;

/* loaded from: classes.dex */
public class NetworkInterceptor implements InterfaceC3615b {
    static final String ORANGE_REQ_HEADER = "a-orange-q";
    private static final String ORANGE_REQ_HEADER_DIFF = "a-orange-dq";
    static final String ORANGE_RES_HEADER = "a-orange-p";
    private static final String ORANGE_RES_HEADER_DIFF = "a-orange-dp";
    static final String TAG = "NetworkInterceptor";

    public static String getOrangeFromKey(Map<String, List<String>> map, String str) {
        List<String> value;
        Iterator<Map.Entry<String, List<String>>> it = map.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                value = null;
                break;
            }
            Map.Entry<String, List<String>> next = it.next();
            if (str.equalsIgnoreCase(next.getKey())) {
                value = next.getValue();
                break;
            }
        }
        if (value == null || value.isEmpty()) {
            OLog.m46636w(TAG, "getOrangeFromKey fail", "not exist a-orange-p");
            return null;
        }
        for (String str2 : value) {
            if (str2 != null && str2.startsWith("resourceId")) {
                if (OLog.isPrintLog(1)) {
                    OLog.m46630d(TAG, "getOrangeFromKey", "value", str2);
                }
                try {
                    return URLDecoder.decode(str2, OConstant.UTF_8);
                } catch (UnsupportedEncodingException e11) {
                    OLog.m46635w(TAG, "getOrangeFromKey", e11, new Object[0]);
                    return null;
                }
            }
        }
        OLog.m46636w(TAG, "getOrangeFromKey fail", "parseValue no resourceId");
        return null;
    }

    @Override // p052c6.InterfaceC3615b
    public Future intercept(final InterfaceC3615b.a aVar) {
        C18868c c18868cMo15747b = aVar.mo15747b();
        InterfaceC3614a interfaceC3614aMo15748c = aVar.mo15748c();
        if (GlobalOrange.indexUpdMode != OConstant.UPDMODE.O_EVENT && !TextUtils.isEmpty(c18868cMo15747b.m60609h()) && !GlobalOrange.probeHosts.isEmpty()) {
            Iterator<String> it = GlobalOrange.probeHosts.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (c18868cMo15747b.m60609h().contains(it.next())) {
                    if (GlobalOrange.indexDiff > 0) {
                        C18868c.b bVarM60620s = aVar.mo15747b().m60620s();
                        int i11 = GlobalOrange.indexDiff;
                        if (i11 == 1) {
                            if (!TextUtils.isEmpty(GlobalOrange.reqOrangeHeader)) {
                                bVarM60620s.m60656G(ORANGE_REQ_HEADER, GlobalOrange.reqOrangeHeader);
                            }
                            if (!TextUtils.isEmpty(GlobalOrange.reqOrangeHeaderDiff)) {
                                bVarM60620s.m60656G(ORANGE_REQ_HEADER_DIFF, GlobalOrange.reqOrangeHeaderDiff);
                            }
                            c18868cMo15747b = bVarM60620s.m60658I();
                        } else if (i11 != 2) {
                            if (!TextUtils.isEmpty(GlobalOrange.reqOrangeHeader)) {
                                bVarM60620s.m60656G(ORANGE_REQ_HEADER, GlobalOrange.reqOrangeHeader);
                            }
                            c18868cMo15747b = bVarM60620s.m60658I();
                        } else {
                            if (!TextUtils.isEmpty(GlobalOrange.reqOrangeHeaderDiff)) {
                                bVarM60620s.m60656G(ORANGE_REQ_HEADER_DIFF, GlobalOrange.reqOrangeHeaderDiff);
                            }
                            c18868cMo15747b = bVarM60620s.m60658I();
                        }
                    } else if (!TextUtils.isEmpty(GlobalOrange.reqOrangeHeader)) {
                        c18868cMo15747b = aVar.mo15747b().m60620s().m60656G(ORANGE_REQ_HEADER, GlobalOrange.reqOrangeHeader).m60658I();
                    }
                    interfaceC3614aMo15748c = new InterfaceC3614a() { // from class: com.taobao.orange.sync.NetworkInterceptor.1
                        @Override // p052c6.InterfaceC3614a
                        public void onDataReceiveSize(int i12, int i13, C3288a c3288a) {
                            aVar.mo15748c().onDataReceiveSize(i12, i13, c3288a);
                        }

                        @Override // p052c6.InterfaceC3614a
                        public void onFinish(DefaultFinishEvent defaultFinishEvent) {
                            aVar.mo15748c().onFinish(defaultFinishEvent);
                        }

                        @Override // p052c6.InterfaceC3614a
                        public void onResponseCode(int i12, final Map<String, List<String>> map) {
                            if (map != null) {
                                if (GlobalOrange.indexDiff > 0) {
                                    if (map.containsKey(NetworkInterceptor.ORANGE_RES_HEADER_DIFF)) {
                                        OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.sync.NetworkInterceptor.1.1
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                try {
                                                    AndroidUtil.setThreadPriority();
                                                    String orangeFromKey = NetworkInterceptor.getOrangeFromKey(map, NetworkInterceptor.ORANGE_RES_HEADER_DIFF);
                                                    GlobalOrange.indexResponseHeader = NetworkInterceptor.ORANGE_RES_HEADER_DIFF;
                                                    IndexUpdateHandler.updateIndex(orangeFromKey, false);
                                                } catch (Throwable th2) {
                                                    OLog.m46631e(NetworkInterceptor.TAG, "intercept", th2, new Object[0]);
                                                }
                                            }
                                        });
                                    } else if (map.containsKey(NetworkInterceptor.ORANGE_RES_HEADER)) {
                                        OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.sync.NetworkInterceptor.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                try {
                                                    AndroidUtil.setThreadPriority();
                                                    String orangeFromKey = NetworkInterceptor.getOrangeFromKey(map, NetworkInterceptor.ORANGE_RES_HEADER);
                                                    GlobalOrange.indexResponseHeader = NetworkInterceptor.ORANGE_RES_HEADER;
                                                    IndexUpdateHandler.updateIndex(orangeFromKey, false);
                                                } catch (Throwable th2) {
                                                    OLog.m46631e(NetworkInterceptor.TAG, "intercept", th2, new Object[0]);
                                                }
                                            }
                                        });
                                    }
                                } else if (map.containsKey(NetworkInterceptor.ORANGE_RES_HEADER)) {
                                    OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.sync.NetworkInterceptor.1.3
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            try {
                                                AndroidUtil.setThreadPriority();
                                                String orangeFromKey = NetworkInterceptor.getOrangeFromKey(map, NetworkInterceptor.ORANGE_RES_HEADER);
                                                GlobalOrange.indexResponseHeader = NetworkInterceptor.ORANGE_RES_HEADER;
                                                IndexUpdateHandler.updateIndex(orangeFromKey, false);
                                            } catch (Throwable th2) {
                                                OLog.m46631e(NetworkInterceptor.TAG, "intercept", th2, new Object[0]);
                                            }
                                        }
                                    });
                                }
                            }
                            aVar.mo15748c().onResponseCode(i12, map);
                        }
                    };
                }
            }
        }
        return aVar.mo15749d(c18868cMo15747b, interfaceC3614aMo15748c);
    }
}
