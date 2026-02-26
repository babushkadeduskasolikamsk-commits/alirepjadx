package com.aliexpress.app.init.tasks;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.core.content.ContextCompat;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.alibaba.wireless.security.open.umid.IUMIDComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8190i;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.alipay.apmobilesecuritysdk.face.APSecuritySdk;
import com.alipay.apmobilesecuritysdk.face.Configuration;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nr.C19505a;
import nr.InterfaceC19506b;
import p532qu.AbstractC20523e;
import p532qu.AbstractC20524f;
import p546r7.AbstractC20679a;

/* loaded from: classes.dex */
public final class InitSecurityBridge extends AeTaggedTask {

    /* renamed from: f */
    public static final C7731a f23809f = new C7731a(null);

    /* renamed from: g */
    public static final HashMap f23810g = MapsKt.hashMapOf(TuplesKt.m57998to("tid", ""), TuplesKt.m57998to("utdid", ""), TuplesKt.m57998to("userId", ""));

    /* renamed from: h */
    public static boolean f23811h = true;

    /* renamed from: com.aliexpress.app.init.tasks.InitSecurityBridge$a */
    public static final class C7731a {
        public /* synthetic */ C7731a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C7731a() {
        }
    }

    public InitSecurityBridge() {
        super("SecurityBridge");
    }

    /* renamed from: n */
    public static final void m29203n(InitSecurityBridge initSecurityBridge, APSecuritySdk.TokenResult tokenResult) {
        initSecurityBridge.m29212r("ASSSecureSdk_InitToken", tokenResult.umidToken);
    }

    /* renamed from: o */
    public static final void m29204o(InitSecurityBridge initSecurityBridge, String str, Map map) {
        initSecurityBridge.m29208l(map);
    }

    /* renamed from: t */
    public static final Unit m29205t(String str, final InitSecurityBridge initSecurityBridge, AbstractC20524f.b bVar) {
        if (str == null) {
            initSecurityBridge.m29212r("IUMIDComponent_TOKEN_UPDATE", str);
        } else {
            HashMap map = new HashMap(f23810g);
            map.put(APSecuritySdk.KEY_ENCODE_UMID, str);
            String strM66169c = AbstractC20679a.m66169c(AbstractC8160a.m30717b());
            if (strM66169c == null) {
                AbstractC8190i.m30865c("SecurityBridge", "utdid error", new Object[0]);
            } else {
                map.put("utdid", strM66169c);
            }
            APSecuritySdk.getInstance(AbstractC8160a.m30717b()).updateToken(map, new APSecuritySdk.InitResultListener() { // from class: kp.j
                @Override // com.alipay.apmobilesecuritysdk.face.APSecuritySdk.InitResultListener
                public final void onResult(APSecuritySdk.TokenResult tokenResult) {
                    InitSecurityBridge.m29206u(this.f54320a, tokenResult);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* renamed from: u */
    public static final void m29206u(InitSecurityBridge initSecurityBridge, APSecuritySdk.TokenResult tokenResult) {
        initSecurityBridge.m29212r("ASSSecureSdk_UpdateToken", tokenResult.umidToken);
    }

    @Override // com.aliexpress.module.launcher.task.AeTaggedTask
    /* renamed from: d */
    public void mo29207d(Application application, HashMap map) {
        m29208l(C19505a.m62524b("app_config", new InterfaceC19506b() { // from class: kp.k
            @Override // nr.InterfaceC19506b
            public final void onConfigUpdate(String str, Map map2) {
                InitSecurityBridge.m29204o(this.f54321a, str, map2);
            }
        }));
        if (f23811h) {
            m29209m();
            m29211q();
        }
    }

    /* renamed from: l */
    public final void m29208l(Map map) {
        if (map != null) {
            try {
                Boolean boolValueOf = Boolean.valueOf((String) map.get("security_bridge_switch"));
                Intrinsics.checkNotNullExpressionValue(boolValueOf, "valueOf(...)");
                f23811h = boolValueOf.booleanValue();
            } catch (Exception e11) {
                AbstractC8190i.m30865c("SecurityBridge", "Orange get config error" + e11.getLocalizedMessage(), new Object[0]);
            }
        }
    }

    /* renamed from: m */
    public final void m29209m() {
        HashMap map = new HashMap(f23810g);
        map.put(APSecuritySdk.KEY_ENCODE_UMID, "");
        String strM66169c = AbstractC20679a.m66169c(AbstractC8160a.m30717b());
        if (strM66169c == null) {
            AbstractC8190i.m30865c("SecurityBridge", "utdid error", new Object[0]);
        } else {
            map.put("utdid", strM66169c);
        }
        APSecuritySdk.getInstance(AbstractC8160a.m30717b()).setConfiguration(Configuration.getConfiguration(Configuration.Locale.America, 0));
        APSecuritySdk.getInstance(AbstractC8160a.m30717b()).initToken(map, new APSecuritySdk.InitResultListener() { // from class: kp.l
            @Override // com.alipay.apmobilesecuritysdk.face.APSecuritySdk.InitResultListener
            public final void onResult(APSecuritySdk.TokenResult tokenResult) {
                InitSecurityBridge.m29203n(this.f54322a, tokenResult);
            }
        });
    }

    /* renamed from: p */
    public final void m29210p(int i11) {
        Configuration configuration;
        if (i11 == 0) {
            configuration = Configuration.getConfiguration(Configuration.Locale.America, 0);
            Intrinsics.checkNotNullExpressionValue(configuration, "getConfiguration(...)");
        } else if (i11 == 1) {
            configuration = Configuration.getConfiguration(Configuration.Locale.America, 0);
            Intrinsics.checkNotNullExpressionValue(configuration, "getConfiguration(...)");
        } else if (i11 != 2) {
            configuration = Configuration.getConfiguration(Configuration.Locale.America, 0);
            Intrinsics.checkNotNullExpressionValue(configuration, "getConfiguration(...)");
        } else {
            configuration = Configuration.getConfiguration(Configuration.Locale.America, 0);
            Intrinsics.checkNotNullExpressionValue(configuration, "getConfiguration(...)");
        }
        APSecuritySdk.getInstance(AbstractC8160a.m30717b()).setConfiguration(configuration);
    }

    /* renamed from: q */
    public final void m29211q() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(IUMIDComponent.NOTIFICATION_UMID_DID_CHANGED);
        ContextCompat.m6911o(AbstractC8160a.m30717b(), new BroadcastReceiver() { // from class: com.aliexpress.app.init.tasks.InitSecurityBridge$subscribeUMIDUpdateEvent$receiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                Intrinsics.checkNotNullParameter(context, "context");
                if (intent != null) {
                    this.f23812a.m29210p(intent.getIntExtra("env", 0));
                    this.f23812a.m29213s(intent.getStringExtra("token"));
                }
            }
        }, intentFilter, 4);
    }

    /* renamed from: r */
    public final void m29212r(String str, String str2) {
        if (str2 == null) {
            AbstractC8190i.m30865c(str, "umidToken is null", new Object[0]);
            try {
                Properties properties = new Properties();
                properties.put("success", "false");
                TrackUtil.commitEvent(str, properties);
                return;
            } catch (Throwable th2) {
                AbstractC8190i.m30865c("SecurityBridge", str + "track error" + th2, new Object[0]);
                return;
            }
        }
        AbstractC8190i.m30867e(str, str2, new Object[0]);
        try {
            Properties properties2 = new Properties();
            properties2.put("success", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
            properties2.put(DictionaryKeys.V2_UMID, str2);
            TrackUtil.commitEvent(str, properties2);
        } catch (Throwable th3) {
            AbstractC8190i.m30865c("SecurityBridge", str + "track error" + th3, new Object[0]);
        }
    }

    /* renamed from: s */
    public final void m29213s(final String str) {
        AbstractC20523e.m65574b().m65568c(new AbstractC20524f.a() { // from class: kp.i
            @Override // p532qu.AbstractC20524f.a
            /* renamed from: a */
            public final Object mo552a(AbstractC20524f.b bVar) {
                return InitSecurityBridge.m29205t(str, this, bVar);
            }
        });
    }
}
