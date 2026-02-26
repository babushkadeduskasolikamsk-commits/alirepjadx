package p485p5;

import anet.channel.AbstractC3018e;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.util.ALog;
import com.alibaba.wireless.security.SecExceptionCode;
import com.taobao.orange.OConstant;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import p508q5.AbstractC20366a;

/* renamed from: p5.b */
/* loaded from: classes.dex */
public class C20058b {

    /* renamed from: b */
    public static Random f58824b = new Random();

    /* renamed from: a */
    public Map f58825a;

    /* renamed from: c */
    public void m64363c(Map map) {
        try {
            map.put("Env", AbstractC3018e.m14181e());
            synchronized (this) {
                try {
                    Map map2 = this.f58825a;
                    if (map2 == null) {
                        this.f58825a = map;
                        int iNextInt = f58824b.nextInt(SecExceptionCode.SEC_ERROR_ORANGE) + 2000;
                        ALog.m14360f("awcn.AmdcThreadPoolExecutor", "merge amdc request", null, "delay", Integer.valueOf(iNextInt));
                        AbstractC20366a.m65191c(new a(), iNextInt);
                    } else {
                        Set set = (Set) map2.get(OConstant.SYSKEY_PROBE_HOSTS);
                        Set set2 = (Set) map.get(OConstant.SYSKEY_PROBE_HOSTS);
                        if (map.get("Env") != this.f58825a.get("Env")) {
                            this.f58825a = map;
                        } else if (set.size() + set2.size() <= 40) {
                            set2.addAll(set);
                            this.f58825a = map;
                        } else {
                            AbstractC20366a.m65192d(new a(map));
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: p5.b$a */
    public class a implements Runnable {

        /* renamed from: a */
        public Map f58826a;

        public a(Map map) {
            this.f58826a = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            Map map;
            try {
                Map map2 = this.f58826a;
                if (map2 == null) {
                    synchronized (C20058b.class) {
                        map = C20058b.this.f58825a;
                        C20058b.this.f58825a = null;
                    }
                    map2 = map;
                }
                if (NetworkStatusHelper.m14288m()) {
                    if (AbstractC3018e.m14181e() != map2.get("Env")) {
                        ALog.m14365k("awcn.AmdcThreadPoolExecutor", "task's env changed", null, new Object[0]);
                    } else {
                        AbstractC20060d.m64374g(AbstractC20062f.m64375a(map2));
                    }
                }
            } catch (Exception e11) {
                ALog.m14358d("awcn.AmdcThreadPoolExecutor", "exec amdc task failed.", null, e11, new Object[0]);
            }
        }

        public a() {
        }
    }
}
