package com.p125uc.webview.export.business.setup;

import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import android.webkit.ValueCallback;
import com.p125uc.webview.export.Build;
import com.p125uc.webview.export.CDParamKeys;
import com.p125uc.webview.export.business.C13082a;
import com.p125uc.webview.export.cyclone.UCCyclone;
import com.p125uc.webview.export.cyclone.UCElapseTime;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.p125uc.webview.export.internal.setup.BaseSetupTask;
import com.p125uc.webview.export.internal.setup.C13194bt;
import com.p125uc.webview.export.internal.setup.C13209h;
import com.p125uc.webview.export.internal.setup.UCSetupException;
import com.p125uc.webview.export.internal.utility.C13254f;
import com.p125uc.webview.export.internal.utility.C13256h;
import com.p125uc.webview.export.internal.utility.C13258j;
import com.p125uc.webview.export.internal.utility.C13264p;
import com.p125uc.webview.export.internal.utility.Log;
import com.p125uc.webview.export.utility.SetupTask;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.uc.webview.export.business.setup.a */
/* loaded from: classes5.dex */
public class C13083a extends SetupTask {

    /* renamed from: a */
    private static final String f38905a = "a";

    /* renamed from: g */
    private a f38911g;

    /* renamed from: b */
    private C13082a f38906b = new C13082a();

    /* renamed from: c */
    private C13082a f38907c = new C13082a();

    /* renamed from: d */
    private C13082a f38908d = new C13082a();

    /* renamed from: e */
    private C13082a f38909e = new C13082a();

    /* renamed from: f */
    private C13082a f38910f = new C13082a();

    /* renamed from: h */
    private ValueCallback<BaseSetupTask> f38912h = new C13091i(this);

    /* renamed from: i */
    private ValueCallback<BaseSetupTask> f38913i = new C13092j(this);

    /* renamed from: j */
    private ValueCallback<BaseSetupTask> f38914j = new C13093k(this);

    /* renamed from: k */
    private ValueCallback<BaseSetupTask> f38915k = new C13094l(this);

    /* renamed from: l */
    private ValueCallback<BaseSetupTask> f38916l = new C13095m(this);

    /* renamed from: m */
    private Map<String, Pair<ValueCallback<BaseSetupTask>, ValueCallback<BaseSetupTask>>> f38917m = new C13096n(this);

    /* renamed from: n */
    private Map<String, String> f38918n = new C13097o(this);

    /* renamed from: b */
    public static /* synthetic */ void m46876b() {
    }

    /* renamed from: g */
    private void m46888g() {
        m46870a(new C13085c(this));
    }

    /* renamed from: i */
    private void m46892i() {
        m46870a(new C13088f(this));
    }

    @Override // com.p125uc.webview.export.internal.setup.UCAsyncTask, java.lang.Runnable
    public void run() {
        String str;
        String str2 = "OPTION_CONTEXT is null.";
        String str3 = f38905a;
        Log.m47241d(str3, ".run begin.");
        this.f38911g = new a(this, (byte) 0);
        try {
            this.f38906b.m46862a(C13082a.d.f38894a);
            try {
                this.f38908d.m46862a(C13082a.b.f38874a);
                if (C13264p.m47394a(getOption(UCCore.OPTION_CONTEXT))) {
                    this.f38908d.m46862a(C13082a.b.f38878e);
                    str = "OPTION_CONTEXT is null.";
                } else if (C13264p.m47395a((String) this.mOptions.get(UCCore.OPTION_NEW_UCM_ZIP_FILE))) {
                    this.f38908d.m46862a(C13082a.b.f38875b);
                    str = "OPTION_NEW_UCM_ZIP_FILE is empty.";
                } else if (C13264p.m47395a((String) this.mOptions.get(UCCore.OPTION_BUSINESS_DECOMPRESS_ROOT_PATH))) {
                    this.f38908d.m46862a(C13082a.b.f38876c);
                    str = "OPTION_BUSINESS_DECOMPRESS_ROOT_PATH is empty.";
                } else if (C13264p.m47394a(this.mOptions.get(UCCore.OPTION_FORCE_USE_BUSINESS_DECOMPRESS_ROOT_PATH))) {
                    this.f38908d.m46862a(C13082a.b.f38877d);
                    str = "OPTION_FORCE_USE_BUSINESS_DECOMPRESS_ROOT_PATH is null.";
                } else if (!C13264p.m47395a((String) this.mOptions.get(UCCore.OPTION_OLD_DEX_DIR_PATH)) && C13264p.m47394a(getOption(UCCore.OPTION_PROMISE_SPECIAL_VERSION_CORE_INIT))) {
                    this.f38908d.m46862a(C13082a.b.f38879f);
                    str = "OPTION_OLD_DEX_DIR_PATH not empty but OPTION_PROMISE_SPECIAL_VERSION_CORE_INIT is null.";
                } else if (!C13264p.m47393a((Boolean) getOption(UCCore.OPTION_UCMOBILE_INIT)) || C13264p.m47424h()) {
                    str = null;
                } else {
                    this.f38908d.m46862a(C13082a.b.f38880g);
                    str = "OPTION_UCMOBILE_INIT is true but Class.forName(\"com.uc.webview.browser.BrowserCore\") exception.";
                }
                if (!C13264p.m47395a(str)) {
                    throw new UCSetupException(7001, str);
                }
                this.f38909e.m46862a(C13082a.a.f38854b);
                if (C13098p.m46908b((String) getOption(UCCore.OPTION_BUSINESS_DECOMPRESS_ROOT_PATH), (String) getOption(UCCore.OPTION_NEW_UCM_ZIP_FILE))) {
                    this.f38909e.m46862a(C13082a.a.f38856d);
                    if (!C13264p.m47393a((Boolean) getOption(UCCore.OPTION_SKIP_PRECONDITIONS_IO_CHECK))) {
                        long jM46881d = m46881d(m46887f());
                        if (0 != jM46881d) {
                            this.f38909e.m46862a(jM46881d);
                        }
                    }
                    Log.m47241d(str3, ".run readyDecompressAndODex && checkNewCoreFileExistsAndPermissions.");
                    m46870a(new C13086d(this));
                    this.f38906b.m46862a(C13082a.d.f38895b);
                    a aVar = this.f38911g;
                    aVar.f38920b = String.valueOf(aVar.f38919a.getMilis());
                    a aVar2 = this.f38911g;
                    aVar2.f38921c = String.valueOf(aVar2.f38919a.getMilisCpu());
                    Log.m47241d(str3, "mInitStat：" + this.f38906b.f38852a);
                    Log.m47241d(str3, "checkMillis：" + this.f38911g.f38920b);
                    return;
                }
                this.f38910f.m46862a(C13082a.a.f38855c);
                long jM46877c = m46877c((String) this.mOptions.get(UCCore.OPTION_OLD_DEX_DIR_PATH));
                if (0 == jM46877c) {
                    Log.m47241d(str3, ".run checkOldCoreCompatibleAndFileExistsPermissions.");
                    m46891h();
                    this.f38906b.m46862a(C13082a.d.f38896c);
                    a aVar3 = this.f38911g;
                    aVar3.f38920b = String.valueOf(aVar3.f38919a.getMilis());
                    a aVar4 = this.f38911g;
                    aVar4.f38921c = String.valueOf(aVar4.f38919a.getMilisCpu());
                    Log.m47241d(str3, "mInitStat：" + this.f38906b.f38852a);
                    Log.m47241d(str3, "checkMillis：" + this.f38911g.f38920b);
                    return;
                }
                this.f38910f.m46862a(jM46877c);
                Log.m47241d(str3, ".run initNewCoreByZipFile.");
                m46888g();
                this.f38906b.m46862a(C13082a.d.f38897d);
                a aVar5 = this.f38911g;
                aVar5.f38920b = String.valueOf(aVar5.f38919a.getMilis());
                a aVar6 = this.f38911g;
                aVar6.f38921c = String.valueOf(aVar6.f38919a.getMilisCpu());
                Log.m47241d(str3, "mInitStat：" + this.f38906b.f38852a);
                Log.m47241d(str3, "checkMillis：" + this.f38911g.f38920b);
            } catch (UCSetupException e11) {
                String str4 = f38905a;
                Log.m47242d(str4, "checkInputConditions failure message: ", e11);
                if (e11.errCode() != 7001) {
                    throw e11;
                }
                try {
                    if (C13264p.m47394a(getOption(UCCore.OPTION_CONTEXT))) {
                        this.f38908d.m46862a(C13082a.b.f38878e);
                    } else if (!CDParamKeys.CD_VALUE_LOAD_POLICY_SHARE_CORE.equals(UCCore.getParam(CDParamKeys.CD_KEY_SHARE_CORE_CLIENT_LOAD_POLICY))) {
                        this.f38908d.m46862a(C13082a.b.f38881h);
                        str2 = "shareCoreLoadPolicy not equals sc_lshco";
                    } else if (C13264p.m47395a(UCCore.getParam(CDParamKeys.CD_KEY_SHARE_CORE_COMMONALITY_TARGET_FPATH))) {
                        this.f38908d.m46862a(C13082a.b.f38882i);
                        str2 = "CD_KEY_SHARE_CORE_COMMONALITY_TARGET_FPATH is empty.";
                    } else if (C13264p.m47395a(UCCore.getParam(CDParamKeys.CD_KEY_SHARE_CORE_CLIENT_SPECIAL_HOST_PKG_NAME_LIST))) {
                        this.f38908d.m46862a(C13082a.b.f38883j);
                        str2 = "CD_KEY_SHARE_CORE_CLIENT_SPECIAL_HOST_PKG_NAME_LIST is empty.";
                    } else if (C13264p.m47395a(UCCore.getParam(CDParamKeys.CD_KEY_SHARE_CORE_CLIENT_UCM_VERSIONS))) {
                        this.f38908d.m46862a(C13082a.b.f38884k);
                        str2 = "CD_KEY_SHARE_CORE_CLIENT_UCM_VERSIONS is empty.";
                    } else if (C13258j.m47323b(getContext())) {
                        str2 = null;
                    } else {
                        this.f38908d.m46862a(C13082a.b.f38885l);
                        str2 = "Sdcard配置及权限校验失败.";
                    }
                } catch (UCSetupException e12) {
                    Log.m47242d(f38905a, "checkShareCore failure message: ", e12);
                    m46895j();
                }
                if (!C13264p.m47395a(str2)) {
                    throw new UCSetupException(7003, str2);
                }
                Log.m47241d(str4, ".run initShareCore.");
                m46892i();
                this.f38906b.m46862a(C13082a.d.f38903j);
                a aVar7 = this.f38911g;
                aVar7.f38920b = String.valueOf(aVar7.f38919a.getMilis());
                a aVar8 = this.f38911g;
                aVar8.f38921c = String.valueOf(aVar8.f38919a.getMilisCpu());
                String str5 = f38905a;
                Log.m47241d(str5, "mInitStat：" + this.f38906b.f38852a);
                Log.m47241d(str5, "checkMillis：" + this.f38911g.f38920b);
            }
        } catch (Throwable th2) {
            a aVar9 = this.f38911g;
            aVar9.f38920b = String.valueOf(aVar9.f38919a.getMilis());
            a aVar10 = this.f38911g;
            aVar10.f38921c = String.valueOf(aVar10.f38919a.getMilisCpu());
            String str6 = f38905a;
            Log.m47241d(str6, "mInitStat：" + this.f38906b.f38852a);
            Log.m47241d(str6, "checkMillis：" + this.f38911g.f38920b);
            throw th2;
        }
    }

    /* renamed from: com.uc.webview.export.business.setup.a$a */
    public class a {

        /* renamed from: a */
        UCElapseTime f38919a;

        /* renamed from: b */
        String f38920b;

        /* renamed from: c */
        String f38921c;

        /* renamed from: d */
        String f38922d;

        /* renamed from: e */
        String f38923e;

        /* renamed from: f */
        String f38924f;

        /* renamed from: g */
        String f38925g;

        private a() {
            this.f38919a = new UCElapseTime();
        }

        public /* synthetic */ a(C13083a c13083a, byte b11) {
            this();
        }
    }

    /* renamed from: e */
    private SetupTask m46885e() {
        if (!C13264p.m47393a((Boolean) getOption(UCCore.OPTION_UCMOBILE_INIT))) {
            return UCCore.setup(UCCore.OPTION_CONTEXT, this.mOptions.get(UCCore.OPTION_CONTEXT));
        }
        try {
            return (SetupTask) UCCyclone.invoke(null, Class.forName("com.uc.webview.browser.BrowserCore"), UCCore.LEGACY_EVENT_SETUP, new Class[]{String.class, Object.class}, new Object[]{UCCore.OPTION_CONTEXT, this.mOptions.get(UCCore.OPTION_CONTEXT)});
        } catch (Exception e11) {
            throw new UCSetupException(e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public String m46887f() {
        File file = new File(UCCore.getExtractDirPath((String) this.mOptions.get(UCCore.OPTION_BUSINESS_DECOMPRESS_ROOT_PATH), (String) this.mOptions.get(UCCore.OPTION_NEW_UCM_ZIP_FILE)));
        if (!file.exists()) {
            file = new File(UCCore.getExtractDirPath(C13264p.m47376a(getContext(), "decompresses2").getAbsolutePath(), (String) this.mOptions.get(UCCore.OPTION_NEW_UCM_ZIP_FILE)));
        }
        return file.getAbsolutePath();
    }

    /* renamed from: g */
    public static /* synthetic */ void m46889g(C13083a c13083a) {
        c13083a.f38907c.m46862a(c13083a.f38906b.f38852a);
        C13084b c13084b = new C13084b(c13083a);
        for (Map.Entry<String, String> entry : c13084b.entrySet()) {
            IWaStat.WaStat.stat(entry.getKey(), entry.getValue());
        }
        Log.m47241d(f38905a, "processStatMaps: " + c13084b);
    }

    /* renamed from: h */
    private void m46891h() {
        m46870a(new C13087e(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x001e  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void m46893i(com.p125uc.webview.export.business.setup.C13083a r5) {
        /*
            java.lang.String r0 = "bo_dec_odex_wm"
            java.lang.Object r0 = r5.getOption(r0)
            if (r0 == 0) goto L1e
            boolean r1 = r0 instanceof java.lang.Long
            if (r1 == 0) goto L13
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            goto L20
        L13:
            boolean r1 = r0 instanceof java.lang.Integer
            if (r1 == 0) goto L1e
            java.lang.Integer r0 = (java.lang.Integer) r0
            long r0 = r0.longValue()
            goto L20
        L1e:
            r0 = 3000(0xbb8, double:1.482E-320)
        L20:
            java.lang.String r2 = "CONTEXT"
            android.content.Context r3 = r5.getContext()
            com.uc.webview.export.utility.SetupTask r2 = com.p125uc.webview.export.business.BusinessWrapper.decompressAndODex(r2, r3)
            java.lang.String r3 = "o_flag_odex_done"
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            com.uc.webview.export.internal.setup.BaseSetupTask r2 = r2.setup(r3, r4)
            com.uc.webview.export.utility.SetupTask r2 = (com.p125uc.webview.export.utility.SetupTask) r2
            java.lang.String r3 = "bo_new_ucm_zf"
            java.lang.Object r3 = r5.getOption(r3)
            java.lang.String r4 = "ucmZipFile"
            com.uc.webview.export.internal.setup.BaseSetupTask r2 = r2.setup(r4, r3)
            com.uc.webview.export.utility.SetupTask r2 = (com.p125uc.webview.export.utility.SetupTask) r2
            java.lang.String r3 = "bo_new_ucm_z_type"
            java.lang.Object r3 = r5.getOption(r3)
            java.lang.String r4 = "o_zio_file_type"
            com.uc.webview.export.internal.setup.BaseSetupTask r2 = r2.setup(r4, r3)
            com.uc.webview.export.utility.SetupTask r2 = (com.p125uc.webview.export.utility.SetupTask) r2
            java.lang.String r3 = "bo_dec_r_p"
            java.lang.Object r3 = r5.getOption(r3)
            java.lang.String r4 = "bo_dec_root_dir"
            com.uc.webview.export.internal.setup.BaseSetupTask r2 = r2.setup(r4, r3)
            com.uc.webview.export.utility.SetupTask r2 = (com.p125uc.webview.export.utility.SetupTask) r2
            java.lang.String r3 = "bo_del_aft_extract"
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            com.uc.webview.export.internal.setup.BaseSetupTask r2 = r2.setup(r3, r4)
            com.uc.webview.export.utility.SetupTask r2 = (com.p125uc.webview.export.utility.SetupTask) r2
            java.lang.String r3 = "provided_keys"
            java.lang.Object r4 = r5.getOption(r3)
            com.uc.webview.export.internal.setup.BaseSetupTask r2 = r2.setup(r3, r4)
            com.uc.webview.export.utility.SetupTask r2 = (com.p125uc.webview.export.utility.SetupTask) r2
            java.lang.String r3 = "bo_dec_cl"
            java.lang.Object r4 = r5.getOption(r3)
            com.uc.webview.export.internal.setup.BaseSetupTask r2 = r2.setup(r3, r4)
            com.uc.webview.export.utility.SetupTask r2 = (com.p125uc.webview.export.utility.SetupTask) r2
            java.lang.String r3 = "bo_dec_odex_cb"
            java.lang.Object r4 = r5.getOption(r3)
            com.uc.webview.export.internal.setup.BaseSetupTask r2 = r2.setup(r3, r4)
            com.uc.webview.export.utility.SetupTask r2 = (com.p125uc.webview.export.utility.SetupTask) r2
            java.lang.String r3 = "VERIFY_POLICY"
            java.lang.Object r5 = r5.getOption(r3)
            com.uc.webview.export.internal.setup.BaseSetupTask r5 = r2.setup(r3, r5)
            com.uc.webview.export.utility.SetupTask r5 = (com.p125uc.webview.export.utility.SetupTask) r5
            r5.start(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p125uc.webview.export.business.setup.C13083a.m46893i(com.uc.webview.export.business.setup.a):void");
    }

    /* renamed from: j */
    private void m46895j() {
        m46870a(new C13089g(this));
    }

    /* renamed from: a */
    private void m46869a(BaseSetupTask baseSetupTask) {
        for (Map.Entry<String, Pair<ValueCallback<BaseSetupTask>, ValueCallback<BaseSetupTask>>> entry : this.f38917m.entrySet()) {
            String key = entry.getKey();
            Iterator<Map.Entry<String, String>> it = this.f38918n.entrySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    Map.Entry<String, String> next = it.next();
                    if (next.getKey().equals(key)) {
                        key = next.getValue();
                        break;
                    }
                }
            }
            baseSetupTask.onEvent(key, (ValueCallback) entry.getValue().second);
        }
    }

    /* renamed from: c */
    private void m46880c() {
        for (Map.Entry<String, Pair<ValueCallback<BaseSetupTask>, ValueCallback<BaseSetupTask>>> entry : this.f38917m.entrySet()) {
            Object callback = getCallback(entry.getKey());
            if (callback != null) {
                entry.setValue(new Pair<>(callback, entry.getValue().second));
            }
        }
    }

    /* renamed from: d */
    private long m46881d(String str) {
        String str2 = null;
        try {
            File file = new File(str);
            if (!file.exists()) {
                String str3 = "check new core files, " + str + " not exists!";
                long j11 = C13082a.a.f38857e;
                if (!C13264p.m47395a(str3)) {
                    Log.m47241d(f38905a, str3);
                }
                return j11;
            }
            DexClassLoader dexClassLoaderM46874b = m46874b(str);
            if (dexClassLoaderM46874b == null) {
                long j12 = C13082a.a.f38858f;
                if (!C13264p.m47395a("check new core files, create sdk_shell dexLoader failure!")) {
                    Log.m47241d(f38905a, "check new core files, create sdk_shell dexLoader failure!");
                }
                return j12;
            }
            long jM46863a = m46863a(file, dexClassLoaderM46874b);
            if (0 == jM46863a) {
                return 0L;
            }
            if (!C13264p.m47395a("check new core files, file exists and permission failure!")) {
                Log.m47241d(f38905a, "check new core files, file exists and permission failure!");
            }
            return jM46863a;
        } catch (Throwable th2) {
            try {
                str2 = "check new core files exception!" + th2.getMessage();
                long j13 = C13082a.a.f38862j;
                if (!C13264p.m47395a(str2)) {
                    Log.m47241d(f38905a, str2);
                }
                return j13;
            } finally {
                if (!C13264p.m47395a(str2)) {
                    Log.m47241d(f38905a, str2);
                }
            }
        }
    }

    /* renamed from: b */
    private DexClassLoader m46874b(String str) {
        Context context = (Context) getOption(UCCore.OPTION_CONTEXT);
        File file = new File(str);
        try {
            String absolutePath = new File(file, "sdk_shell.jar").getAbsolutePath();
            Integer num = (Integer) this.mOptions.get(UCCore.OPTION_VERIFY_POLICY);
            if (num != null && (num.intValue() & 1) != 0) {
                C13209h.m47102a(context, num, absolutePath);
            }
            return new DexClassLoader(absolutePath, UCCore.getODexDirPath(context, file.getAbsolutePath()), "", C13083a.class.getClassLoader());
        } catch (Throwable unused) {
            Log.m47241d(f38905a, "create sdk_shell dexLoader failure!");
            return null;
        }
    }

    /* renamed from: c */
    private long m46877c(String str) {
        String str2;
        long jM46863a;
        StringBuilder sb2;
        String string;
        String str3 = f38905a;
        Log.m47241d(str3, ".checkCoreCompatibleAndFileExistsPermissions " + str);
        String str4 = null;
        try {
            File file = new File(str);
            if (!file.exists()) {
                str2 = "check new core files, " + str + " not exists!";
                jM46863a = C13082a.a.f38857e;
                if (!C13264p.m47395a(str2)) {
                    sb2 = new StringBuilder(".checkCoreCompatibleAndFileExistsPermissions ");
                }
                return jM46863a;
            }
            DexClassLoader dexClassLoaderM46874b = m46874b(str);
            if (dexClassLoaderM46874b == null) {
                str2 = "check old core files, create sdk_shell dexLoader failure!";
                jM46863a = C13082a.a.f38858f;
                if (C13264p.m47395a("check old core files, create sdk_shell dexLoader failure!")) {
                    return jM46863a;
                }
                sb2 = new StringBuilder(".checkCoreCompatibleAndFileExistsPermissions ");
            } else {
                String strM47302b = C13256h.m47302b(dexClassLoaderM46874b);
                if (C13264p.m47395a(strM47302b)) {
                    str2 = "check old core files, get core version failure!";
                    jM46863a = C13082a.a.f38859g;
                    if (C13264p.m47395a("check old core files, get core version failure!")) {
                        return jM46863a;
                    }
                    sb2 = new StringBuilder(".checkCoreCompatibleAndFileExistsPermissions ");
                } else {
                    UCCore.Callable callable = (UCCore.Callable) getOption(UCCore.OPTION_PROMISE_SPECIAL_VERSION_CORE_INIT);
                    if (callable != null && ((Boolean) callable.call(strM47302b)).booleanValue()) {
                        if (!m46871a(Build.Version.NAME, Build.Version.SUPPORT_U4_MIN, strM47302b, C13256h.m47303c(dexClassLoaderM46874b))) {
                            str2 = "check old core files, version compatible failure!";
                            jM46863a = C13082a.a.f38861i;
                            if (C13264p.m47395a("check old core files, version compatible failure!")) {
                                return jM46863a;
                            }
                            sb2 = new StringBuilder(".checkCoreCompatibleAndFileExistsPermissions ");
                        } else {
                            if (C13264p.m47405b((Boolean) getOption(UCCore.OPTION_SKIP_PRECONDITIONS_IO_CHECK))) {
                                jM46863a = m46863a(file, dexClassLoaderM46874b);
                                if (0 != jM46863a) {
                                    if (C13264p.m47395a("check old core files, file exists and permission failure!")) {
                                        return jM46863a;
                                    }
                                    string = ".checkCoreCompatibleAndFileExistsPermissions check old core files, file exists and permission failure!";
                                    Log.m47241d(str3, string);
                                    return jM46863a;
                                }
                            }
                            if (!C13264p.m47395a((String) null)) {
                                Log.m47241d(str3, ".checkCoreCompatibleAndFileExistsPermissions " + ((String) null));
                            }
                            return 0L;
                        }
                    } else {
                        str2 = "check callable permission failure!";
                        jM46863a = C13082a.a.f38860h;
                        if (C13264p.m47395a("check callable permission failure!")) {
                            return jM46863a;
                        }
                        sb2 = new StringBuilder(".checkCoreCompatibleAndFileExistsPermissions ");
                    }
                }
            }
            sb2.append(str2);
            string = sb2.toString();
            Log.m47241d(str3, string);
            return jM46863a;
        } catch (Throwable th2) {
            try {
                str4 = "check old core files exception!" + th2.getMessage();
                return C13082a.a.f38862j;
            } finally {
                if (!C13264p.m47395a(str4)) {
                    Log.m47241d(f38905a, ".checkCoreCompatibleAndFileExistsPermissions " + str4);
                }
            }
        }
    }

    /* renamed from: a */
    private static final int[] m46872a(String str) {
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length > 3) {
            return new int[]{Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), Integer.parseInt(strArrSplit[3])};
        }
        return null;
    }

    /* renamed from: a */
    private static final boolean m46871a(String str, String str2, String str3, String str4) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        try {
            String str5 = f38905a;
            Log.m47241d(str5, "sdk版本:" + str);
            Log.m47241d(str5, "sdk支持的最小内核版本:" + str2);
            Log.m47241d(str5, "内核版本:" + str3);
            Log.m47241d(str5, "内核支持的最小sdk版本:" + str4);
            int[] iArrM46872a = m46872a(str3);
            int[] iArrM46872a2 = m46872a(str2);
            if (iArrM46872a != null && iArrM46872a2 != null) {
                int i19 = iArrM46872a[0];
                int i21 = iArrM46872a2[0];
                if (i19 >= i21 && (i19 != i21 || ((i15 = iArrM46872a[1]) >= (i16 = iArrM46872a2[1]) && (i15 != i16 || ((i17 = iArrM46872a[2]) >= (i18 = iArrM46872a2[2]) && (i17 != i18 || iArrM46872a[3] >= iArrM46872a2[3])))))) {
                    int[] iArrM46872a3 = m46872a(str);
                    int[] iArrM46872a4 = m46872a(str4);
                    if (iArrM46872a3 != null && iArrM46872a4 != null) {
                        int i22 = iArrM46872a3[0];
                        int i23 = iArrM46872a4[0];
                        if (i22 >= i23 && (i22 != i23 || ((i11 = iArrM46872a3[1]) >= (i12 = iArrM46872a4[1]) && (i11 != i12 || ((i13 = iArrM46872a3[2]) >= (i14 = iArrM46872a4[2]) && (i13 != i14 || iArrM46872a3[3] >= iArrM46872a4[3])))))) {
                            return true;
                        }
                        Log.m47241d(str5, "最小SDK版本不通过");
                    }
                    return false;
                }
                Log.m47241d(str5, "最小内核版本不通过");
            }
            return false;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    private static long m46864a(File file, String[] strArr) {
        int i11;
        int i12;
        String str;
        long j11;
        String str2;
        StringBuilder sb2;
        String str3 = null;
        try {
            if (strArr.length <= 0) {
                str = "so file array is empty.";
                j11 = C13082a.a.f38863k;
                if (!C13264p.m47395a("so file array is empty.")) {
                    str2 = f38905a;
                    sb2 = new StringBuilder(".checkFilesExistsAndPermissions failure, because ");
                }
                return j11;
            }
            if (!C13264p.m47404b(file, file)) {
                str = "root dir modifyFilePermissionsDirFromTo failure.";
                j11 = C13082a.a.f38864l;
                if (C13264p.m47395a("root dir modifyFilePermissionsDirFromTo failure.")) {
                    return j11;
                }
                str2 = f38905a;
                sb2 = new StringBuilder(".checkFilesExistsAndPermissions failure, because ");
            } else {
                String[] strArr2 = {"core.jar", "sdk_shell.jar"};
                while (i11 < 2) {
                    File file2 = new File(file, strArr2[i11]);
                    i11 = (file2.exists() && C13254f.m47293a(file2)) ? i11 + 1 : 0;
                    str = file2.getName() + " not exists or setReadable failure.";
                    j11 = C13082a.a.f38865m;
                    if (C13264p.m47395a(str)) {
                        return j11;
                    }
                    str2 = f38905a;
                    sb2 = new StringBuilder(".checkFilesExistsAndPermissions failure, because ");
                }
                File file3 = new File(file, C13194bt.ASSETS_DIR);
                if (!C13264p.m47404b(file3, file)) {
                    str = "resource dir modifyFilePermissionsDirFromTo failure.";
                    j11 = C13082a.a.f38866n;
                    if (C13264p.m47395a("resource dir modifyFilePermissionsDirFromTo failure.")) {
                        return j11;
                    }
                    str2 = f38905a;
                    sb2 = new StringBuilder(".checkFilesExistsAndPermissions failure, because ");
                } else {
                    File[] fileArrListFiles = C13264p.m47397b(file3, C13194bt.RES_PAKS_DIR_NAME).listFiles();
                    int length = fileArrListFiles.length;
                    while (i12 < length) {
                        File file4 = fileArrListFiles[i12];
                        i12 = (file4.exists() && C13254f.m47293a(file4)) ? i12 + 1 : 0;
                        str = file4.getName() + " not exists or setReadable failure.";
                        j11 = C13082a.a.f38867o;
                        if (C13264p.m47395a(str)) {
                            return j11;
                        }
                        str2 = f38905a;
                        sb2 = new StringBuilder(".checkFilesExistsAndPermissions failure, because ");
                    }
                    File parentFile = new File(C13264p.m47382a(file, strArr[0])).getParentFile();
                    if (!C13264p.m47404b(parentFile, file)) {
                        str = "so dir modifyFilePermissionsDirFromTo failure.";
                        j11 = C13082a.a.f38868p;
                        if (C13264p.m47395a("so dir modifyFilePermissionsDirFromTo failure.")) {
                            return j11;
                        }
                        str2 = f38905a;
                        sb2 = new StringBuilder(".checkFilesExistsAndPermissions failure, because ");
                    } else {
                        if (parentFile.exists() && C13254f.m47293a(parentFile)) {
                            for (String str4 : strArr) {
                                File file5 = new File(parentFile, str4);
                                if (!file5.exists()) {
                                    str = file5.getName() + " not exists.";
                                    j11 = C13082a.a.f38870r;
                                    if (C13264p.m47395a(str)) {
                                        return j11;
                                    }
                                    str2 = f38905a;
                                    sb2 = new StringBuilder(".checkFilesExistsAndPermissions failure, because ");
                                } else if (!C13254f.m47294b(file5)) {
                                    str = file5.getName() + " setExecutable failure.";
                                    j11 = C13082a.a.f38871s;
                                    if (C13264p.m47395a(str)) {
                                        return j11;
                                    }
                                    str2 = f38905a;
                                    sb2 = new StringBuilder(".checkFilesExistsAndPermissions failure, because ");
                                } else if (!C13254f.m47293a(file5)) {
                                    str = file5.getName() + " setReadable failure.";
                                    j11 = C13082a.a.f38872t;
                                    if (C13264p.m47395a(str)) {
                                        return j11;
                                    }
                                    str2 = f38905a;
                                    sb2 = new StringBuilder(".checkFilesExistsAndPermissions failure, because ");
                                }
                            }
                        }
                        str = parentFile.getName() + " not exists or setReadable failure.";
                        j11 = C13082a.a.f38869q;
                        if (C13264p.m47395a(str)) {
                            return j11;
                        }
                        str2 = f38905a;
                        sb2 = new StringBuilder(".checkFilesExistsAndPermissions failure, because ");
                    }
                }
            }
            sb2.append(str);
            Log.m47241d(str2, sb2.toString());
            return j11;
        } catch (Throwable th2) {
            try {
                str3 = "exception " + th2.getMessage();
                long j12 = C13082a.a.f38873u;
                if (!C13264p.m47395a(str3)) {
                    Log.m47241d(f38905a, ".checkFilesExistsAndPermissions failure, because " + str3);
                }
                return j12;
            } finally {
                if (!C13264p.m47395a(str3)) {
                    Log.m47241d(f38905a, ".checkFilesExistsAndPermissions failure, because " + str3);
                }
            }
        }
    }

    /* renamed from: a */
    private static long m46863a(File file, DexClassLoader dexClassLoader) {
        return m46864a(file, C13256h.m47306f(dexClassLoader));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private void m46870a(Map<String, Object> map) {
        String key;
        String string;
        try {
            ValueCallback valueCallback = (ValueCallback) getOption(UCCore.OPTION_START_INIT_UC_CORE);
            if (valueCallback != null) {
                Bundle bundle = new Bundle();
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    if (entry.getValue() instanceof String) {
                        key = entry.getKey();
                        string = (String) entry.getValue();
                    } else {
                        key = entry.getKey();
                        string = entry.getValue() == null ? "null" : entry.getValue().toString();
                    }
                    bundle.putString(key, string);
                }
                valueCallback.onReceiveValue(bundle);
            }
        } catch (Throwable th2) {
            Log.m47242d(f38905a, "init core callback", th2);
        }
        Log.m47241d(f38905a, "initCore options: " + map);
        m46880c();
        SetupTask setupTaskM46885e = m46885e();
        ((SetupTask) ((SetupTask) ((SetupTask) ((SetupTask) setupTaskM46885e.setOptions(this.mOptions)).setParent(this)).setCallbacks(this.mCallbacks)).setup(UCCore.OPTION_DECOMPRESS_ROOT_DIR, this.mOptions.get(UCCore.OPTION_BUSINESS_DECOMPRESS_ROOT_PATH))).setAsDefault();
        m46869a((BaseSetupTask) setupTaskM46885e);
        for (Map.Entry<String, Object> entry2 : map.entrySet()) {
            setupTaskM46885e.setup(entry2.getKey(), entry2.getValue());
        }
        setupTaskM46885e.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m46868a(C13083a c13083a, String str, BaseSetupTask baseSetupTask) {
        ValueCallback valueCallback;
        for (Map.Entry<String, Pair<ValueCallback<BaseSetupTask>, ValueCallback<BaseSetupTask>>> entry : c13083a.f38917m.entrySet()) {
            if (str.equals(entry.getKey()) && (valueCallback = (ValueCallback) entry.getValue().first) != null) {
                try {
                    valueCallback.onReceiveValue(baseSetupTask != 0 ? baseSetupTask : c13083a);
                } catch (Throwable th2) {
                    Log.m47242d(f38905a, str + " callback", th2);
                }
            }
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m46867a(C13083a c13083a, String str) {
        C13090h c13090h = new C13090h(c13083a, str);
        IWaStat.WaStat.statAKV(new Pair(IWaStat.BUSINESS_ELAPSE_KEY, c13090h));
        Log.m47241d(f38905a, "elapseStatMaps: " + c13090h);
    }
}
