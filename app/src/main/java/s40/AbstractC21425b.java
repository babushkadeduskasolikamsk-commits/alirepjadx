package s40;

import androidx.annotation.VisibleForTesting;
import com.google.firebase.perf.p116v1.ApplicationProcessState;
import java.lang.ref.WeakReference;
import s40.C21424a;

/* renamed from: s40.b */
/* loaded from: classes.dex */
public abstract class AbstractC21425b implements C21424a.b {
    private final WeakReference<C21424a.b> appStateCallback;
    private final C21424a appStateMonitor;
    private ApplicationProcessState currentAppState;
    private boolean isRegisteredForAppState;

    public AbstractC21425b() {
        this(C21424a.m68767b());
    }

    public ApplicationProcessState getAppState() {
        return this.currentAppState;
    }

    @VisibleForTesting
    public WeakReference<C21424a.b> getAppStateCallback() {
        return this.appStateCallback;
    }

    public void incrementTsnsCount(int i11) {
        this.appStateMonitor.m68772e(i11);
    }

    @Override // s40.C21424a.b
    public void onUpdateAppState(ApplicationProcessState applicationProcessState) {
        ApplicationProcessState applicationProcessState2 = this.currentAppState;
        ApplicationProcessState applicationProcessState3 = ApplicationProcessState.APPLICATION_PROCESS_STATE_UNKNOWN;
        if (applicationProcessState2 == applicationProcessState3) {
            this.currentAppState = applicationProcessState;
        } else {
            if (applicationProcessState2 == applicationProcessState || applicationProcessState == applicationProcessState3) {
                return;
            }
            this.currentAppState = ApplicationProcessState.FOREGROUND_BACKGROUND;
        }
    }

    public void registerForAppState() {
        if (this.isRegisteredForAppState) {
            return;
        }
        this.currentAppState = this.appStateMonitor.m68770a();
        this.appStateMonitor.m68777k(this.appStateCallback);
        this.isRegisteredForAppState = true;
    }

    public void unregisterForAppState() {
        if (this.isRegisteredForAppState) {
            this.appStateMonitor.m68782p(this.appStateCallback);
            this.isRegisteredForAppState = false;
        }
    }

    public AbstractC21425b(C21424a c21424a) {
        this.isRegisteredForAppState = false;
        this.currentAppState = ApplicationProcessState.APPLICATION_PROCESS_STATE_UNKNOWN;
        this.appStateMonitor = c21424a;
        this.appStateCallback = new WeakReference<>(this);
    }
}
