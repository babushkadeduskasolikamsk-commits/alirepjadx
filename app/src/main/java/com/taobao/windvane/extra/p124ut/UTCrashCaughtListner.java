package com.taobao.windvane.extra.p124ut;

import android.text.TextUtils;
import com.alibaba.motu.crashreporter.IUTCrashCaughtListener;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import p142d0.C13868a;
import p142d0.C13870c;
import p142d0.C13871d;
import p142d0.InterfaceC13869b;
import p235g0.AbstractC14671l;
import p235g0.AbstractC14673n;

/* loaded from: classes5.dex */
public class UTCrashCaughtListner implements IUTCrashCaughtListener {
    public static String wv_currentStatus = "0";
    private LinkedList mUrlList = null;
    private String wv_currentUrl = "";

    public class PageStartWVEventListener implements InterfaceC13869b {
        public PageStartWVEventListener() {
        }

        @Override // p142d0.InterfaceC13869b
        public C13870c onEvent(int i11, C13868a c13868a, Object... objArr) {
            String str;
            if (i11 != 1001) {
                switch (i11) {
                    case 3001:
                    case 3003:
                        UTCrashCaughtListner.wv_currentStatus = "1";
                        break;
                    case 3002:
                        UTCrashCaughtListner.wv_currentStatus = "0";
                        break;
                }
                return null;
            }
            if (c13868a != null && (str = c13868a.f41216b) != null) {
                if (UTCrashCaughtListner.this.mUrlList != null) {
                    if (UTCrashCaughtListner.this.mUrlList.size() > 9) {
                        UTCrashCaughtListner.this.mUrlList.removeFirst();
                    }
                    UTCrashCaughtListner.this.mUrlList.addLast(str);
                }
                UTCrashCaughtListner.this.wv_currentUrl = str;
                AbstractC14671l.m51737s("WV_URL_CHANGE", "current Url : " + str);
            }
            UTCrashCaughtListner.wv_currentStatus = "2";
            return null;
        }
    }

    public UTCrashCaughtListner() {
        init();
    }

    private void init() {
        this.mUrlList = new LinkedList();
        C13871d.m49175c().m49176a(new PageStartWVEventListener());
    }

    public Map<String, Object> onCrashCaught(Thread thread, Throwable th2) {
        int size = this.mUrlList.size();
        if (this.mUrlList == null || size < 1) {
            return null;
        }
        for (int i11 = 3; i11 < size; i11++) {
            String str = (String) this.mUrlList.get(i11);
            if (!TextUtils.isEmpty(str)) {
                this.mUrlList.set(i11, AbstractC14673n.m51754j(str));
            }
        }
        HashMap map = new HashMap();
        map.put("crash_url_list", this.mUrlList.toString());
        map.put("wv_currentUrl", this.wv_currentUrl);
        map.put("wv_currentStatus", wv_currentStatus);
        return map;
    }
}
