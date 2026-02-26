package com.aliexpress.framework.init.image;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.aliexpress.imagestrategy.image.NetworkSpeed;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.NetWorkUtil;
import com.taobao.accs.common.Constants;
import java.util.Map;
import nr.C19505a;
import nr.InterfaceC19506b;
import p670v7.C22424e;
import tr.C21919b;
import tr.InterfaceC21918a;

/* renamed from: com.aliexpress.framework.init.image.b */
/* loaded from: classes.dex */
public class C7931b implements InterfaceC21918a {

    /* renamed from: e */
    public static C7931b f24453e = new C7931b();

    /* renamed from: c */
    public Map f24456c;

    /* renamed from: a */
    public int f24454a = 0;

    /* renamed from: b */
    public volatile boolean f24455b = false;

    /* renamed from: d */
    public boolean f24457d = true;

    /* renamed from: com.aliexpress.framework.init.image.b$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C7931b.this.m29874h();
        }
    }

    /* renamed from: com.aliexpress.framework.init.image.b$b */
    public class b implements InterfaceC19506b {
        public b() {
        }

        @Override // nr.InterfaceC19506b
        public void onConfigUpdate(String str, Map map) {
            C7931b.this.f24456c = map;
            C21919b.m69977b().m69981e();
            map.toString();
        }
    }

    /* renamed from: com.aliexpress.framework.init.image.b$c */
    public class c implements InterfaceC19506b {
        public c() {
        }

        @Override // nr.InterfaceC19506b
        public void onConfigUpdate(String str, Map map) {
            if (map == null || !map.containsKey("check_content")) {
                return;
            }
            String str2 = (String) map.get("check_content");
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            boolean zBooleanValue = false;
            AbstractC8190i.m30863a("AEStrategySupport", "check_content:" + str2, new Object[0]);
            try {
                zBooleanValue = Boolean.valueOf(str2).booleanValue();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            C7931b.this.f24457d = zBooleanValue;
        }
    }

    public C7931b() {
        new Thread(new a()).run();
        C19505a.m62524b("biz_image_strategy", new b());
        C19505a.m62524b("check_content_type", new c());
    }

    /* renamed from: j */
    public static C7931b m29869j() {
        return f24453e;
    }

    @Override // tr.InterfaceC21918a
    /* renamed from: a */
    public int mo29870a() {
        return C22424e.m71564s().m71588v();
    }

    @Override // tr.InterfaceC21918a
    /* renamed from: b */
    public String mo29871b(String str, String str2, String str3) {
        Map map = this.f24456c;
        return (map == null || TextUtils.isEmpty((CharSequence) map.get(str2))) ? str3 : (String) this.f24456c.get(str2);
    }

    @Override // tr.InterfaceC21918a
    /* renamed from: c */
    public boolean mo29872c() {
        return this.f24457d;
    }

    @Override // tr.InterfaceC21918a
    /* renamed from: d */
    public NetworkSpeed mo29873d() {
        return m29875i();
    }

    /* renamed from: h */
    public final void m29874h() {
        if (this.f24455b) {
            return;
        }
        synchronized (this) {
            try {
                if (!this.f24455b) {
                    m29876k(AbstractC8160a.m30717b().getSharedPreferences("qualityMode", 0).getInt(Constants.KEY_MODE, 0));
                    this.f24455b = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: i */
    public final NetworkSpeed m29875i() {
        m29874h();
        int i11 = this.f24454a;
        if (i11 == 1) {
            return NetworkSpeed.GOOD;
        }
        if (i11 == 2) {
            return NetworkSpeed.LOW;
        }
        NetworkSpeed networkSpeed = NetworkSpeed.GOOD;
        String strM30800e = NetWorkUtil.m30800e();
        return "2G".equals(strM30800e) ? NetworkSpeed.LOW : "3G".equals(strM30800e) ? NetworkSpeed.NORMAL : networkSpeed;
    }

    /* renamed from: k */
    public void m29876k(int i11) {
        this.f24454a = i11;
        SharedPreferences.Editor editorEdit = AbstractC8160a.m30717b().getSharedPreferences("qualityMode", 0).edit();
        editorEdit.putInt(Constants.KEY_MODE, i11);
        editorEdit.apply();
    }
}
