package p595s;

import android.content.Context;
import android.taobao.windvane.file.NotEnoughSpace;
import android.text.TextUtils;
import com.aliexpress.module.share.service.ShareConstants;
import com.taobao.android.speed.TBSpeed;
import com.taobao.orange.OConstant;
import com.taobao.orange.OrangeConfig;
import com.taobao.orange.OrangeConfigListenerV1;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import com.taobao.zcache.ZCacheManager;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import p202f.C14319a;
import p235g0.AbstractC14660a;
import p235g0.AbstractC14671l;
import p418n.AbstractC19260a;
import p418n.AbstractC19261b;

/* renamed from: s.d */
/* loaded from: classes.dex */
public class C21327d {

    /* renamed from: f */
    public static C21327d f63278f;

    /* renamed from: a */
    public String f63279a = "3";

    /* renamed from: b */
    public String f63280b = "false";

    /* renamed from: c */
    public String f63281c = "false";

    /* renamed from: d */
    public String f63282d = null;

    /* renamed from: e */
    public AtomicBoolean f63283e = new AtomicBoolean(false);

    /* renamed from: s.d$a */
    public class a implements OrangeConfigListenerV1 {
        public a() {
        }

        @Override // com.taobao.orange.OrangeConfigListenerV1
        public void onConfigUpdate(String str, boolean z11) {
            if (str.equals("ZCache")) {
                String config = OrangeConfig.getInstance().getConfig("ZCache", "ZType", "2");
                String config2 = OrangeConfig.getInstance().getConfig("ZCache", "slide", "false");
                String config3 = OrangeConfig.getInstance().getConfig("ZCache", "oldConfig", "false");
                AbstractC14671l.m51727i("ZCache", "received zcache type=[" + config + "], use old config=[" + config3 + "], enable slide=[" + config2 + "]");
                try {
                    AbstractC19260a.m61820h(C21327d.this.f63282d, ByteBuffer.wrap((C14319a.m50505e().m50509c() + "," + config + "," + config3 + "," + config2).getBytes(OConstant.UTF_8)));
                } catch (NotEnoughSpace e11) {
                    e11.printStackTrace();
                } catch (UnsupportedEncodingException e12) {
                    e12.printStackTrace();
                }
            }
        }
    }

    public static C21327d getInstance() {
        if (f63278f == null) {
            synchronized (C21327d.class) {
                try {
                    if (f63278f == null) {
                        f63278f = new C21327d();
                    }
                } finally {
                }
            }
        }
        return f63278f;
    }

    /* renamed from: b */
    public final void m68546b() {
        OrangeConfig.getInstance().registerListener(new String[]{"ZCache"}, new a());
    }

    /* renamed from: c */
    public final void m68547c() {
        String str;
        byte[] bArrM61818f;
        if (this.f63283e.compareAndSet(false, true)) {
            try {
                bArrM61818f = AbstractC19260a.m61818f(this.f63282d);
            } catch (UnsupportedEncodingException e11) {
                e11.printStackTrace();
                str = null;
            }
            if (bArrM61818f == null) {
                return;
            }
            str = new String(bArrM61818f, OConstant.UTF_8);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            AbstractC14671l.m51727i("ZCache", "get zcache local config=[" + str + "]");
            String[] strArrSplit = str.split(",");
            if (strArrSplit.length == 4) {
                if (TextUtils.isEmpty(strArrSplit[0]) || !TextUtils.equals(C14319a.m50505e().m50509c(), strArrSplit[0])) {
                    AbstractC14671l.m51727i("ZCache", "skip local config for dispatching appVersion. require=[" + C14319a.m50505e().m50509c() + "], real=[" + strArrSplit[0] + "]");
                    return;
                }
                if (!TextUtils.isEmpty(strArrSplit[1])) {
                    this.f63279a = strArrSplit[1];
                }
                C14319a.f42266x = this.f63279a;
                if (!TextUtils.isEmpty(strArrSplit[2])) {
                    if (TextUtils.equals("3", this.f63279a) && !TextUtils.equals(this.f63280b, strArrSplit[2])) {
                        AbstractC14671l.m51727i("ZCache", "ZCache 3.0 新旧平台切换，需要刷新本地配置");
                        ZCacheManager.instance().removeAllZCache();
                    }
                    this.f63280b = strArrSplit[2];
                }
                if (TextUtils.isEmpty(strArrSplit[3])) {
                    return;
                }
                this.f63281c = strArrSplit[3];
            }
        }
    }

    public String getzType() {
        if (ShareConstants.PARAMS_INVALID.equals(this.f63279a)) {
            try {
                this.f63279a = TBSpeed.isSpeedEdition(C14319a.f42267y, "ZCache3") ? "3" : "2";
            } catch (Throwable unused) {
                this.f63279a = "2";
            }
        }
        return this.f63279a;
    }

    public void init(Context context) throws IOException {
        this.f63279a = C14319a.m50505e().m50518n() ? "3" : "2";
        this.f63280b = C14319a.m50505e().m50522r() ? MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES : "false";
        if (AbstractC14660a.m51665b(context).equals(context.getApplicationContext().getPackageName())) {
            this.f63282d = AbstractC19261b.m61825e(context, "ZCache").getPath() + File.separator + OConstant.ORANGE;
            File file = new File(this.f63282d);
            if (!file.exists()) {
                try {
                    file.createNewFile();
                } catch (IOException e11) {
                    e11.printStackTrace();
                }
            }
            m68547c();
            try {
                m68546b();
            } catch (Throwable unused) {
            }
        }
    }

    public boolean slideEnable() {
        return TextUtils.equals(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES, this.f63281c);
    }

    public boolean useOldConfig() {
        return TextUtils.equals(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES, this.f63280b);
    }

    public void triggerZCacheConfig() {
    }
}
