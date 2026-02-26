package androidx.camera.lifecycle;

import androidx.camera.core.ViewPort;
import androidx.camera.core.concurrent.CameraCoordinator;
import androidx.camera.core.impl.RestrictedCameraInfo;
import androidx.camera.core.internal.CameraUseCaseAdapter;
import androidx.core.util.AbstractC1614i;
import androidx.view.InterfaceC2176u;
import androidx.view.InterfaceC2178v;
import androidx.view.Lifecycle;
import androidx.view.OnLifecycleEvent;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes3.dex */
public final class LifecycleCameraRepository {

    /* renamed from: a */
    public final Object f4170a = new Object();

    /* renamed from: b */
    public final Map f4171b = new HashMap();

    /* renamed from: c */
    public final Map f4172c = new HashMap();

    /* renamed from: d */
    public final ArrayDeque f4173d = new ArrayDeque();

    /* renamed from: e */
    public CameraCoordinator f4174e;

    public static class LifecycleCameraRepositoryObserver implements InterfaceC2176u {

        /* renamed from: a */
        public final LifecycleCameraRepository f4175a;

        /* renamed from: b */
        public final InterfaceC2178v f4176b;

        public LifecycleCameraRepositoryObserver(InterfaceC2178v interfaceC2178v, LifecycleCameraRepository lifecycleCameraRepository) {
            this.f4176b = interfaceC2178v;
            this.f4175a = lifecycleCameraRepository;
        }

        /* renamed from: a */
        public InterfaceC2178v m4779a() {
            return this.f4176b;
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
        public void onDestroy(InterfaceC2178v interfaceC2178v) {
            this.f4175a.m4777m(interfaceC2178v);
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_START)
        public void onStart(InterfaceC2178v interfaceC2178v) {
            this.f4175a.m4772h(interfaceC2178v);
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
        public void onStop(InterfaceC2178v interfaceC2178v) {
            this.f4175a.m4773i(interfaceC2178v);
        }
    }

    /* renamed from: androidx.camera.lifecycle.LifecycleCameraRepository$a */
    public static abstract class AbstractC1222a {
        /* renamed from: a */
        public static AbstractC1222a m4780a(InterfaceC2178v interfaceC2178v, CameraUseCaseAdapter.AbstractC1138a abstractC1138a) {
            return new C1224a(interfaceC2178v, abstractC1138a);
        }

        /* renamed from: b */
        public abstract CameraUseCaseAdapter.AbstractC1138a mo4781b();

        /* renamed from: c */
        public abstract InterfaceC2178v mo4782c();
    }

    /* renamed from: a */
    public void m4765a(LifecycleCamera lifecycleCamera, ViewPort viewPort, List list, Collection collection, CameraCoordinator cameraCoordinator) {
        synchronized (this.f4170a) {
            try {
                AbstractC1614i.m7162a(!collection.isEmpty());
                this.f4174e = cameraCoordinator;
                InterfaceC2178v interfaceC2178vM4757r = lifecycleCamera.m4757r();
                LifecycleCameraRepositoryObserver lifecycleCameraRepositoryObserverM4768d = m4768d(interfaceC2178vM4757r);
                if (lifecycleCameraRepositoryObserverM4768d == null) {
                    return;
                }
                Set set = (Set) this.f4172c.get(lifecycleCameraRepositoryObserverM4768d);
                CameraCoordinator cameraCoordinator2 = this.f4174e;
                if (cameraCoordinator2 == null || cameraCoordinator2.mo3820b() != 2) {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        LifecycleCamera lifecycleCamera2 = (LifecycleCamera) AbstractC1614i.m7168g((LifecycleCamera) this.f4171b.get((AbstractC1222a) it.next()));
                        if (!lifecycleCamera2.equals(lifecycleCamera) && !lifecycleCamera2.m4759t().isEmpty()) {
                            throw new IllegalArgumentException("Multiple LifecycleCameras with use cases are registered to the same LifecycleOwner.");
                        }
                    }
                }
                try {
                    lifecycleCamera.m4756q().m4530b0(viewPort);
                    lifecycleCamera.m4756q().m4529Z(list);
                    lifecycleCamera.m4755d(collection);
                    if (interfaceC2178vM4757r.mo1133U1().mo10258b().isAtLeast(Lifecycle.State.STARTED)) {
                        m4772h(interfaceC2178vM4757r);
                    }
                } catch (CameraUseCaseAdapter.CameraException e11) {
                    throw new IllegalArgumentException(e11);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    public LifecycleCamera m4766b(InterfaceC2178v interfaceC2178v, CameraUseCaseAdapter cameraUseCaseAdapter) {
        synchronized (this.f4170a) {
            try {
                AbstractC1614i.m7163b(this.f4171b.get(AbstractC1222a.m4780a(interfaceC2178v, cameraUseCaseAdapter.m4520D())) == null, "LifecycleCamera already exists for the given LifecycleOwner and set of cameras");
                LifecycleCamera lifecycleCamera = new LifecycleCamera(interfaceC2178v, cameraUseCaseAdapter);
                if (cameraUseCaseAdapter.m4524J().isEmpty()) {
                    lifecycleCamera.m4761v();
                }
                if (interfaceC2178v.mo1133U1().mo10258b() == Lifecycle.State.DESTROYED) {
                    return lifecycleCamera;
                }
                m4771g(lifecycleCamera);
                return lifecycleCamera;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: c */
    public LifecycleCamera m4767c(InterfaceC2178v interfaceC2178v, CameraUseCaseAdapter.AbstractC1138a abstractC1138a) {
        LifecycleCamera lifecycleCamera;
        synchronized (this.f4170a) {
            lifecycleCamera = (LifecycleCamera) this.f4171b.get(AbstractC1222a.m4780a(interfaceC2178v, abstractC1138a));
        }
        return lifecycleCamera;
    }

    /* renamed from: d */
    public final LifecycleCameraRepositoryObserver m4768d(InterfaceC2178v interfaceC2178v) {
        synchronized (this.f4170a) {
            try {
                for (LifecycleCameraRepositoryObserver lifecycleCameraRepositoryObserver : this.f4172c.keySet()) {
                    if (interfaceC2178v.equals(lifecycleCameraRepositoryObserver.m4779a())) {
                        return lifecycleCameraRepositoryObserver;
                    }
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: e */
    public Collection m4769e() {
        Collection collectionUnmodifiableCollection;
        synchronized (this.f4170a) {
            collectionUnmodifiableCollection = Collections.unmodifiableCollection(this.f4171b.values());
        }
        return collectionUnmodifiableCollection;
    }

    /* renamed from: f */
    public final boolean m4770f(InterfaceC2178v interfaceC2178v) {
        synchronized (this.f4170a) {
            try {
                LifecycleCameraRepositoryObserver lifecycleCameraRepositoryObserverM4768d = m4768d(interfaceC2178v);
                if (lifecycleCameraRepositoryObserverM4768d == null) {
                    return false;
                }
                Iterator it = ((Set) this.f4172c.get(lifecycleCameraRepositoryObserverM4768d)).iterator();
                while (it.hasNext()) {
                    if (!((LifecycleCamera) AbstractC1614i.m7168g((LifecycleCamera) this.f4171b.get((AbstractC1222a) it.next()))).m4759t().isEmpty()) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: g */
    public final void m4771g(LifecycleCamera lifecycleCamera) {
        synchronized (this.f4170a) {
            try {
                InterfaceC2178v interfaceC2178vM4757r = lifecycleCamera.m4757r();
                AbstractC1222a abstractC1222aM4780a = AbstractC1222a.m4780a(interfaceC2178vM4757r, CameraUseCaseAdapter.m4498B((RestrictedCameraInfo) lifecycleCamera.mo2617a(), (RestrictedCameraInfo) lifecycleCamera.m4758s()));
                LifecycleCameraRepositoryObserver lifecycleCameraRepositoryObserverM4768d = m4768d(interfaceC2178vM4757r);
                Set hashSet = lifecycleCameraRepositoryObserverM4768d != null ? (Set) this.f4172c.get(lifecycleCameraRepositoryObserverM4768d) : new HashSet();
                hashSet.add(abstractC1222aM4780a);
                this.f4171b.put(abstractC1222aM4780a, lifecycleCamera);
                if (lifecycleCameraRepositoryObserverM4768d == null) {
                    LifecycleCameraRepositoryObserver lifecycleCameraRepositoryObserver = new LifecycleCameraRepositoryObserver(interfaceC2178vM4757r, this);
                    this.f4172c.put(lifecycleCameraRepositoryObserver, hashSet);
                    interfaceC2178vM4757r.mo1133U1().mo10257a(lifecycleCameraRepositoryObserver);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: h */
    public void m4772h(InterfaceC2178v interfaceC2178v) {
        synchronized (this.f4170a) {
            try {
                if (m4770f(interfaceC2178v)) {
                    if (this.f4173d.isEmpty()) {
                        this.f4173d.push(interfaceC2178v);
                    } else {
                        CameraCoordinator cameraCoordinator = this.f4174e;
                        if (cameraCoordinator == null || cameraCoordinator.mo3820b() != 2) {
                            InterfaceC2178v interfaceC2178v2 = (InterfaceC2178v) this.f4173d.peek();
                            if (!interfaceC2178v.equals(interfaceC2178v2)) {
                                m4774j(interfaceC2178v2);
                                this.f4173d.remove(interfaceC2178v);
                                this.f4173d.push(interfaceC2178v);
                            }
                        }
                    }
                    m4778n(interfaceC2178v);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: i */
    public void m4773i(InterfaceC2178v interfaceC2178v) {
        synchronized (this.f4170a) {
            try {
                this.f4173d.remove(interfaceC2178v);
                m4774j(interfaceC2178v);
                if (!this.f4173d.isEmpty()) {
                    m4778n((InterfaceC2178v) this.f4173d.peek());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: j */
    public final void m4774j(InterfaceC2178v interfaceC2178v) {
        synchronized (this.f4170a) {
            try {
                LifecycleCameraRepositoryObserver lifecycleCameraRepositoryObserverM4768d = m4768d(interfaceC2178v);
                if (lifecycleCameraRepositoryObserverM4768d == null) {
                    return;
                }
                Iterator it = ((Set) this.f4172c.get(lifecycleCameraRepositoryObserverM4768d)).iterator();
                while (it.hasNext()) {
                    ((LifecycleCamera) AbstractC1614i.m7168g((LifecycleCamera) this.f4171b.get((AbstractC1222a) it.next()))).m4761v();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: k */
    public void m4775k(Collection collection) {
        synchronized (this.f4170a) {
            try {
                Iterator it = this.f4171b.keySet().iterator();
                while (it.hasNext()) {
                    LifecycleCamera lifecycleCamera = (LifecycleCamera) this.f4171b.get((AbstractC1222a) it.next());
                    boolean zIsEmpty = lifecycleCamera.m4759t().isEmpty();
                    lifecycleCamera.m4762w(collection);
                    if (!zIsEmpty && lifecycleCamera.m4759t().isEmpty()) {
                        m4773i(lifecycleCamera.m4757r());
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: l */
    public void m4776l() {
        synchronized (this.f4170a) {
            try {
                Iterator it = this.f4171b.keySet().iterator();
                while (it.hasNext()) {
                    LifecycleCamera lifecycleCamera = (LifecycleCamera) this.f4171b.get((AbstractC1222a) it.next());
                    lifecycleCamera.m4763x();
                    m4773i(lifecycleCamera.m4757r());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: m */
    public void m4777m(InterfaceC2178v interfaceC2178v) {
        synchronized (this.f4170a) {
            try {
                LifecycleCameraRepositoryObserver lifecycleCameraRepositoryObserverM4768d = m4768d(interfaceC2178v);
                if (lifecycleCameraRepositoryObserverM4768d == null) {
                    return;
                }
                m4773i(interfaceC2178v);
                Iterator it = ((Set) this.f4172c.get(lifecycleCameraRepositoryObserverM4768d)).iterator();
                while (it.hasNext()) {
                    this.f4171b.remove((AbstractC1222a) it.next());
                }
                this.f4172c.remove(lifecycleCameraRepositoryObserverM4768d);
                lifecycleCameraRepositoryObserverM4768d.m4779a().mo1133U1().mo10260d(lifecycleCameraRepositoryObserverM4768d);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: n */
    public final void m4778n(InterfaceC2178v interfaceC2178v) {
        synchronized (this.f4170a) {
            try {
                Iterator it = ((Set) this.f4172c.get(m4768d(interfaceC2178v))).iterator();
                while (it.hasNext()) {
                    LifecycleCamera lifecycleCamera = (LifecycleCamera) this.f4171b.get((AbstractC1222a) it.next());
                    if (!((LifecycleCamera) AbstractC1614i.m7168g(lifecycleCamera)).m4759t().isEmpty()) {
                        lifecycleCamera.m4764y();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
