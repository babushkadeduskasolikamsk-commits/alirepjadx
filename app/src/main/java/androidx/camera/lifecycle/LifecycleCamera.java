package androidx.camera.lifecycle;

import android.annotation.SuppressLint;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.camera.core.CameraControl;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.InterfaceC1147l;
import androidx.camera.core.UseCase;
import androidx.camera.core.internal.CameraUseCaseAdapter;
import androidx.view.InterfaceC2176u;
import androidx.view.InterfaceC2178v;
import androidx.view.Lifecycle;
import androidx.view.OnLifecycleEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

@SuppressLint({"UsesNonDefaultVisibleForTesting"})
@RestrictTo
@VisibleForTesting
/* loaded from: classes3.dex */
public final class LifecycleCamera implements InterfaceC2176u, InterfaceC1147l {

    /* renamed from: b */
    public final InterfaceC2178v f4165b;

    /* renamed from: c */
    public final CameraUseCaseAdapter f4166c;

    /* renamed from: a */
    public final Object f4164a = new Object();

    /* renamed from: d */
    public volatile boolean f4167d = false;

    /* renamed from: e */
    public boolean f4168e = false;

    /* renamed from: f */
    public boolean f4169f = false;

    public LifecycleCamera(InterfaceC2178v interfaceC2178v, CameraUseCaseAdapter cameraUseCaseAdapter) {
        this.f4165b = interfaceC2178v;
        this.f4166c = cameraUseCaseAdapter;
        if (interfaceC2178v.mo1133U1().mo10258b().isAtLeast(Lifecycle.State.STARTED)) {
            cameraUseCaseAdapter.m4535q();
        } else {
            cameraUseCaseAdapter.m4519A();
        }
        interfaceC2178v.mo1133U1().mo10257a(this);
    }

    @Override // androidx.camera.core.InterfaceC1147l
    /* renamed from: a */
    public CameraInfo mo2617a() {
        return this.f4166c.mo2617a();
    }

    @Override // androidx.camera.core.InterfaceC1147l
    /* renamed from: c */
    public CameraControl mo2619c() {
        return this.f4166c.mo2619c();
    }

    /* renamed from: d */
    public void m4755d(Collection collection) {
        synchronized (this.f4164a) {
            this.f4166c.m4533g(collection);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy(@NonNull InterfaceC2178v interfaceC2178v) {
        synchronized (this.f4164a) {
            CameraUseCaseAdapter cameraUseCaseAdapter = this.f4166c;
            cameraUseCaseAdapter.m4527X(cameraUseCaseAdapter.m4524J());
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause(@NonNull InterfaceC2178v interfaceC2178v) {
        if (Build.VERSION.SDK_INT >= 24) {
            this.f4166c.m4534h(false);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume(@NonNull InterfaceC2178v interfaceC2178v) {
        if (Build.VERSION.SDK_INT >= 24) {
            this.f4166c.m4534h(true);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStart(@NonNull InterfaceC2178v interfaceC2178v) {
        synchronized (this.f4164a) {
            try {
                if (!this.f4168e && !this.f4169f) {
                    this.f4166c.m4535q();
                    this.f4167d = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop(@NonNull InterfaceC2178v interfaceC2178v) {
        synchronized (this.f4164a) {
            try {
                if (!this.f4168e && !this.f4169f) {
                    this.f4166c.m4519A();
                    this.f4167d = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: q */
    public CameraUseCaseAdapter m4756q() {
        return this.f4166c;
    }

    /* renamed from: r */
    public InterfaceC2178v m4757r() {
        InterfaceC2178v interfaceC2178v;
        synchronized (this.f4164a) {
            interfaceC2178v = this.f4165b;
        }
        return interfaceC2178v;
    }

    /* renamed from: s */
    public CameraInfo m4758s() {
        return this.f4166c.m4521G();
    }

    /* renamed from: t */
    public List m4759t() {
        List listUnmodifiableList;
        synchronized (this.f4164a) {
            listUnmodifiableList = Collections.unmodifiableList(this.f4166c.m4524J());
        }
        return listUnmodifiableList;
    }

    /* renamed from: u */
    public boolean m4760u(UseCase useCase) {
        boolean zContains;
        synchronized (this.f4164a) {
            zContains = this.f4166c.m4524J().contains(useCase);
        }
        return zContains;
    }

    /* renamed from: v */
    public void m4761v() {
        synchronized (this.f4164a) {
            try {
                if (this.f4168e) {
                    return;
                }
                onStop(this.f4165b);
                this.f4168e = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: w */
    public void m4762w(Collection collection) {
        synchronized (this.f4164a) {
            ArrayList arrayList = new ArrayList(collection);
            arrayList.retainAll(this.f4166c.m4524J());
            this.f4166c.m4527X(arrayList);
        }
    }

    /* renamed from: x */
    public void m4763x() {
        synchronized (this.f4164a) {
            CameraUseCaseAdapter cameraUseCaseAdapter = this.f4166c;
            cameraUseCaseAdapter.m4527X(cameraUseCaseAdapter.m4524J());
        }
    }

    /* renamed from: y */
    public void m4764y() {
        synchronized (this.f4164a) {
            try {
                if (this.f4168e) {
                    this.f4168e = false;
                    if (this.f4165b.mo1133U1().mo10258b().isAtLeast(Lifecycle.State.STARTED)) {
                        onStart(this.f4165b);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
