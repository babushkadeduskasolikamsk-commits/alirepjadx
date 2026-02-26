package com.p125uc.webview.export.internal.setup;

import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.p125uc.webview.export.internal.utility.Log;
import java.util.List;

/* renamed from: com.uc.webview.export.internal.setup.ax */
/* loaded from: classes5.dex */
public abstract class AbstractC13171ax extends AbstractC13213l {

    /* renamed from: a */
    protected AbstractC13195bu f39256a;

    /* renamed from: a */
    public abstract AbstractC13195bu mo47064a(C13194bt c13194bt);

    /* renamed from: a */
    public void mo47065a(String str, Object obj) {
    }

    /* JADX WARN: Can't wrap try/catch for region: R(20:0|2|96|3|(1:5)|10|(8:12|(2:14|6f)|29|(1:31)|64|(1:66)|81|(2:83|(3:(1:86)|87|88)(1:98))(1:89))(1:32)|33|(1:35)|36|(2:38|111)|54|94|55|63|64|(0)|81|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01b3, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x01b5, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x01b7, code lost:
    
        setException(new com.p125uc.webview.export.internal.setup.UCSetupException(4018, r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x01c2, code lost:
    
        setException(r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0200 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0260 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.uc.webview.export.internal.setup.UCSetupException] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.uc.webview.export.internal.setup.UCSetupException] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m47067b(com.p125uc.webview.export.internal.setup.C13194bt r20) {
        /*
            Method dump skipped, instructions count: 609
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p125uc.webview.export.internal.setup.AbstractC13171ax.m47067b(com.uc.webview.export.internal.setup.bt):void");
    }

    /* renamed from: a */
    public final void m47066a(List<C13194bt> list) {
        StringBuilder sb2 = new StringBuilder("runQuick ucms:");
        sb2.append(list == null ? "null" : Integer.valueOf(list.size()));
        Log.m47245i("StandardSetupTask", sb2.toString());
        IWaStat.WaStat.stat(IWaStat.SETUP_UCM_LIST_SIZE, Integer.toString(list == null ? 0 : list.size()));
        if (list != null && list.size() > 0) {
            m47067b(list.get(0));
        } else {
            throw new UCSetupException(3004, "UCM packages not found, status:" + C13153af.m47023c());
        }
    }
}
