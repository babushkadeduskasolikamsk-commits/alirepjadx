package p799z;

import android.taobao.windvane.config.C0301a;
import android.taobao.windvane.packageapp.zipapp.ZipAppDownloaderQueue;
import com.taobao.downloader.Downloader;
import com.taobao.downloader.TbDownloader;
import com.taobao.downloader.request.DownloadListener;
import com.taobao.downloader.request.DownloadRequest;
import com.taobao.downloader.request.Item;
import com.taobao.downloader.request.Param;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.File;
import java.util.HashMap;
import org.jetbrains.kotlin.konan.util.DependencyDownloader;
import p142d0.C13871d;
import p202f.C14319a;
import p235g0.AbstractC14663d;
import p235g0.AbstractC14671l;
import p631u.C21965a;
import p692w.C22604c;
import p692w.C22605d;

/* renamed from: z.b */
/* loaded from: classes3.dex */
public class C23284b {

    /* renamed from: a */
    public String f69312a;

    /* renamed from: b */
    public InterfaceC23283a f69313b;

    /* renamed from: c */
    public int f69314c;

    /* renamed from: d */
    public Object f69315d;

    /* renamed from: e */
    public C22604c f69316e;

    /* renamed from: f */
    public boolean f69317f;

    /* renamed from: g */
    public DownloadRequest f69318g;

    /* renamed from: h */
    public DownloadListener f69319h;
    public boolean isTBDownloaderEnabled = true;

    public C23284b(String str, InterfaceC23283a interfaceC23283a, int i11, Object obj, boolean z11) {
        this.f69313b = interfaceC23283a;
        this.f69314c = i11;
        this.f69312a = str;
        this.f69315d = obj;
        if (obj instanceof C22604c) {
            this.f69316e = (C22604c) obj;
        }
        this.f69317f = z11;
    }

    public boolean doTask() {
        C22604c c22604c = this.f69316e;
        if (c22604c != null) {
            if (this.f69314c == 4) {
                C21965a.start(c22604c.getNameandVersion(), 1);
            }
            if (this.f69314c == 2) {
                C21965a.start(this.f69316e.getNameandVersion(), 2);
            }
        }
        if (C0301a.f761b.f42346F && this.isTBDownloaderEnabled && m73665i()) {
            return true;
        }
        return m73664h();
    }

    /* renamed from: g */
    public final void m73663g() {
        if (this.f69317f || ZipAppDownloaderQueue.getInstance().instantTaskName == null) {
            return;
        }
        if (this.f69316e.name.equals(ZipAppDownloaderQueue.getInstance().instantTaskName)) {
            ZipAppDownloaderQueue.getInstance().updateFinshCount(true);
            ZipAppDownloaderQueue.getInstance().updateState();
            return;
        }
        try {
            synchronized (ZipAppDownloaderQueue.getInstance().lock) {
                ZipAppDownloaderQueue.getInstance().lock.wait(DependencyDownloader.DEFAULT_ATTEMPT_INTERVAL_MS);
            }
        } catch (InterruptedException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02bd A[PHI: r8
  0x02bd: PHI (r8v8 java.net.HttpURLConnection) = 
  (r8v9 java.net.HttpURLConnection)
  (r8v12 java.net.HttpURLConnection)
  (r8v12 java.net.HttpURLConnection)
  (r8v12 java.net.HttpURLConnection)
 binds: [B:163:0x0364, B:128:0x02ba, B:125:0x02b4, B:126:0x02b6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02d1 A[Catch: all -> 0x01e7, TryCatch #10 {all -> 0x01e7, blocks: (B:74:0x01e1, B:79:0x01ed, B:136:0x02cd, B:138:0x02d1, B:139:0x02e0, B:141:0x02e4, B:142:0x02ea, B:145:0x02f5, B:149:0x0309, B:150:0x030a, B:152:0x0334, B:83:0x01f7, B:85:0x01fd, B:86:0x0207, B:91:0x021b, B:143:0x02eb, B:144:0x02f4), top: B:185:0x01e1, inners: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02e4 A[Catch: all -> 0x01e7, TryCatch #10 {all -> 0x01e7, blocks: (B:74:0x01e1, B:79:0x01ed, B:136:0x02cd, B:138:0x02d1, B:139:0x02e0, B:141:0x02e4, B:142:0x02ea, B:145:0x02f5, B:149:0x0309, B:150:0x030a, B:152:0x0334, B:83:0x01f7, B:85:0x01fd, B:86:0x0207, B:91:0x021b, B:143:0x02eb, B:144:0x02f4), top: B:185:0x01e1, inners: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0334 A[Catch: all -> 0x01e7, TRY_LEAVE, TryCatch #10 {all -> 0x01e7, blocks: (B:74:0x01e1, B:79:0x01ed, B:136:0x02cd, B:138:0x02d1, B:139:0x02e0, B:141:0x02e4, B:142:0x02ea, B:145:0x02f5, B:149:0x0309, B:150:0x030a, B:152:0x0334, B:83:0x01f7, B:85:0x01fd, B:86:0x0207, B:91:0x021b, B:143:0x02eb, B:144:0x02f4), top: B:185:0x01e1, inners: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0358 A[Catch: Exception -> 0x0354, TryCatch #12 {Exception -> 0x0354, blocks: (B:154:0x0350, B:158:0x0358, B:160:0x035d), top: B:190:0x0350 }] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x035d A[Catch: Exception -> 0x0354, TRY_LEAVE, TryCatch #12 {Exception -> 0x0354, blocks: (B:154:0x0350, B:158:0x0358, B:160:0x035d), top: B:190:0x0350 }] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0373 A[Catch: Exception -> 0x036f, TryCatch #1 {Exception -> 0x036f, blocks: (B:167:0x036b, B:171:0x0373, B:173:0x0378), top: B:181:0x036b }] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0378 A[Catch: Exception -> 0x036f, TRY_LEAVE, TryCatch #1 {Exception -> 0x036f, blocks: (B:167:0x036b, B:171:0x0373, B:173:0x0378), top: B:181:0x036b }] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x036b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0350 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x01c7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:212:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v36 */
    /* JADX WARN: Type inference failed for: r10v37 */
    /* JADX WARN: Type inference failed for: r10v38 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16, types: [java.io.DataInputStream] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r11v20, types: [java.io.DataInputStream] */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m73664h() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 901
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p799z.C23284b.m73664h():boolean");
    }

    /* renamed from: i */
    public final boolean m73665i() {
        try {
            DownloadRequest downloadRequest = this.f69318g;
            if (downloadRequest == null) {
                DownloadRequest downloadRequest2 = new DownloadRequest(this.f69312a);
                this.f69318g = downloadRequest2;
                downloadRequest2.downloadParam.bizId = "windvane";
                this.f69318g.downloadParam.callbackCondition = 0;
                this.f69319h = new a();
            } else {
                downloadRequest.downloadList.clear();
                this.f69318g.downloadList.add(new Item(this.f69312a));
            }
            File file = new File(C14319a.f42267y.getCacheDir().getAbsolutePath());
            if (!file.exists()) {
                file.mkdir();
                AbstractC14671l.m51719a("DownLoadManager", "TMP 目录不存在，新建一个tmp目录");
            }
            this.f69318g.downloadParam.fileStorePath = file + File.separator + AbstractC14663d.m51687c(this.f69312a);
            if (m73666j()) {
                TbDownloader.getInstance().download(this.f69318g, this.f69319h);
                AbstractC14671l.m51719a("DownLoadManager", "download by TbDownloader");
                return true;
            }
            Downloader.getInstance().download(this.f69318g, this.f69319h);
            AbstractC14671l.m51719a("DownLoadManager", "download by Downloader");
            return true;
        } catch (Throwable th2) {
            if (AbstractC14671l.m51726h()) {
                AbstractC14671l.m51719a("DownLoadManager", "doTBDownloadTask Exception : " + th2.getMessage());
            }
            if (th2 instanceof ClassNotFoundException) {
                this.isTBDownloaderEnabled = false;
            }
            return false;
        }
    }

    /* renamed from: j */
    public final boolean m73666j() {
        return true;
    }

    public void updateParam(String str, int i11, Object obj, boolean z11) {
        this.f69314c = i11;
        this.f69312a = str;
        this.f69315d = obj;
        if (obj instanceof C22604c) {
            this.f69316e = (C22604c) obj;
        }
        this.f69317f = z11;
    }

    /* renamed from: z.b$a */
    public class a implements DownloadListener {
        public a() {
        }

        public void onDownloadError(String str, int i11, String str2) {
            if (C23284b.this.f69316e != null && C23284b.this.f69316e.isPreViewApp) {
                C13871d.m49175c().m49178d(6010);
            }
            C23284b.this.m73663g();
            C23284b.this.f69313b.callback(C23284b.this.f69312a, null, null, C23284b.this.f69314c, C23284b.this.f69315d);
            String str3 = str2 + str;
            C21965a.error(C23284b.this.f69316e, C22605d.ERR_DOWN_ZIP, C23284b.this.f69316e.f67218v.equals(C23284b.this.f69316e.installedVersion) + StringUtils.PROCESS_POSTFIX_DELIMITER + C23284b.this.f69316e.f67216s + " errorCode =" + i11 + "doTBDownloadTask ErrorMsg=" + str3);
            if (AbstractC14671l.m51726h()) {
                AbstractC14671l.m51722d("DownLoadManager", "doTBDownloadTask Exception : " + str3);
            }
        }

        public void onDownloadFinish(String str, String str2) {
            if (C23284b.this.f69316e != null && C23284b.this.f69316e.isPreViewApp) {
                C13871d.m49175c().m49178d(6010);
            }
            C23284b.this.m73663g();
            try {
                C23284b.this.f69313b.callback(C23284b.this.f69312a, str2, new HashMap(), C23284b.this.f69314c, C23284b.this.f69315d);
            } catch (Exception e11) {
                C23284b.this.f69313b.callback(C23284b.this.f69312a, null, null, C23284b.this.f69314c, C23284b.this.f69315d);
                C21965a.error(C23284b.this.f69316e, C22605d.ERR_DOWN_ZIP, C23284b.this.f69316e.f67218v.equals(C23284b.this.f69316e.installedVersion) + StringUtils.PROCESS_POSTFIX_DELIMITER + C23284b.this.f69316e.f67216s + " doTBDownloadTask ErrorMsg=" + e11.getMessage());
                if (AbstractC14671l.m51726h()) {
                    AbstractC14671l.m51722d("DownLoadManager", "doTBDownloadTask Exception : " + e11.getMessage());
                }
            }
        }

        public void onDownloadProgress(int i11) {
            if (C23284b.this.f69316e != null && C23284b.this.f69316e.isPreViewApp) {
                C13871d.m49175c().m49180f(6004, Integer.valueOf(i11), C23284b.this.f69316e.name);
            }
            if (AbstractC14671l.m51726h()) {
                AbstractC14671l.m51719a("DownLoadManager", "onDownloadProgress pro : " + i11);
            }
        }

        public void onFinish(boolean z11) {
        }

        public void onDownloadStateChange(String str, boolean z11) {
        }

        public void onNetworkLimit(int i11, Param param, DownloadListener.NetworkLimitCallback networkLimitCallback) {
        }
    }
}
