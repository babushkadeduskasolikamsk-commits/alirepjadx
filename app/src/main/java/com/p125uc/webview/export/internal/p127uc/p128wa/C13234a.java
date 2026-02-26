package com.p125uc.webview.export.internal.p127uc.p128wa;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.TrafficStats;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Pair;
import com.aliexpress.aer.core.network.model.request.parts.MimeType;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.p125uc.webview.export.Build;
import com.p125uc.webview.export.cyclone.UCCyclone;
import com.p125uc.webview.export.cyclone.UCLogger;
import com.p125uc.webview.export.extension.SettingKeys;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.SDKFactory;
import com.p125uc.webview.export.internal.interfaces.IGlobalSettings;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.p125uc.webview.export.internal.p126cd.C13141a;
import com.p125uc.webview.export.internal.update.C13240a;
import com.p125uc.webview.export.internal.utility.C13251c;
import com.p125uc.webview.export.internal.utility.C13257i;
import com.p125uc.webview.export.internal.utility.C13262n;
import com.p125uc.webview.export.internal.utility.C13264p;
import com.p125uc.webview.export.internal.utility.Log;
import com.p125uc.webview.export.internal.utility.ReflectionUtil;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.android.agoo.message.MessageService;
import org.json.JSONArray;
import org.json.JSONObject;
import p502q.InterfaceC20329p;

/* renamed from: com.uc.webview.export.internal.uc.wa.a */
/* loaded from: classes5.dex */
public class C13234a {

    /* renamed from: a */
    public static boolean f39402a = true;

    /* renamed from: b */
    public static boolean f39403b = false;

    /* renamed from: c */
    public static int f39404c = 0;

    /* renamed from: e */
    public static int f39405e = 20480;

    /* renamed from: f */
    public static int f39406f = 5242880;

    /* renamed from: g */
    public static int f39407g = 20480 + 1024;

    /* renamed from: j */
    private static C13234a f39408j;

    /* renamed from: d */
    public List<b> f39409d;

    /* renamed from: k */
    private Context f39412k;

    /* renamed from: n */
    private Map<String, a> f39415n;

    /* renamed from: l */
    private HandlerThread f39413l = null;

    /* renamed from: m */
    private Handler f39414m = null;

    /* renamed from: o */
    private SimpleDateFormat f39416o = new SimpleDateFormat("yyyyMMdd");

    /* renamed from: h */
    public SimpleDateFormat f39410h = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /* renamed from: i */
    public Object f39411i = new Object();

    /* renamed from: com.uc.webview.export.internal.uc.wa.a$b */
    public class b {

        /* renamed from: a */
        String f39420a;

        /* renamed from: b */
        Map<String, String> f39421b;

        public b(String str, Map<String, String> map) {
            this.f39420a = str;
            this.f39421b = map;
        }

        public final String toString() {
            return "Key: " + this.f39420a + " Data: " + this.f39421b.toString();
        }
    }

    private C13234a() {
    }

    /* renamed from: c */
    public static boolean m47197c() {
        return C13141a.m46972c(UCCore.EVENT_STAT).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public synchronized void m47202f() {
        try {
            if (m47197c()) {
                if (f39403b) {
                    Log.m47241d("SDKWaStat", "saveData");
                }
                HashMap map = new HashMap();
                ArrayList arrayList = new ArrayList();
                synchronized (this.f39411i) {
                    try {
                        if (SDKFactory.m46931b() && !m47194b(this.f39415n)) {
                            map.putAll(this.f39415n);
                            this.f39415n.clear();
                        }
                        if (!m47188a(this.f39409d)) {
                            arrayList.addAll(this.f39409d);
                            this.f39409d.clear();
                        }
                    } finally {
                    }
                }
                m47186a(map, arrayList);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        } finally {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public String m47203g() {
        String str = this.f39412k.getApplicationContext().getApplicationInfo().dataDir + "/ucwa";
        File file = new File(str);
        if (!file.exists()) {
            file.mkdir();
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public static String m47204h() {
        String str = (String) UCCore.getGlobalOption(UCCore.PROCESS_PRIVATE_DATA_DIR_SUFFIX_OPTION);
        if (C13251c.m47275a(str) || str.equals("0")) {
            return "wa_upload_new.wa";
        }
        return "wa_upload_new.wa_" + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public static String m47205i() {
        String str = (String) UCCore.getGlobalOption(UCCore.PROCESS_PRIVATE_DATA_DIR_SUFFIX_OPTION);
        if (C13251c.m47275a(str) || str.equals("0")) {
            return "1";
        }
        return "1_" + str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0088, code lost:
    
        if (com.p125uc.webview.export.internal.p127uc.p128wa.C13234a.f39403b == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008a, code lost:
    
        com.p125uc.webview.export.internal.utility.Log.m47241d("SDKWaStat", "upload data size(" + (r9 + r10.length()) + ") more then " + com.p125uc.webview.export.internal.p127uc.p128wa.C13234a.f39405e);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00aa, code lost:
    
        r20 = r2;
        r16 = r5;
        r17 = 1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ca  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.Object[] m47206j() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 657
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p125uc.webview.export.internal.p127uc.p128wa.C13234a.m47206j():java.lang.Object[]");
    }

    /* JADX WARN: Type inference failed for: r1v72, types: [boolean, int] */
    /* renamed from: k */
    private List<String[]> m47207k() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new String[]{"lt", "ev"});
        arrayList.add(new String[]{"ct", "corepv"});
        arrayList.add(new String[]{"pkg", this.f39412k.getPackageName()});
        String str = Build.MODEL;
        arrayList.add(new String[]{"sdk_pm", C13251c.m47275a(str) ? "unknown" : str.trim().replaceAll("[`|=]", "")});
        StringBuilder sb2 = new StringBuilder();
        sb2.append((SDKFactory.m46933c((Long) 524288L).booleanValue() || C13240a.m47222b(this.f39412k) == null) ? "0" : "1");
        sb2.append(SDKFactory.m46933c((Long) 1L).booleanValue() ? "1" : "0");
        sb2.append(C13257i.m47307a().m47310b(UCCore.OPTION_MULTI_CORE_TYPE) ? "1" : "0");
        sb2.append(SDKFactory.m46933c((Long) 2L).booleanValue() ? "1" : "0");
        sb2.append(SDKFactory.m46933c((Long) 4L).booleanValue() ? "1" : "0");
        sb2.append(SDKFactory.m46933c((Long) 8L).booleanValue() ? "1" : "0");
        sb2.append(SDKFactory.m46933c((Long) 16L).booleanValue() ? "1" : "0");
        sb2.append(SDKFactory.m46933c((Long) 32L).booleanValue() ? "1" : "0");
        sb2.append(SDKFactory.m46933c((Long) 64L).booleanValue() ? "1" : "0");
        sb2.append(SDKFactory.m46933c((Long) 128L).booleanValue() ? "1" : "0");
        sb2.append(SDKFactory.m46933c((Long) 256L).booleanValue() ? "1" : "0");
        sb2.append(SDKFactory.m46933c((Long) 512L).booleanValue() ? "1" : "0");
        sb2.append(SDKFactory.m46933c((Long) 1024L).booleanValue() ? "1" : "0");
        sb2.append(SDKFactory.m46933c((Long) 2048L).booleanValue() ? "1" : "0");
        sb2.append(SDKFactory.m46933c((Long) 4096L).booleanValue() ? "1" : "0");
        sb2.append(SDKFactory.m46933c((Long) 8192L).booleanValue() ? "1" : "0");
        sb2.append(SDKFactory.m46933c((Long) 16384L).booleanValue() ? "1" : "0");
        sb2.append(SDKFactory.m46933c((Long) 32768L).booleanValue() ? "1" : "0");
        sb2.append(SDKFactory.m46933c((Long) 65536L).booleanValue() ? "1" : "0");
        sb2.append(SDKFactory.m46933c((Long) 131072L).booleanValue() ? "1" : "0");
        sb2.append(SDKFactory.m46933c((Long) 262144L).booleanValue() ? "1" : "0");
        arrayList.add(new String[]{"sdk_f", sb2.toString()});
        String str2 = Build.BRAND;
        arrayList.add(new String[]{"sdk_bd", C13251c.m47275a(str2) ? "unknown" : str2.trim().replaceAll("[`|=]", "")});
        arrayList.add(new String[]{"sdk_osv", Build.VERSION.RELEASE});
        arrayList.add(new String[]{"sdk_prd", com.p125uc.webview.export.Build.SDK_PRD});
        arrayList.add(new String[]{"sdk_pfid", com.p125uc.webview.export.Build.SDK_PROFILE_ID});
        arrayList.add(new String[]{"sdk_cos", C13264p.m47417e()});
        arrayList.add(new String[]{"pro_sf", (String) UCCore.getGlobalOption(UCCore.PROCESS_PRIVATE_DATA_DIR_SUFFIX_OPTION)});
        arrayList.add(new String[]{CommonUrlParts.UUID, m47177a(this.f39412k.getSharedPreferences("UC_WA_STAT", 4))});
        String str3 = (String) UCCore.getGlobalOption(UCCore.ADAPTER_BUILD_TIMING);
        if (!C13251c.m47275a(str3)) {
            arrayList.add(new String[]{"ab_sn", str3});
        }
        String str4 = (String) UCCore.getGlobalOption(UCCore.ADAPTER_BUILD_VERSOPM);
        if (!C13251c.m47275a(str4)) {
            arrayList.add(new String[]{"ab_ve", str4});
        }
        if (!C13251c.m47275a(com.p125uc.webview.export.Build.CORE_VERSION)) {
            arrayList.add(new String[]{"sdk_sdk_cv", com.p125uc.webview.export.Build.CORE_VERSION.trim()});
        }
        if (!C13251c.m47275a(com.p125uc.webview.export.Build.UCM_VERSION)) {
            arrayList.add(new String[]{"sdk_ucm_cv", com.p125uc.webview.export.Build.UCM_VERSION.trim()});
        }
        Long l11 = (Long) UCCore.getGlobalOption(UCCore.STARTUP_ELAPSE_BEETWEEN_UC_INIT_AND_APP);
        if (l11 != null) {
            arrayList.add(new String[]{"st_el", Long.toString(l11.longValue())});
        }
        arrayList.add(new String[]{IWaStat.VIDEO_AC, SDKFactory.m46933c((Long) 1048576L).booleanValue() ? "1" : "0"});
        String strM47427a = C13264p.b.m47427a(this.f39412k);
        if (C13251c.m47275a(strM47427a)) {
            arrayList.add(new String[]{IWaStat.UTDID_KEY, "null"});
        } else {
            arrayList.add(new String[]{IWaStat.UTDID_KEY, strM47427a});
        }
        arrayList.add(new String[]{"data_dir", this.f39412k.getApplicationInfo().dataDir});
        File file = (File) ReflectionUtil.invokeNoThrow(this.f39412k, "getSharedPrefsFile", new Class[]{String.class}, new Object[]{"UC_WA_STAT"});
        if (file != null) {
            arrayList.add(new String[]{"sp_dir", file.getAbsolutePath()});
        }
        arrayList.add(new String[]{"thrct", Integer.toString(C13262n.m47369b())});
        Integer num = (Integer) UCCore.getGlobalOption(UCCore.OPTION_APP_STARTUP_OPPORTUNITY);
        if (num != null) {
            arrayList.add(new String[]{"ini_op", Integer.toString(num.intValue())});
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append(C13264p.m47420f() ? "thick" : "thin");
        String str5 = (String) C13257i.m47307a().m47308a(UCCore.OPTION_BUSINESS_INIT_TYPE);
        if (!C13264p.m47395a(str5)) {
            sb3.append('_');
            sb3.append(str5);
        }
        Boolean bool = (Boolean) C13257i.m47307a().m47308a("gk_dec_exist");
        if (bool != null) {
            sb3.append('_');
            sb3.append(bool.booleanValue() ? "dec_exist" : "dec_not");
        }
        Boolean bool2 = (Boolean) C13257i.m47307a().m47308a("gk_upd_exist");
        if (bool2 != null) {
            sb3.append('_');
            sb3.append(bool2.booleanValue() ? "upd_exist" : "upd_not");
        }
        Boolean bool3 = (Boolean) C13257i.m47307a().m47308a("gk_quick_path");
        if (bool3 != null) {
            sb3.append('_');
            sb3.append(bool3.booleanValue() ? "qpath" : "qpath_not");
        }
        Boolean bool4 = (Boolean) C13257i.m47307a().m47308a("gk_quick_init");
        if (bool4 != null) {
            sb3.append('_');
            sb3.append(bool4.booleanValue() ? "quick" : "quick_not");
        }
        if (f39403b) {
            Log.m47245i("SDKWaStat", "getSetupType:" + sb3.toString());
        }
        String string = sb3.toString();
        if (!C13264p.m47395a(string)) {
            arrayList.add(new String[]{"setup_tp", string});
        }
        ?? M47310b = C13257i.m47307a().m47310b("gk_init_pre");
        int i11 = M47310b;
        if (C13257i.m47307a().m47310b("gk_preload_io")) {
            i11 = M47310b + 2;
        }
        int i12 = i11;
        if (C13257i.m47307a().m47310b("gk_preload_so")) {
            i12 = i11 + 4;
        }
        int i13 = i12;
        if (C13257i.m47307a().m47310b("gk_preload_cl")) {
            i13 = i12 + 8;
        }
        if (f39403b) {
            Log.m47245i("SDKWaStat", "getInitPreprocesses:" + i13);
        }
        String string2 = Integer.toString(i13);
        if (!C13264p.m47395a(string2)) {
            arrayList.add(new String[]{"ini_pre", string2});
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public String m47208l() throws Throwable {
        Object[] objArrM47206j = m47206j();
        if (objArrM47206j == null) {
            return null;
        }
        Map map = (Map) objArrM47206j[0];
        List<b> list = (List) objArrM47206j[1];
        try {
            JSONObject jSONObject = new JSONObject();
            for (String[] strArr : m47207k()) {
                jSONObject.put(strArr[0], strArr[1]);
            }
            for (Map.Entry<String, Integer> entry : SDKFactory.f38992p.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue().intValue());
            }
            JSONArray jSONArray = new JSONArray();
            for (Map.Entry entry2 : map.entrySet()) {
                JSONObject jSONObject2 = new JSONObject();
                for (Map.Entry<String, Integer> entry3 : ((a) entry2.getValue()).f39417a.entrySet()) {
                    jSONObject2.put(entry3.getKey(), String.valueOf(entry3.getValue()));
                }
                for (Map.Entry<String, String> entry4 : ((a) entry2.getValue()).f39418b.entrySet()) {
                    jSONObject2.put(entry4.getKey(), entry4.getValue());
                }
                jSONArray.put(jSONObject2);
            }
            for (b bVar : list) {
                JSONObject jSONObject3 = new JSONObject();
                for (Map.Entry<String, String> entry5 : bVar.f39421b.entrySet()) {
                    jSONObject3.put(entry5.getKey(), entry5.getValue());
                }
                jSONArray.put(jSONObject3);
            }
            jSONObject.put("items", jSONArray);
            jSONObject.put("stat_size", String.valueOf(jSONObject.toString().length()));
            return jSONObject.toString();
        } catch (Exception e11) {
            Log.m47244e("SDKWaStat", "getJsonUploadData", e11);
            return null;
        }
    }

    /* renamed from: c */
    private static String m47195c(Map<String, String> map) {
        String str = map.get("tm");
        if (str == null || str.length() <= 10) {
            return null;
        }
        return str.substring(0, 10);
    }

    /* renamed from: b */
    public final Handler m47212b() {
        if (this.f39414m == null) {
            HandlerThread handlerThread = new HandlerThread("SDKWaStatThread", 0);
            this.f39413l = handlerThread;
            handlerThread.start();
            this.f39414m = new Handler(this.f39413l.getLooper());
        }
        return this.f39414m;
    }

    /* renamed from: com.uc.webview.export.internal.uc.wa.a$a */
    public class a {

        /* renamed from: a */
        Map<String, Integer> f39417a;

        /* renamed from: b */
        Map<String, String> f39418b;

        private a() {
            this.f39417a = new HashMap();
            this.f39418b = new HashMap();
        }

        public final String toString() {
            return "Int Data: " + this.f39417a.toString() + " String Data: " + this.f39418b.toString();
        }

        public /* synthetic */ a(C13234a c13234a, byte b11) {
            this();
        }
    }

    /* renamed from: a */
    public static C13234a m47176a() {
        Context context;
        if (f39408j == null && (context = SDKFactory.f38981e) != null) {
            m47180a(context);
        }
        return f39408j;
    }

    /* renamed from: c */
    public static /* synthetic */ void m47196c(C13234a c13234a) {
        if (m47197c()) {
            c13234a.m47212b().post(new RunnableC13238e(c13234a));
        }
    }

    /* renamed from: a */
    public static synchronized void m47180a(Context context) {
        try {
            if (m47197c()) {
                if (f39408j == null) {
                    f39408j = new C13234a();
                }
                f39408j.f39412k = context.getApplicationContext();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: b */
    private static boolean m47194b(Map map) {
        return map == null || map.size() == 0;
    }

    /* renamed from: b */
    private static String m47191b(Map<String, a> map, List<b> list) {
        String[] strArr = {"01", "10", InterfaceC20329p.NOT_INSTALL_FAILED};
        String str = null;
        for (int i11 = 0; i11 < 3; i11++) {
            String str2 = strArr[i11];
            Iterator<Map.Entry<String, a>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                String strM47195c = m47195c(it.next().getValue().f39418b);
                if (strM47195c != null && strM47195c.endsWith(str2) && (str == null || strM47195c.compareTo(str) > 0)) {
                    str = strM47195c;
                }
            }
            Iterator<b> it2 = list.iterator();
            while (it2.hasNext()) {
                String strM47195c2 = m47195c(it2.next().f39421b);
                if (strM47195c2 != null && strM47195c2.endsWith(str2) && (str == null || strM47195c2.compareTo(str) > 0)) {
                    str = strM47195c2;
                }
            }
            if (str != null) {
                break;
            }
        }
        return str;
    }

    /* renamed from: a */
    public final void m47209a(String str) {
        if (m47197c()) {
            m47210a(str, 0, 0, 1, null);
        }
    }

    /* renamed from: a */
    public static void m47181a(Pair<String, HashMap<String, String>> pair) {
        UCLogger uCLoggerCreate = UCLogger.create("d", "SDKWaStat");
        if (uCLoggerCreate != null) {
            StringBuilder sb2 = new StringBuilder();
            String str = (String) pair.first;
            sb2.append("ev_ac=");
            sb2.append(str);
            for (Map.Entry entry : ((HashMap) pair.second).entrySet()) {
                String str2 = (String) entry.getKey();
                String str3 = (String) entry.getValue();
                sb2.append("`");
                sb2.append(str2);
                sb2.append("=");
                sb2.append(str3);
            }
            uCLoggerCreate.print(sb2.toString(), new Throwable[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static boolean m47193b(String str, byte[] bArr) throws IOException {
        InputStream inputStream;
        OutputStream outputStream;
        HttpURLConnection httpURLConnection;
        ByteArrayOutputStream byteArrayOutputStream;
        String str2;
        try {
            if (!SDKFactory.f38982f && Boolean.parseBoolean(UCCore.getParam(UCCore.CD_ENABLE_TRAFFIC_STAT))) {
                TrafficStats.setThreadStatsTag(40962);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
            httpURLConnection.setConnectTimeout(C13264p.m47408c());
            httpURLConnection.setReadTimeout(C13264p.m47413d());
            httpURLConnection.setDoInput(true);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setRequestProperty("Content-Type", MimeType.FORM);
            httpURLConnection.setRequestProperty("Content-Length", String.valueOf(bArr.length));
            outputStream = httpURLConnection.getOutputStream();
            try {
                outputStream.write(bArr);
            } catch (Throwable th3) {
                th = th3;
                inputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
            inputStream = null;
            outputStream = null;
        }
        if (httpURLConnection.getResponseCode() != 200) {
            if (f39403b) {
                Log.m47244e("SDKWaStat", "response == null", new Throwable());
            }
            UCCyclone.close(outputStream);
            UCCyclone.close((Closeable) null);
            UCCyclone.close((Closeable) null);
            return false;
        }
        InputStream inputStream2 = httpURLConnection.getInputStream();
        try {
            byte[] bArr2 = new byte[1024];
            byteArrayOutputStream = new ByteArrayOutputStream(inputStream2.available());
            while (true) {
                try {
                    int i11 = inputStream2.read(bArr2);
                    if (i11 == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr2, 0, i11);
                } catch (Throwable th5) {
                    inputStream = inputStream2;
                    th = th5;
                    byteArrayOutputStream2 = byteArrayOutputStream;
                    try {
                        if (f39403b) {
                            Log.m47244e("SDKWaStat", "", th);
                        }
                        return false;
                    } finally {
                        UCCyclone.close(outputStream);
                        UCCyclone.close(inputStream);
                        UCCyclone.close(byteArrayOutputStream2);
                    }
                }
            }
            str2 = new String(byteArrayOutputStream.toByteArray());
            if (f39403b) {
                Log.m47245i("SDKWaStat", "response:" + str2);
            }
        } catch (Throwable th6) {
            inputStream = inputStream2;
            th = th6;
        }
        if (str2.contains("retcode=0")) {
            UCCyclone.close(outputStream);
            UCCyclone.close(inputStream2);
            UCCyclone.close(byteArrayOutputStream);
            return true;
        }
        UCCyclone.close(outputStream);
        UCCyclone.close(inputStream2);
        UCCyclone.close(byteArrayOutputStream);
        return false;
    }

    /* renamed from: a */
    public final void m47210a(String str, int i11, int i12, int i13, String str2) {
        Integer num;
        Date date = new Date(System.currentTimeMillis());
        byte b11 = 0;
        int iM46940e = SDKFactory.m46931b() ? SDKFactory.m46940e() : 0;
        if (iM46940e != 2 && iM46940e != 0) {
            iM46940e = (iM46940e * 10) + SDKFactory.f38984h;
        }
        String str3 = this.f39416o.format(date) + "~" + iM46940e;
        synchronized (this.f39411i) {
            try {
                if (this.f39415n == null) {
                    this.f39415n = new HashMap();
                }
                a aVar = this.f39415n.get(str3);
                if (aVar == null) {
                    aVar = new a(this, b11);
                    m47185a(aVar.f39418b);
                    this.f39415n.put(str3, aVar);
                }
                aVar.f39418b.put("tm", this.f39410h.format(date));
                if (i11 == 0) {
                    Integer num2 = aVar.f39417a.get(str);
                    if (num2 == null) {
                        aVar.f39417a.put(str, Integer.valueOf(i13));
                    } else {
                        aVar.f39417a.put(str, Integer.valueOf(i13 + num2.intValue()));
                    }
                } else if (i11 != 1) {
                    if (i11 == 2 && ((num = aVar.f39417a.get(str)) == null || Integer.MAX_VALUE - num.intValue() >= i13)) {
                        if (num == null) {
                            aVar.f39417a.put(str, Integer.valueOf(i13));
                            aVar.f39417a.put(str + "_sc", 1);
                        } else {
                            aVar.f39417a.put(str, Integer.valueOf(i13 + num.intValue()));
                            Integer num3 = aVar.f39417a.get(str + "_sc");
                            aVar.f39417a.put(str + "_sc", Integer.valueOf(num3.intValue() + 1));
                        }
                    }
                } else if (i12 == 1) {
                    aVar.f39418b.put(str, str2);
                } else {
                    String str4 = aVar.f39418b.get(str);
                    if (C13251c.m47275a(str4)) {
                        aVar.f39418b.put(str, str2);
                    } else {
                        aVar.f39418b.put(str, str4 + "|" + str2);
                    }
                }
            } finally {
            }
        }
    }

    /* renamed from: a */
    public final void m47211a(boolean z11) {
        if (!m47197c() || C13251c.m47275a((String) UCCore.getGlobalOption(UCCore.PROCESS_PRIVATE_DATA_DIR_SUFFIX_OPTION))) {
            return;
        }
        try {
            m47212b().post(new RunnableC13235b(this));
            if (z11) {
                Thread.sleep(20L);
            }
        } catch (Exception e11) {
            Log.m47244e("SDKWaStat", "saveData", e11);
        }
    }

    /* renamed from: a */
    private static boolean m47188a(List list) {
        return list == null || list.size() == 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ca, code lost:
    
        if (com.p125uc.webview.export.internal.p127uc.p128wa.C13234a.f39403b == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00cc, code lost:
    
        com.p125uc.webview.export.internal.utility.Log.m47241d("SDKWaStat", "write merge data, size(" + r14 + ") more then " + com.p125uc.webview.export.internal.p127uc.p128wa.C13234a.f39405e);
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x017c, code lost:
    
        com.p125uc.webview.export.internal.utility.Log.m47241d("SDKWaStat", "write un merge data, size(" + r0 + ") more then " + com.p125uc.webview.export.internal.p127uc.p128wa.C13234a.f39405e);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m47186a(java.util.Map<java.lang.String, com.p125uc.webview.export.internal.p127uc.p128wa.C13234a.a> r18, java.util.List<com.p125uc.webview.export.internal.p127uc.p128wa.C13234a.b> r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 528
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p125uc.webview.export.internal.p127uc.p128wa.C13234a.m47186a(java.util.Map, java.util.List):void");
    }

    /* renamed from: b */
    public static /* synthetic */ void m47192b(String str) {
        IGlobalSettings iGlobalSettingsM46943f = SDKFactory.m46943f();
        if (iGlobalSettingsM46943f != null) {
            iGlobalSettingsM46943f.setStringValue(SettingKeys.SDKUUID, str);
        }
    }

    /* renamed from: a */
    private static <T> int m47175a(BufferedWriter bufferedWriter, Map<String, T> map, int i11) throws Exception {
        int length = 0;
        if (!m47194b(map)) {
            for (Map.Entry<String, T> entry : map.entrySet()) {
                bufferedWriter.write(entry.getKey());
                bufferedWriter.write("=");
                bufferedWriter.write("#" + i11);
                bufferedWriter.write(entry.getValue() + "`");
                length += entry.getKey().length() + 1 + ("#" + i11).length() + (entry.getValue() + "`").length();
            }
        }
        return length;
    }

    /* renamed from: a */
    public static void m47185a(Map<String, String> map) {
        map.put("sdk_sn", com.p125uc.webview.export.Build.TIME);
        map.put("ver", Build.Version.NAME);
    }

    /* renamed from: a */
    private static void m47184a(StringBuilder sb2, String str, String str2) {
        sb2.append(str);
        sb2.append("=");
        sb2.append(str2);
        sb2.append("`");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m47177a(SharedPreferences sharedPreferences) {
        String string = sharedPreferences.getString("2", "");
        if (!C13251c.m47275a(string)) {
            return string;
        }
        String string2 = UUID.randomUUID().toString();
        SharedPreferences.Editor editorEdit = this.f39412k.getSharedPreferences("UC_WA_STAT", 4).edit();
        editorEdit.putString("2", string2);
        editorEdit.commit();
        return string2;
    }

    /* renamed from: a */
    public static /* synthetic */ byte[] m47189a(C13234a c13234a, String[] strArr) throws Throwable {
        Object[] objArrM47206j = c13234a.m47206j();
        if (objArrM47206j == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("lt=uc");
        Map map = (Map) objArrM47206j[0];
        List list = (List) objArrM47206j[1];
        List<String[]> listM47207k = c13234a.m47207k();
        strArr[0] = m47191b((Map<String, a>) map, (List<b>) list);
        Iterator it = map.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (sb2.length() >= f39405e) {
                if (f39403b) {
                    Log.m47241d("SDKWaStat", "getUploadData MergeData size(" + sb2.length() + ") more then " + f39405e);
                }
            } else {
                sb2.append("\n");
                for (String[] strArr2 : listM47207k) {
                    m47184a(sb2, strArr2[0], strArr2[1]);
                }
                for (Map.Entry<String, Integer> entry2 : ((a) entry.getValue()).f39417a.entrySet()) {
                    m47184a(sb2, entry2.getKey(), String.valueOf(entry2.getValue()));
                }
                for (Map.Entry<String, String> entry3 : ((a) entry.getValue()).f39418b.entrySet()) {
                    m47184a(sb2, entry3.getKey(), entry3.getValue());
                }
                for (Map.Entry<String, Integer> entry4 : SDKFactory.f38992p.entrySet()) {
                    m47184a(sb2, entry4.getKey(), String.valueOf(entry4.getValue().intValue()));
                }
            }
        }
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            b bVar = (b) it2.next();
            if (sb2.length() >= f39405e) {
                if (f39403b) {
                    Log.m47241d("SDKWaStat", "getUploadData UnMergeData size(" + sb2.length() + ") more then " + f39405e);
                }
            } else {
                sb2.append("\n");
                for (String[] strArr3 : listM47207k) {
                    m47184a(sb2, strArr3[0], strArr3[1]);
                }
                for (Map.Entry<String, String> entry5 : bVar.f39421b.entrySet()) {
                    m47184a(sb2, entry5.getKey(), entry5.getValue());
                }
            }
        }
        if (f39403b) {
            Log.m47245i("SDKWaStat", "getUploadData:\n" + sb2.toString());
        }
        sb2.append("\n");
        m47184a(sb2, "stat_size", String.valueOf(sb2.toString().getBytes().length));
        return sb2.toString().getBytes();
    }

    /* renamed from: a */
    public static /* synthetic */ String m47179a(String str, boolean z11) {
        boolean zM47310b = C13257i.m47307a().m47310b(UCCore.OPTION_SDK_INTERNATIONAL_ENV);
        String str2 = zM47310b ? "4ee01a39f0c1" : "27120f2b4115";
        String strValueOf = String.valueOf(System.currentTimeMillis());
        String strM47213a = C13239f.m47213a(str2 + str + strValueOf + "AppChk#2014");
        StringBuilder sb2 = new StringBuilder(zM47310b ? "https://gjapplog.ucweb.com/collect?uc_param_str=&chk=" : "https://applog.uc.cn/collect?uc_param_str=&chk=");
        sb2.append(strM47213a.substring(strM47213a.length() - 8, strM47213a.length()));
        sb2.append("&vno=");
        sb2.append(strValueOf);
        sb2.append("&uuid=");
        sb2.append(str);
        sb2.append("&app=");
        sb2.append(str2);
        if (C13239f.m47214a()) {
            sb2.append("&zip=gzip");
        }
        if (z11) {
            sb2.append("&enc=aes");
        }
        return sb2.toString();
    }

    /* renamed from: a */
    public static /* synthetic */ void m47183a(C13234a c13234a, long j11, String str) {
        SharedPreferences.Editor editorEdit = c13234a.f39412k.getSharedPreferences("UC_WA_STAT", 4).edit();
        editorEdit.putLong(m47205i(), j11);
        if (str != null) {
            editorEdit.putString(MessageService.MSG_ACCS_READY_REPORT, str);
        }
        editorEdit.commit();
    }
}
