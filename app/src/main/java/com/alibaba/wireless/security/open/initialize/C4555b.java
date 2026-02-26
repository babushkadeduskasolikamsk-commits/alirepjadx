package com.alibaba.wireless.security.open.initialize;

import android.content.Context;
import com.alibaba.wireless.security.framework.ApmMonitorAdapter;
import com.alibaba.wireless.security.framework.C4547d;
import com.alibaba.wireless.security.framework.ISGPluginManager;
import com.alibaba.wireless.security.framework.SGApmMonitorManager;
import com.alibaba.wireless.security.framework.utils.FLOG;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.initialize.IInitializeComponent;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: com.alibaba.wireless.security.open.initialize.b */
/* loaded from: classes.dex */
public class C4555b {

    /* renamed from: a */
    private Set<IInitializeComponent.IInitFinishListener> f16516a;

    /* renamed from: b */
    private Object f16517b;

    /* renamed from: c */
    private String f16518c;

    /* renamed from: d */
    private ISGPluginManager f16519d;

    /* renamed from: e */
    boolean f16520e;

    /* renamed from: com.alibaba.wireless.security.open.initialize.b$a */
    /* loaded from: classes4.dex */
    public class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f16521a;

        /* renamed from: b */
        final /* synthetic */ String f16522b;

        /* renamed from: c */
        final /* synthetic */ boolean f16523c;

        /* renamed from: d */
        final /* synthetic */ boolean f16524d;

        public a(Context context, String str, boolean z11, boolean z12) {
            this.f16521a = context;
            this.f16522b = str;
            this.f16523c = z11;
            this.f16524d = z12;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C4555b.this.m19125b(this.f16521a, this.f16522b, this.f16523c, this.f16524d);
            } catch (SecException e11) {
                e11.printStackTrace();
                C4555b.this.m19119b();
            }
        }
    }

    public C4555b() {
        this.f16516a = new HashSet();
        this.f16517b = new Object();
        this.f16518c = null;
        this.f16519d = null;
        this.f16520e = false;
    }

    /* renamed from: c */
    private void m19120c() {
        for (IInitializeComponent.IInitFinishListener iInitFinishListener : this.f16516a) {
            if (iInitFinishListener instanceof IInitializeComponent.IInitFinishListenerV2) {
                ((IInitializeComponent.IInitFinishListenerV2) iInitFinishListener).onStart();
            }
        }
    }

    /* renamed from: a */
    public ISGPluginManager m19121a() {
        return this.f16519d;
    }

    /* renamed from: b */
    public int m19125b(Context context, String str, boolean z11, boolean z12) throws SecException {
        int i11;
        synchronized (this.f16517b) {
            try {
                if (!this.f16520e) {
                    m19120c();
                    if (context == null) {
                        throw new SecException(101);
                    }
                    SGApmMonitorManager.getInstance().init(context);
                    SGApmMonitorManager.getInstance().monitorStart("plugin");
                    SGApmMonitorManager.getInstance().monitorStart("getInstance");
                    long j11 = FLOG.get_currentTime();
                    ApmMonitorAdapter.jstageStart("main", "1");
                    C4547d c4547d = new C4547d();
                    c4547d.m19073a(context, this.f16518c, str, z11, new Object[0]);
                    SGApmMonitorManager.getInstance().setSGPluginManager(c4547d);
                    ApmMonitorAdapter.jstageEnd("main", "1");
                    FLOG.printTimeCost("main", "pluginMgr.init", "", j11);
                    c4547d.getPluginInfo(c4547d.getMainPluginName());
                    FLOG.printTimeCost("main", "getInstance", "", j11);
                    SGApmMonitorManager.getInstance().monitorEnd("getInstance");
                    this.f16519d = c4547d;
                    this.f16520e = true;
                    m19118a(true);
                }
                i11 = !this.f16520e ? 1 : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return i11;
    }

    public C4555b(String str) {
        this.f16516a = new HashSet();
        this.f16517b = new Object();
        this.f16519d = null;
        this.f16520e = false;
        this.f16518c = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m19119b() {
        synchronized (this.f16517b) {
            try {
                Iterator<IInitializeComponent.IInitFinishListener> it = this.f16516a.iterator();
                while (it.hasNext()) {
                    it.next().onError();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public void m19122a(Context context, String str, boolean z11, boolean z12) throws SecException {
        if (context == null) {
            throw new SecException(101);
        }
        new Thread(new a(context, str, z11, z12), "SGloadLibraryAsync").start();
    }

    /* renamed from: a */
    public void m19123a(IInitializeComponent.IInitFinishListener iInitFinishListener) throws SecException {
        if (iInitFinishListener != null) {
            synchronized (this.f16517b) {
                this.f16516a.add(iInitFinishListener);
            }
        }
    }

    /* renamed from: a */
    private void m19118a(boolean z11) {
        for (IInitializeComponent.IInitFinishListener iInitFinishListener : this.f16516a) {
            if (z11) {
                iInitFinishListener.onSuccess();
            } else {
                iInitFinishListener.onError();
            }
        }
    }

    /* renamed from: a */
    public boolean m19124a(Context context) throws SecException {
        return true;
    }
}
