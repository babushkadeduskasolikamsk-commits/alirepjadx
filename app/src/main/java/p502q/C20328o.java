package p502q;

import p235g0.AbstractC14661b;
import p235g0.AbstractC14671l;
import p610t.C21655c;
import p692w.C22604c;

/* renamed from: q.o */
/* loaded from: classes.dex */
public class C20328o implements InterfaceC20329p {

    /* renamed from: a */
    public long f59819a = 0;

    /* renamed from: b */
    public long f59820b = 0;

    /* renamed from: c */
    public long f59821c = 0;

    /* renamed from: d */
    public long f59822d = 0;

    /* renamed from: e */
    public boolean f59823e = true;

    @Override // p502q.InterfaceC20329p
    public void commitFail(String str, int i11, String str2, String str3) {
        C20314a.commitFail(str, i11, str2, str3);
    }

    @Override // p502q.InterfaceC20329p
    public void commitPackageQueueInfo(String str, long j11, long j12) {
        C20314a.commitPackageQueueInfo(str, j11, j12);
    }

    @Override // p502q.InterfaceC20329p
    public void commitPackageUpdateStartInfo(long j11, long j12) {
        C20314a.commitPackageUpdateStartInfo(j11, j12);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0079  */
    @Override // p502q.InterfaceC20329p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void commitPackageVisitError(java.lang.String r13, java.lang.String r14, java.lang.String r15) {
        /*
            r12 = this;
            java.lang.String r0 = "-"
            long r1 = r12.f59820b
            java.lang.String r3 = "WVPackageMonitorImpl"
            r4 = 0
            int r6 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r6 != 0) goto L12
            java.lang.String r13 = "WVMonitor must be init first"
            p235g0.AbstractC14671l.m51727i(r3, r13)
            return
        L12:
            java.lang.String r1 = "22"
            boolean r1 = r15.equals(r1)
            if (r1 == 0) goto L20
            java.lang.String r13 = "Ignore force online failed"
            p235g0.AbstractC14671l.m51719a(r3, r13)
            return
        L20:
            java.lang.String r1 = "FIRST_INSTALL"
            long r6 = p235g0.AbstractC14661b.m51677g(r3, r1, r4)
            java.lang.String r2 = " errorCode :"
            java.lang.String r8 = " errorMsg : "
            int r9 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r9 != 0) goto L61
            long r4 = java.lang.System.currentTimeMillis()
            long r6 = r12.f59820b
            long r6 = r4 - r6
            r9 = 30000(0x7530, double:1.4822E-319)
            int r11 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r11 <= 0) goto L40
            p235g0.AbstractC14661b.m51682l(r3, r1, r4)
            goto L61
        L40:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "ignore visit error : pkgName : "
            r0.append(r1)
            r0.append(r13)
            r0.append(r8)
            r0.append(r14)
            r0.append(r2)
            r0.append(r15)
            java.lang.String r13 = r0.toString()
            p235g0.AbstractC14671l.m51727i(r3, r13)
            return
        L61:
            boolean r1 = r12.f59823e
            if (r1 == 0) goto La2
            r1 = 0
            if (r13 == 0) goto L79
            boolean r4 = r13.contains(r0)     // Catch: java.lang.Throwable -> L77
            if (r4 == 0) goto L79
            int r0 = r13.lastIndexOf(r0)     // Catch: java.lang.Throwable -> L77
            java.lang.String r0 = r13.substring(r1, r0)     // Catch: java.lang.Throwable -> L77
            goto L7a
        L77:
            r0 = move-exception
            goto L9c
        L79:
            r0 = r13
        L7a:
            java.lang.String r4 = "12"
            boolean r4 = r15.equals(r4)     // Catch: java.lang.Throwable -> L77
            if (r4 != 0) goto L93
            java.lang.String r4 = "15"
            boolean r4 = r15.equals(r4)     // Catch: java.lang.Throwable -> L77
            if (r4 == 0) goto L8b
            goto L93
        L8b:
            t.c r4 = p610t.C21655c.getInstance()     // Catch: java.lang.Throwable -> L77
            r4.updateAccessTimes(r0, r1)     // Catch: java.lang.Throwable -> L77
            goto La2
        L93:
            t.c r4 = p610t.C21655c.getInstance()     // Catch: java.lang.Throwable -> L77
            r5 = 1
            r4.updateAccessTimes(r0, r5)     // Catch: java.lang.Throwable -> L77
            goto La2
        L9c:
            boolean r0 = r0 instanceof java.lang.ClassNotFoundException
            if (r0 == 0) goto La2
            r12.f59823e = r1
        La2:
            p502q.C20314a.commitPackageAppVisitError(r13, r14, r15)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "pkgName : "
            r0.append(r1)
            r0.append(r13)
            r0.append(r8)
            r0.append(r14)
            r0.append(r2)
            r0.append(r15)
            java.lang.String r13 = r0.toString()
            p235g0.AbstractC14671l.m51719a(r3, r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p502q.C20328o.commitPackageVisitError(java.lang.String, java.lang.String, java.lang.String):void");
    }

    @Override // p502q.InterfaceC20329p
    public void commitPackageVisitInfo(String str, String str2, long j11, long j12, long j13, long j14, long j15) {
        C20314a.commitPackageVisitInfo(str, str2, j11, j12, j13, j14, j15);
    }

    @Override // p502q.InterfaceC20329p
    public void commitPackageVisitSuccess(String str, long j11) {
        if (this.f59820b == 0) {
            AbstractC14671l.m51727i("WVPackageMonitorImpl", "WVMonitor must be init first");
            return;
        }
        if (AbstractC14661b.m51677g("WVPackageMonitorImpl", "FIRST_INSTALL", 0L) == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.f59820b <= 30000) {
                AbstractC14671l.m51727i("WVPackageMonitorImpl", "ignore visit success : pkgName : " + str);
                return;
            }
            AbstractC14661b.m51682l("WVPackageMonitorImpl", "FIRST_INSTALL", jCurrentTimeMillis);
        }
        if (this.f59823e) {
            try {
                C21655c.getInstance().updateAccessTimes(str, false);
            } catch (Throwable th2) {
                if (th2 instanceof ClassNotFoundException) {
                    this.f59823e = false;
                }
            }
        }
        C20314a.commitPackageVisitSuccess(str, j11);
    }

    @Override // p502q.InterfaceC20329p
    public void commitPackageWarning(String str, String str2) {
        AbstractC14671l.m51739u("WVPackageMonitorImpl", "pkgName : " + str + " url : " + str2 + " not in zipApp");
        C20314a.commitPackageAppWarning(str, str2);
    }

    @Override // p502q.InterfaceC20329p
    public void commitZCacheDiurnalOverview(String str) {
        C20314a.commitZCacheDiurnalOverview(str);
    }

    @Override // p502q.InterfaceC20329p
    public void commitZCacheDownLoadTime(String str, long j11, long j12, long j13, String str2, boolean z11) {
        C20314a.commitZCacheDownLoadTime(str, j11, j12, j13, str2, z11);
    }

    @Override // p502q.InterfaceC20329p
    public void onStartCleanAppCache(long j11, int i11, int i12, int i13, float f11, int i14, int i15, float f12, int i16) {
        C20314a.commitPackageClearUpInfo(j11, i11, i12, i13, f11, i14, i15, f12, i16);
    }

    @Override // p502q.InterfaceC20329p
    public void packageApp(C22604c c22604c, String str, String str2, String str3, boolean z11, long j11, long j12, int i11, String str4, boolean z12, long j13) {
        String str5 = z12 ? "1" : "0";
        long j14 = c22604c.f67217t + this.f59819a;
        long j15 = this.f59820b;
        C20314a.commitPackageAppUpdateInfo(c22604c, j15 <= j14 ? (j15 <= 0 || j15 <= this.f59821c) ? "2" : "1" : "0", str5, j11, j12, System.currentTimeMillis() - j14, j13 - j14);
        if (z11) {
            C20314a.commitPackageAppUpdateSuccess(c22604c.name);
        } else {
            C20314a.commitPackageAppUpdateError(String.valueOf(i11), str4, c22604c.name);
        }
    }

    @Override // p502q.InterfaceC20329p
    public void uploadBackgroundTime(long j11) {
        this.f59821c = j11;
        AbstractC14671l.m51727i("WVPackageMonitorImpl", "uploadBackgroundTime : " + j11);
    }

    @Override // p502q.InterfaceC20329p
    public void uploadDiffTimeTime(long j11) {
        this.f59819a = j11;
        AbstractC14671l.m51727i("WVPackageMonitorImpl", "uploadDiffTime : " + j11);
    }

    @Override // p502q.InterfaceC20329p
    public void uploadStartAppTime(long j11) {
        this.f59820b = j11;
        AbstractC14671l.m51727i("WVPackageMonitorImpl", "uploadAppResumeTime : " + j11);
    }
}
