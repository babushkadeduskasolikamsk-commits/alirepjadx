package com.alibaba.p065ut.abtest;

import android.content.Context;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.text.TextUtils;
import androidx.annotation.Keep;
import com.alibaba.p065ut.abtest.C4517a;
import com.alibaba.p065ut.abtest.event.EventType;
import com.alibaba.p065ut.abtest.internal.bucketing.DefaultVariationSet;
import com.alibaba.p065ut.abtest.internal.bucketing.model.ExperimentActivateGroup;
import com.alibaba.p065ut.abtest.internal.windvane.UTABTestApiPlugin;
import com.alibaba.p065ut.abtest.internal.windvane.UTABTestApiPluginV2;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.Map;
import lc.C18909a;
import lc.C18910b;
import mc.C19089b;
import p245gc.InterfaceC14810a;
import p265hc.C15093a;
import p362kc.C17725a;
import p362kc.C17729e;
import p491pc.C20131b;
import p551rc.AbstractC20725a;
import p551rc.AbstractC20728d;
import p551rc.AbstractC20730f;
import p551rc.AbstractC20732h;
import p551rc.AbstractC20736l;
import p740xc.C22962b;
import p740xc.C22965e;
import vb0.AbstractC22480c;

@Keep
/* loaded from: classes4.dex */
public final class UTABTest {
    public static final String COMPONENT_NAV = "UTABTestNav";
    public static final String COMPONENT_URI = "Rewrite";
    private static final VariationSet EMPTY_VARIATION_SET = new DefaultVariationSet((ExperimentActivateGroup) null);
    private static final String TAG = "UTABTest";
    private static volatile boolean initialized = false;

    /* renamed from: com.alibaba.ut.abtest.UTABTest$a */
    public static class RunnableC4514a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f16314a;

        /* renamed from: b */
        public final /* synthetic */ Object f16315b;

        public RunnableC4514a(String str, Object obj) {
            this.f16314a = str;
            this.f16315b = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C19089b.m61191i().m61200j().mo69024d(this.f16314a, this.f16315b);
            } catch (Throwable th2) {
                AbstractC20728d.m66351i(UTABTest.TAG, th2.getMessage(), th2);
            }
        }
    }

    /* renamed from: com.alibaba.ut.abtest.UTABTest$b */
    public static class RunnableC4515b implements Runnable {
        public RunnableC4515b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C19089b.m61191i().m61207q()) {
                AbstractC20728d.m66360r(C19089b.m61191i().m61207q());
            }
            C19089b.m61191i().m61195d();
            AbstractC20725a.m66332g();
            AbstractC20725a.m66333h();
        }

        public /* synthetic */ RunnableC4515b(RunnableC4514a runnableC4514a) {
            this();
        }
    }

    /* renamed from: com.alibaba.ut.abtest.UTABTest$c */
    public static class RunnableC4516c implements Runnable {

        /* renamed from: a */
        public C4517a f16316a;

        /* renamed from: b */
        public boolean f16317b;

        public RunnableC4516c(C4517a c4517a, boolean z11) {
            this.f16316a = c4517a;
            this.f16317b = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC20728d.m66348f(UTABTest.TAG, "开始后台初始化任务");
            try {
                C19089b.m61191i().m61192a().mo57142a();
                try {
                    C20131b.m64526k();
                    if (this.f16316a.m18928b() != null) {
                        C19089b.m61191i().m61192a().mo57149h(this.f16316a.m18928b());
                    }
                    C19089b.m61191i().m61200j().mo69021a();
                    if (this.f16317b || !this.f16316a.m18930d()) {
                        C19089b.m61191i().m61196e().mo52693a();
                        C19089b.m61191i().m61209s(C19089b.m61191i().m61192a().getMethod());
                        C22965e.m72805a();
                        C15093a.m52690a();
                        C19089b.m61191i().m61199h();
                    }
                    try {
                        WVPluginManager.registerPlugin(UTABTestApiPlugin.API_NAME, (Class<? extends WVApiPlugin>) UTABTestApiPlugin.class);
                        WVPluginManager.registerPlugin(UTABTestApiPluginV2.API_NAME, (Class<? extends WVApiPlugin>) UTABTestApiPluginV2.class);
                    } catch (Throwable th2) {
                        if (this.f16317b) {
                            AbstractC20728d.m66352j(UTABTest.TAG, "初始化WindVane失败，不依赖WindVane功能请忽略。" + th2.getMessage());
                        } else {
                            AbstractC20728d.m66350h(UTABTest.TAG, "初始化WindVane失败，不依赖WindVane功能请忽略。" + th2.getMessage());
                        }
                    }
                    try {
                        AbstractC22480c.m71758a(new C22962b());
                    } catch (Throwable th3) {
                        if (this.f16317b) {
                            AbstractC20728d.m66352j(UTABTest.TAG, "初始化MTOP监听失败，不依赖无痕埋点功能请忽略。" + th3.getMessage());
                        } else {
                            AbstractC20728d.m66350h(UTABTest.TAG, "初始化MTOP监听失败，不依赖无痕埋点功能请忽略。" + th3.getMessage());
                        }
                    }
                    boolean unused = UTABTest.initialized = true;
                    if (this.f16317b || !this.f16316a.m18930d()) {
                        C19089b.m61191i().m61196e().mo52695c(true);
                    }
                    AbstractC20728d.m66348f(UTABTest.TAG, "结束后台初始化任务");
                    AbstractC20736l.m66405c(new RunnableC4515b(null), 4000L);
                } catch (Throwable th4) {
                    AbstractC20728d.m66351i(UTABTest.TAG, "初始化数据库失败", th4);
                    C19089b.m61191i().m61192a().mo57145d(true);
                }
            } catch (Throwable th5) {
                try {
                    AbstractC20728d.m66351i(UTABTest.TAG, "后台初始化失败", th5);
                } finally {
                    boolean unused2 = UTABTest.initialized = true;
                }
            }
        }
    }

    private UTABTest() {
    }

    public static VariationSet activate(String str, String str2) {
        return activate(str, str2, null, null);
    }

    public static void activateServer(String str) {
        activateServerInternal(str, null, false);
    }

    private static void activateServerInternal(String str, Object obj, boolean z11) {
        try {
            long jNanoTime = System.nanoTime();
            if (!C19089b.m61191i().m61192a().mo57146e()) {
                AbstractC20728d.m66357o(TAG, "一休已禁止使用。");
                return;
            }
            if (TextUtils.isEmpty(str)) {
                AbstractC20728d.m66357o(TAG, "激活服务端实验取消，数据为空。");
                return;
            }
            if (z11) {
                C19089b.m61191i().m61200j().mo69024d(str, obj);
            } else {
                AbstractC20736l.m66403a(new RunnableC4514a(str, obj));
            }
            long jNanoTime2 = System.nanoTime();
            if (z11) {
                AbstractC20725a.m66327b("activateServerSync", !TextUtils.isEmpty(str), jNanoTime2 - jNanoTime);
            } else {
                AbstractC20725a.m66327b("activateServer", !TextUtils.isEmpty(str), jNanoTime2 - jNanoTime);
            }
            AbstractC20728d.m66354l(TAG, "激活服务端实验，data=" + str);
            AbstractC20725a.m66326a("ExperimentActivateCounter", "activateServer");
        } catch (Throwable th2) {
            AbstractC20728d.m66351i(TAG, "activateServer failure", th2);
        }
    }

    public static void activateServerSync(String str) {
        activateServerInternal(str, null, true);
    }

    @Deprecated
    public static void addDataListener(String str, String str2, InterfaceC14810a interfaceC14810a) {
        try {
            if (!isInitialized()) {
                AbstractC20728d.m66355m(TAG, "请先调用 UTABTest.initialize() 方法初始化SDK。");
                return;
            }
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && interfaceC14810a != null) {
                AbstractC20728d.m66348f(TAG, "addDataListener. component=" + str + ", module=" + str2 + ", listener=" + interfaceC14810a);
                C19089b.m61191i().m61196e().mo52701i(str, str2, interfaceC14810a);
                return;
            }
            AbstractC20728d.m66357o(TAG, "参数不合法，组件名称，模块名称或监听回调为空！");
        } catch (Throwable th2) {
            AbstractC20728d.m66351i(TAG, "addDataListener failure", th2);
        }
    }

    public static String getAppActivateTrackId() {
        return C19089b.m61191i().m61200j().mo69025e();
    }

    public static VariationSet getVariations(String str, String str2) {
        return getVariations(str, str2, null);
    }

    public static synchronized void initialize(Context context, C4517a c4517a) {
        if (isInitialized()) {
            AbstractC20728d.m66355m(TAG, "SDK已初始化。");
        } else {
            initializeInternal(context, c4517a, false);
        }
    }

    private static void initializeInternal(Context context, C4517a c4517a, boolean z11) {
        AbstractC20728d.m66360r(false);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SDK开始初始化。是否同步初始化：");
        sb2.append(z11 ? "是" : "否");
        AbstractC20728d.m66348f(TAG, sb2.toString());
        long jNanoTime = System.nanoTime();
        AbstractC20730f.m66375g(context, "context is null");
        AbstractC20730f.m66375g(c4517a, "configuration is null");
        C19089b.m61191i().m61206p(context);
        C19089b.m61191i().m61211u(c4517a.m18927a());
        C19089b.m61191i().m61210t(c4517a.m18929c());
        C19089b.m61191i().m61212v(c4517a.m18930d());
        boolean zM66390d = AbstractC20732h.m66390d(context);
        if (zM66390d || !c4517a.m18930d()) {
            C19089b.m61191i().m61198g().mo57697b(EventType.ExperimentData, new C18909a());
            C19089b.m61191i().m61198g().mo57697b(EventType.User, new C18910b());
        }
        AbstractC20728d.m66348f(TAG, "当前环境：" + C19089b.m61191i().m61197f());
        if (z11) {
            new RunnableC4516c(c4517a, zM66390d).run();
        } else {
            AbstractC20736l.m66403a(new RunnableC4516c(c4517a, zM66390d));
        }
        AbstractC20728d.m66348f(TAG, "SDK初始化耗时：" + (System.nanoTime() - jNanoTime) + "ns");
    }

    public static synchronized void initializeSync(Context context, C4517a c4517a) {
        if (isInitialized()) {
            AbstractC20728d.m66355m(TAG, "SDK已初始化。");
        } else {
            initializeInternal(context, c4517a, true);
        }
    }

    public static boolean isInitialized() {
        return initialized;
    }

    public static C4517a.a newConfigurationBuilder() {
        return new C4517a.a();
    }

    @Deprecated
    public static void removeDataListener(String str, String str2) {
        removeDataListener(str, str2, null);
    }

    public static synchronized void updateUserAccount(String str, String str2) {
        try {
            AbstractC20728d.m66349g(TAG, "用户帐号信息发生变化。用户昵称=" + str + ", 用户ID=" + str2);
            if (!TextUtils.equals(C19089b.m61191i().m61204n(), str2)) {
                C19089b.m61191i().m61213w(str2);
                C19089b.m61191i().m61214x(str);
                C17729e c17729e = new C17729e();
                c17729e.m57702a(str2);
                c17729e.m57703b(str);
                C19089b.m61191i().m61198g().mo57696a(new C17725a(EventType.User, c17729e));
            }
        } finally {
        }
    }

    public static VariationSet activate(String str, String str2, Map<String, Object> map, Object obj) {
        String str3;
        String str4;
        VariationSet variationSetMo69022b;
        try {
            long jNanoTime = System.nanoTime();
            if (!isInitialized()) {
                AbstractC20728d.m66355m(TAG, "请先调用 UTABTest.initialize() 方法初始化SDK。");
                return EMPTY_VARIATION_SET;
            }
            if (!C19089b.m61191i().m61192a().mo57146e()) {
                AbstractC20728d.m66357o(TAG, "一休已禁止使用。");
                return EMPTY_VARIATION_SET;
            }
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                if (TextUtils.equals(COMPONENT_NAV, str) && !C19089b.m61191i().m61192a().mo57147f()) {
                    AbstractC20728d.m66357o(TAG, "统一跳转已禁止使用。");
                    return EMPTY_VARIATION_SET;
                }
                if (!TextUtils.equals(COMPONENT_NAV, str)) {
                    str3 = str2;
                    AbstractC20728d.m66354l(TAG, "开始激活实验方案，命名空间=" + str + ", 实验标识=" + str3);
                    str4 = str;
                    variationSetMo69022b = C19089b.m61191i().m61200j().mo69022b(str4, str3, map, true, obj);
                } else {
                    if (C19089b.m61191i().m61192a().mo57153l(str2)) {
                        AbstractC20728d.m66357o(TAG, "已禁止处理当前URL，来源URL=" + str2);
                        return EMPTY_VARIATION_SET;
                    }
                    AbstractC20728d.m66354l(TAG, "开始激活实验方案，来源URL=" + str2);
                    str3 = str2;
                    variationSetMo69022b = C19089b.m61191i().m61200j().mo69022b(COMPONENT_URI, str3, map, true, obj);
                    str4 = str;
                }
                String str5 = (TextUtils.equals(str4, COMPONENT_NAV) || TextUtils.equals(str4, COMPONENT_URI)) ? "url" : "variation";
                if (variationSetMo69022b == null) {
                    variationSetMo69022b = EMPTY_VARIATION_SET;
                }
                AbstractC20725a.m66327b(str5, variationSetMo69022b.size() > 0, System.nanoTime() - jNanoTime);
                if (variationSetMo69022b.size() != 0) {
                    AbstractC20725a.m66326a("ExperimentEffectiveCounter", str5);
                    if (AbstractC20728d.m66346d()) {
                        StringBuilder sb2 = new StringBuilder();
                        for (Variation variation : variationSetMo69022b) {
                            if (sb2.length() > 0) {
                                sb2.append(AVFSCacheConstants.COMMA_SEP);
                            }
                            sb2.append(variation.getName());
                            sb2.append("=");
                            sb2.append(variation.getValue(null));
                        }
                        AbstractC20728d.m66354l(TAG, "激活实验方案，命名空间=" + str4 + ", 实验标识=" + str3 + ", 实验分组ID=" + variationSetMo69022b.getExperimentBucketId() + ", 变量内容=" + sb2.toString());
                    } else {
                        AbstractC20728d.m66354l(TAG, "激活实验方案，命名空间=" + str4 + ", 实验标识=" + str3 + ", 实验分组ID=" + variationSetMo69022b.getExperimentBucketId() + ", 变量数量=" + variationSetMo69022b.size());
                    }
                } else if (TextUtils.equals(COMPONENT_NAV, str4)) {
                    AbstractC20728d.m66354l(TAG, "未激活实验方案，来源URL=" + str3);
                } else {
                    AbstractC20728d.m66354l(TAG, "未激活实验方案，命名空间=" + str4 + ", 实验标识=" + str3);
                }
                AbstractC20725a.m66326a("ExperimentActivateCounter", str5);
                return variationSetMo69022b;
            }
            AbstractC20728d.m66357o(TAG, "参数不合法，命名空间或实验标识为空！");
            return EMPTY_VARIATION_SET;
        } catch (Throwable th2) {
            AbstractC20728d.m66351i(TAG, "activate failure", th2);
            return EMPTY_VARIATION_SET;
        }
    }

    public static void activateServer(String str, Object obj) {
        activateServerInternal(str, obj, false);
    }

    public static void activateServerSync(String str, Object obj) {
        activateServerInternal(str, obj, true);
    }

    public static VariationSet getVariations(String str, String str2, Map<String, Object> map) {
        try {
            long jNanoTime = System.nanoTime();
            if (!isInitialized()) {
                AbstractC20728d.m66355m(TAG, "请先调用 UTABTest.initialize() 方法初始化SDK。");
                return EMPTY_VARIATION_SET;
            }
            if (!C19089b.m61191i().m61192a().mo57146e()) {
                AbstractC20728d.m66357o(TAG, "一休已禁止使用。");
                return EMPTY_VARIATION_SET;
            }
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                AbstractC20728d.m66354l(TAG, "开始获取实验变量，命名空间=" + str + ", 实验标识=" + str2);
                VariationSet variationSetMo69022b = C19089b.m61191i().m61200j().mo69022b(str, str2, map, false, null);
                if (variationSetMo69022b == null) {
                    variationSetMo69022b = EMPTY_VARIATION_SET;
                }
                AbstractC20725a.m66327b("variation", variationSetMo69022b.size() > 0, System.nanoTime() - jNanoTime);
                if (variationSetMo69022b.size() == 0) {
                    AbstractC20728d.m66354l(TAG, "未获取到实验变量，命名空间=" + str + ", 实验标识=" + str2);
                } else {
                    AbstractC20725a.m66326a("ExperimentEffectiveCounter", "variation");
                    AbstractC20728d.m66354l(TAG, "获取实验变量，命名空间=" + str + ", 实验标识=" + str2 + ", 实验分组ID=" + variationSetMo69022b.getExperimentBucketId() + ", 变量数量=" + variationSetMo69022b.size());
                }
                AbstractC20725a.m66326a("ExperimentActivateCounter", "variation");
                return variationSetMo69022b;
            }
            AbstractC20728d.m66357o(TAG, "参数不合法，组件名称或模块名称为空！");
            return EMPTY_VARIATION_SET;
        } catch (Throwable th2) {
            AbstractC20728d.m66351i(TAG, "getVariations failure", th2);
            return EMPTY_VARIATION_SET;
        }
    }

    @Deprecated
    public static void removeDataListener(String str, String str2, InterfaceC14810a interfaceC14810a) {
        try {
            if (!isInitialized()) {
                AbstractC20728d.m66355m(TAG, "请先调用 UTABTest.initialize() 方法初始化SDK。");
                return;
            }
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                AbstractC20728d.m66348f(TAG, "removeDataListener. component=" + str + ", module=" + str2 + ", listener=" + interfaceC14810a);
                C19089b.m61191i().m61196e().mo52699g(str, str2, interfaceC14810a);
                return;
            }
            AbstractC20728d.m66357o(TAG, "参数不合法，组件名称或模块名称为空！");
        } catch (Throwable th2) {
            AbstractC20728d.m66351i(TAG, "removeDataListener failure", th2);
        }
    }
}
