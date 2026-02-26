package com.taobao.wireless.security.sdk.initialize;

import android.content.Context;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.SecurityGuardManager;
import com.alibaba.wireless.security.open.initialize.IInitializeComponent;
import com.taobao.wireless.security.sdk.initialize.IInitializeComponent;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: com.taobao.wireless.security.sdk.initialize.a */
/* loaded from: classes.dex */
public class C13010a implements IInitializeComponent {

    /* renamed from: a */
    private Set<a> f38581a = new HashSet();

    /* renamed from: b */
    private Object f38582b = new Object();

    /* renamed from: com.taobao.wireless.security.sdk.initialize.a$a */
    /* loaded from: classes5.dex */
    public class a implements IInitializeComponent.IInitFinishListener {

        /* renamed from: a */
        IInitializeComponent.IInitFinishListener f38583a;

        public a(C13010a c13010a, IInitializeComponent.IInitFinishListener iInitFinishListener) {
            this.f38583a = iInitFinishListener;
        }

        @Override // com.alibaba.wireless.security.open.initialize.IInitializeComponent.IInitFinishListener
        public void onError() {
            this.f38583a.onError();
        }

        @Override // com.alibaba.wireless.security.open.initialize.IInitializeComponent.IInitFinishListener
        public void onSuccess() {
            this.f38583a.onSuccess();
        }
    }

    @Override // com.taobao.wireless.security.sdk.initialize.IInitializeComponent
    public int initialize(Context context) {
        try {
            return SecurityGuardManager.getInitializer().initialize(context);
        } catch (SecException e11) {
            e11.printStackTrace();
            return 1;
        }
    }

    @Override // com.taobao.wireless.security.sdk.initialize.IInitializeComponent
    public synchronized void initializeAsync(Context context) {
        SecurityGuardManager.getInitializer().initializeAsync(context);
    }

    @Override // com.taobao.wireless.security.sdk.initialize.IInitializeComponent
    public boolean isSoValid(Context context) {
        return true;
    }

    @Override // com.taobao.wireless.security.sdk.initialize.IInitializeComponent
    public synchronized void loadLibraryAsync(Context context) {
        SecurityGuardManager.getInitializer().initializeAsync(context);
    }

    @Override // com.taobao.wireless.security.sdk.initialize.IInitializeComponent
    public synchronized int loadLibrarySync(Context context) {
        try {
        } catch (SecException e11) {
            e11.printStackTrace();
            return 1;
        }
        return SecurityGuardManager.getInitializer().loadLibrarySync(context);
    }

    @Override // com.taobao.wireless.security.sdk.initialize.IInitializeComponent
    public void registerInitFinishListener(IInitializeComponent.IInitFinishListener iInitFinishListener) {
        if (iInitFinishListener == null) {
            return;
        }
        a aVar = new a(this, iInitFinishListener);
        synchronized (this.f38582b) {
            this.f38581a.add(aVar);
        }
        try {
            SecurityGuardManager.getInitializer().registerInitFinishListener(aVar);
        } catch (SecException e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.taobao.wireless.security.sdk.initialize.IInitializeComponent
    public void unregisterInitFinishListener(IInitializeComponent.IInitFinishListener iInitFinishListener) {
        a next;
        if (iInitFinishListener == null) {
            return;
        }
        synchronized (this.f38582b) {
            try {
                Iterator<a> it = this.f38581a.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (next.f38583a == iInitFinishListener) {
                            break;
                        }
                    }
                }
                if (next != null) {
                    this.f38581a.remove(next);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (next == null) {
            return;
        }
        try {
            SecurityGuardManager.getInitializer().unregisterInitFinishListener(next);
        } catch (SecException e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.taobao.wireless.security.sdk.initialize.IInitializeComponent
    public void loadLibraryAsync(Context context, String str) {
        try {
            SecurityGuardManager.getInitializer().loadLibraryAsync(context, str);
        } catch (SecException e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.taobao.wireless.security.sdk.initialize.IInitializeComponent
    public int loadLibrarySync(Context context, String str) {
        try {
            return SecurityGuardManager.getInitializer().loadLibrarySync(context, str);
        } catch (SecException e11) {
            e11.printStackTrace();
            return 1;
        }
    }
}
