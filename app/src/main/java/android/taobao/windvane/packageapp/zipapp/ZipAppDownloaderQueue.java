package android.taobao.windvane.packageapp.zipapp;

import android.annotation.SuppressLint;
import android.taobao.windvane.config.C0301a;
import android.taobao.windvane.packageapp.zipapp.data.ZipAppTypeEnum;
import android.taobao.windvane.packageapp.zipapp.data.ZipUpdateInfoEnum;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import p202f.C14319a;
import p202f.C14324f;
import p235g0.AbstractC14667h;
import p235g0.AbstractC14671l;
import p502q.C20327n;
import p538r.C20567d;
import p610t.C21655c;
import p662v.C22309a;
import p662v.C22311c;
import p662v.C22313e;
import p692w.C22604c;
import p692w.C22605d;
import p692w.C22606e;
import p764y.C23082f;
import p799z.RunnableC23287e;

/* loaded from: classes3.dex */
public class ZipAppDownloaderQueue extends PriorityBlockingQueue {
    private static String TAG = "PackageApp-ZipAppDownloaderQueue";
    private static volatile ZipAppDownloaderQueue instance;
    private static AtomicBoolean isTaskActive = new AtomicBoolean(false);
    public int needDownloadCount = C0301a.f761b.f42390w;
    public int appendDownloadCount = 0;
    public int finishedCount = 0;
    public int successCount = 0;
    public boolean hasPrefetch = false;
    public boolean refreshQueue = false;
    public Set<String> prefetch = new HashSet();
    public String instantTaskName = null;
    private String currentTaskName = null;
    public final Object lock = new Object();
    private boolean isResetState = false;
    private RunnableC23287e currentDownloader = null;
    private long taskStartTime = 0;
    private long updateInterval = 600000;
    private long forbidDownloadMaxInterval = 604800000;
    private boolean isAppBackground = false;
    private boolean isWifi = false;

    /* JADX WARN: Multi-variable type inference failed */
    private boolean doTask() {
        if (getInstance().size() == 0 || this.finishedCount >= this.needDownloadCount) {
            this.finishedCount = 0;
            this.isResetState = false;
            isTaskActive.compareAndSet(true, false);
            return false;
        }
        C22606e locGlobalConfig = C22309a.getLocGlobalConfig();
        C22313e c22313e = (C22313e) getInstance().poll();
        if (this.currentTaskName != null) {
            return false;
        }
        this.currentTaskName = c22313e.getAppName();
        C22604c appInfo = locGlobalConfig.getAppInfo(c22313e.getAppName());
        if (appInfo == null || appInfo.name.equals(getInstance().instantTaskName)) {
            updateState();
            return false;
        }
        if (this.taskStartTime != 0 && this.finishedCount != 0 && AbstractC14671l.m51726h()) {
            AbstractC14671l.m51719a(TAG, appInfo.name + " doTask use time(ms) : " + (System.currentTimeMillis() - this.taskStartTime));
        }
        this.taskStartTime = System.currentTimeMillis();
        long j11 = appInfo.f67216s;
        long j12 = appInfo.installedSeq;
        if (j11 == j12 && appInfo.status == C23082f.ZIP_NEWEST) {
            updateState();
            return false;
        }
        if (j12 == 0 && !C21655c.getInstance().needInstall(appInfo) && C0301a.f761b.f42386s) {
            appInfo.status = C23082f.ZIP_REMOVED;
            if (appInfo.isOptional) {
                appInfo.f67216s = 0L;
                appInfo.f67218v = "0";
            }
            updateState();
            return false;
        }
        try {
            RunnableC23287e runnableC23287e = this.currentDownloader;
            if (runnableC23287e == null) {
                this.currentDownloader = new RunnableC23287e(appInfo.getZipUrl(), C20567d.getInstance(), appInfo.f67218v.equals(appInfo.installedVersion) ? 2 : 4, appInfo);
            } else {
                runnableC23287e.update(appInfo.getZipUrl(), appInfo.f67218v.equals(appInfo.installedVersion) ? 2 : 4, appInfo);
            }
            if (this.currentDownloader.getHandler() != null) {
                this.currentDownloader.getHandler().post(this.currentDownloader);
            }
            return true;
        } catch (Exception unused) {
            AbstractC14671l.m51739u(TAG, "update app error : " + appInfo.name);
            updateState();
            return false;
        }
    }

    public static ZipAppDownloaderQueue getInstance() {
        if (instance == null) {
            synchronized (ZipAppDownloaderQueue.class) {
                try {
                    if (instance == null) {
                        instance = new ZipAppDownloaderQueue();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    private boolean needForbidDownload() {
        long time = new Date().getTime();
        C14324f c14324f = C0301a.f761b;
        long j11 = c14324f.f42379l;
        long j12 = c14324f.f42378k;
        long j13 = j11 - j12;
        long j14 = this.forbidDownloadMaxInterval;
        if (j13 > j14) {
            j11 = j12 + j14;
        }
        return time >= j12 && time < j11;
    }

    public boolean isAppForeground() {
        try {
            Class<?> cls = Class.forName("com.taobao.taobaocompat.lifecycle.AppForgroundObserver");
            return cls.getField("isForeground").getBoolean(cls);
        } catch (Throwable th2) {
            th2.printStackTrace();
            return !this.isAppBackground;
        }
    }

    @SuppressLint({"NewApi"})
    public boolean isContinueUpdate(C22604c c22604c) {
        if (c22604c == null) {
            return false;
        }
        if (c22604c.getAppType() == ZipAppTypeEnum.ZIP_APP_TYPE_REACT || c22604c.getAppType() == ZipAppTypeEnum.ZIP_APP_TYPE_UNKNOWN || c22604c.isInUse) {
            c22604c.status = C23082f.ZIP_REMOVED;
            C22309a.updateGlobalConfig(c22604c, null, false);
            return true;
        }
        if (!c22604c.isInstantApp && !c22604c.isPreViewApp && !this.isWifi) {
            if (!AbstractC14667h.m51710d()) {
                if (c22604c.getIs2GUpdate() || c22604c.getIs3GUpdate()) {
                    return true;
                }
                if (AbstractC14671l.m51726h()) {
                    AbstractC14671l.m51727i(TAG, "updateAllApps: can not install app [" + c22604c.name + "] network is not wifi");
                }
                return false;
            }
            this.isWifi = true;
        }
        return true;
    }

    public boolean isUpdateFinish() {
        int i11;
        return this.isResetState || getInstance().size() == 0 || (i11 = this.needDownloadCount) == 0 || this.finishedCount >= i11;
    }

    public void removeByName(String str) {
        Iterator<E> it = getInstance().iterator();
        ArrayList arrayList = new ArrayList();
        while (it.hasNext()) {
            C22313e c22313e = (C22313e) it.next();
            if (!str.equals(c22313e.getAppName())) {
                arrayList.add(c22313e);
            }
        }
        getInstance().clear();
        getInstance().addAll(arrayList);
    }

    public void removeDuplicate() {
        try {
            Iterator<E> it = getInstance().iterator();
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            while (it.hasNext()) {
                C22313e c22313e = (C22313e) it.next();
                if (hashSet.add(c22313e.getAppName())) {
                    arrayList.add(c22313e);
                }
            }
            getInstance().clear();
            getInstance().addAll(arrayList);
        } catch (Exception unused) {
        }
    }

    public void resetState() {
        if (C20327n.getPackageMonitorInterface() != null) {
            if (this.finishedCount != 0) {
                C20327n.getPackageMonitorInterface().commitPackageQueueInfo("1", this.finishedCount, this.successCount);
                AbstractC14671l.m51727i(TAG, "packageAppQueue s : " + this.successCount + "f : " + this.finishedCount);
            } else {
                AbstractC14671l.m51727i(TAG, "no zipApp need update");
            }
        }
        isTaskActive.compareAndSet(true, false);
        this.finishedCount = 0;
        this.successCount = 0;
        this.isResetState = true;
        this.currentDownloader = null;
        this.currentTaskName = null;
        if (this.refreshQueue) {
            this.needDownloadCount = this.needDownloadCount;
        } else {
            int i11 = this.appendDownloadCount;
            if (i11 == 0) {
                this.needDownloadCount = C0301a.f761b.f42390w;
            } else {
                this.needDownloadCount = i11;
            }
        }
        this.finishedCount = 0;
    }

    public void setAppBackground(boolean z11) {
        this.isAppBackground = z11;
    }

    public void startPriorityDownLoader() {
        this.isWifi = false;
        this.finishedCount = 0;
        this.successCount = 0;
        this.isResetState = false;
        this.currentDownloader = null;
        this.updateInterval = C0301a.f761b.f42370c * 2;
        doTask();
    }

    public void startUpdateAppsTask() {
        if (!isTaskActive.compareAndSet(false, true)) {
            AbstractC14671l.m51722d(TAG, "duplicate task [download zipApps]");
            return;
        }
        AbstractC14671l.m51727i(TAG, "task [download zipApps]");
        C14324f c14324f = C0301a.f761b;
        if (c14324f.f42371d != 2) {
            AbstractC14671l.m51727i(TAG, "not update zip, packageAppStatus is : " + c14324f.f42371d);
            isTaskActive.compareAndSet(true, false);
            return;
        }
        if (C14319a.f42267y != null && !isAppForeground()) {
            AbstractC14671l.m51727i(TAG, "not update zip, app is background");
            isTaskActive.compareAndSet(true, false);
            return;
        }
        ArrayList arrayList = null;
        if (!isUpdateFinish()) {
            RunnableC23287e runnableC23287e = this.currentDownloader;
            if (runnableC23287e == null || runnableC23287e.getDownLoaderStatus() == Thread.State.TERMINATED) {
                doTask();
                return;
            } else {
                if (this.updateInterval < System.currentTimeMillis() - this.taskStartTime) {
                    this.currentDownloader.cancelTask(true);
                    this.currentDownloader = null;
                    doTask();
                    return;
                }
                return;
            }
        }
        getInstance().clear();
        Iterator<Map.Entry<String, C22604c>> it = C22309a.getLocGlobalConfig().getAppsTable().entrySet().iterator();
        while (it.hasNext()) {
            C22604c value = it.next().getValue();
            if (!needForbidDownload() || value.isInstantApp || value.getPriority() >= 10) {
                ZipUpdateInfoEnum info = value.getInfo();
                ZipUpdateInfoEnum zipUpdateInfoEnum = ZipUpdateInfoEnum.ZIP_UPDATE_INFO_DELETE;
                if (info == zipUpdateInfoEnum || value.status == C23082f.ZIP_REMOVED) {
                    if (value.installedSeq != 0 || value.getInfo() == zipUpdateInfoEnum) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(value);
                    }
                } else if (value.installedSeq < value.f67216s) {
                    int priority = value.isPreViewApp ? 10 : value.getPriority();
                    if (isContinueUpdate(value)) {
                        getInstance().offer(new C22313e(value.name, priority));
                    }
                }
            }
        }
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                C22604c c22604c = (C22604c) it2.next();
                try {
                    int iUnInstall = C22311c.getInstance().unInstall(c22604c);
                    if (iUnInstall == C22605d.SECCUSS) {
                        AbstractC14671l.m51727i(TAG, c22604c.name + " unInstall success");
                    } else if (AbstractC14671l.m51726h()) {
                        AbstractC14671l.m51739u(TAG, "resultcode:" + iUnInstall + "[updateApps] [" + c22604c + "] unInstall fail ");
                    }
                } catch (Exception unused) {
                }
            }
        }
        getInstance().removeDuplicate();
        startPriorityDownLoader();
    }

    public synchronized void updateFinshCount(boolean z11) {
        try {
            if (this.isResetState) {
                return;
            }
            if (z11) {
                this.successCount++;
            }
            this.finishedCount++;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0012 A[Catch: all -> 0x000a, TryCatch #0 {all -> 0x000a, blocks: (B:3:0x0001, B:5:0x0005, B:12:0x0012, B:14:0x0017, B:15:0x001d, B:17:0x0023, B:18:0x0038, B:26:0x0060, B:19:0x0043, B:21:0x0047, B:23:0x005b, B:10:0x000c, B:27:0x0064, B:29:0x0068), top: B:34:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void updateState() {
        /*
            r5 = this;
            monitor-enter(r5)
            boolean r0 = r5.hasPrefetch     // Catch: java.lang.Throwable -> La
            if (r0 == 0) goto Lc
            boolean r0 = r5.refreshQueue     // Catch: java.lang.Throwable -> La
            if (r0 != 0) goto L12
            goto Lc
        La:
            r0 = move-exception
            goto L70
        Lc:
            boolean r0 = r5.isUpdateFinish()     // Catch: java.lang.Throwable -> La
            if (r0 == 0) goto L64
        L12:
            boolean r0 = r5.refreshQueue     // Catch: java.lang.Throwable -> La
            r1 = 0
            if (r0 == 0) goto L43
            java.util.Set<java.lang.String> r0 = r5.prefetch     // Catch: java.lang.Throwable -> La
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> La
        L1d:
            boolean r2 = r0.hasNext()     // Catch: java.lang.Throwable -> La
            if (r2 == 0) goto L38
            java.lang.Object r2 = r0.next()     // Catch: java.lang.Throwable -> La
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> La
            v.e r3 = new v.e     // Catch: java.lang.Throwable -> La
            r4 = 9
            r3.<init>(r2, r4)     // Catch: java.lang.Throwable -> La
            android.taobao.windvane.packageapp.zipapp.ZipAppDownloaderQueue r2 = getInstance()     // Catch: java.lang.Throwable -> La
            r2.offer(r3)     // Catch: java.lang.Throwable -> La
            goto L1d
        L38:
            java.util.Set<java.lang.String> r0 = r5.prefetch     // Catch: java.lang.Throwable -> La
            r0.clear()     // Catch: java.lang.Throwable -> La
            r5.refreshQueue = r1     // Catch: java.lang.Throwable -> La
            r5.doTask()     // Catch: java.lang.Throwable -> La
            goto L60
        L43:
            int r0 = r5.appendDownloadCount     // Catch: java.lang.Throwable -> La
            if (r0 == 0) goto L60
            r0 = 1
            r5.hasPrefetch = r0     // Catch: java.lang.Throwable -> La
            r5.resetState()     // Catch: java.lang.Throwable -> La
            r5.appendDownloadCount = r1     // Catch: java.lang.Throwable -> La
            android.taobao.windvane.config.WVConfigManager r0 = android.taobao.windvane.config.WVConfigManager.m939m()     // Catch: java.lang.Throwable -> La
            android.taobao.windvane.config.WVConfigManager$WVConfigUpdateFromType r1 = android.taobao.windvane.config.WVConfigManager.WVConfigUpdateFromType.WVConfigUpdateFromTypeActive     // Catch: java.lang.Throwable -> La
            boolean r0 = r0.m940h(r1)     // Catch: java.lang.Throwable -> La
            if (r0 != 0) goto L5e
            r5.startUpdateAppsTask()     // Catch: java.lang.Throwable -> La
        L5e:
            monitor-exit(r5)
            return
        L60:
            r5.resetState()     // Catch: java.lang.Throwable -> La
            goto L6e
        L64:
            boolean r0 = r5.isResetState     // Catch: java.lang.Throwable -> La
            if (r0 != 0) goto L6e
            r0 = 0
            r5.currentTaskName = r0     // Catch: java.lang.Throwable -> La
            r5.doTask()     // Catch: java.lang.Throwable -> La
        L6e:
            monitor-exit(r5)
            return
        L70:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> La
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.taobao.windvane.packageapp.zipapp.ZipAppDownloaderQueue.updateState():void");
    }
}
