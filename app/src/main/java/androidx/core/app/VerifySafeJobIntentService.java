package androidx.core.app;

import android.os.Build;
import androidx.core.app.JobIntentService;

/* loaded from: classes3.dex */
public abstract class VerifySafeJobIntentService extends JobIntentService {
    @Override // androidx.core.app.JobIntentService
    /* renamed from: a */
    public final JobIntentService.InterfaceC1512e mo6579a() {
        try {
            return super.mo6579a();
        } catch (SecurityException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    @Override // androidx.core.app.JobIntentService, android.app.Service
    public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 26) {
            this.mJobImpl = new VerifySafeJobServiceEngineImpl(this);
        } else {
            this.mJobImpl = null;
        }
    }
}
