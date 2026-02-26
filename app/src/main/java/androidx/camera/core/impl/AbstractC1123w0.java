package androidx.camera.core.impl;

import androidx.camera.core.impl.DeferrableSurface;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.AbstractC1614i;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeoutException;
import p254h1.AbstractC15002n;
import p254h1.InterfaceC14991c;

/* renamed from: androidx.camera.core.impl.w0 */
/* loaded from: classes3.dex */
public abstract class AbstractC1123w0 {

    /* renamed from: androidx.camera.core.impl.w0$a */
    public class a implements InterfaceC14991c {

        /* renamed from: a */
        public final /* synthetic */ boolean f3933a;

        /* renamed from: b */
        public final /* synthetic */ CallbackToFutureAdapter.C1421a f3934b;

        public a(boolean z11, CallbackToFutureAdapter.C1421a c1421a) {
            this.f3933a = z11;
            this.f3934b = c1421a;
        }

        @Override // p254h1.InterfaceC14991c
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(List list) {
            AbstractC1614i.m7168g(list);
            ArrayList arrayList = new ArrayList(list);
            if (this.f3933a) {
                arrayList.removeAll(Collections.singleton(null));
            }
            this.f3934b.m5632c(arrayList);
        }

        @Override // p254h1.InterfaceC14991c
        public void onFailure(Throwable th2) {
            if (th2 instanceof TimeoutException) {
                this.f3934b.m5635f(th2);
            } else {
                this.f3934b.m5632c(Collections.EMPTY_LIST);
            }
        }
    }

    /* renamed from: a */
    public static /* synthetic */ Object m4432a(final InterfaceFutureC11769o interfaceFutureC11769o, Executor executor, boolean z11, Collection collection, CallbackToFutureAdapter.C1421a c1421a) {
        c1421a.m5630a(new Runnable() { // from class: androidx.camera.core.impl.v0
            @Override // java.lang.Runnable
            public final void run() {
                interfaceFutureC11769o.cancel(true);
            }
        }, executor);
        AbstractC15002n.m52414j(interfaceFutureC11769o, new a(z11, c1421a), executor);
        return "surfaceList[" + collection + "]";
    }

    /* renamed from: c */
    public static void m4434c(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((DeferrableSurface) it.next()).m3910e();
        }
    }

    /* renamed from: d */
    public static void m4435d(List list) throws DeferrableSurface.SurfaceClosedException {
        if (list.isEmpty()) {
            return;
        }
        int i11 = 0;
        do {
            try {
                ((DeferrableSurface) list.get(i11)).m3917l();
                i11++;
            } catch (DeferrableSurface.SurfaceClosedException e11) {
                for (int i12 = i11 - 1; i12 >= 0; i12--) {
                    ((DeferrableSurface) list.get(i12)).m3910e();
                }
                throw e11;
            }
        } while (i11 < list.size());
    }

    /* renamed from: e */
    public static InterfaceFutureC11769o m4436e(final Collection collection, final boolean z11, long j11, final Executor executor, ScheduledExecutorService scheduledExecutorService) {
        ArrayList arrayList = new ArrayList();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC15002n.m52423s(((DeferrableSurface) it.next()).m3915j()));
        }
        final InterfaceFutureC11769o interfaceFutureC11769oM52421q = AbstractC15002n.m52421q(j11, scheduledExecutorService, AbstractC15002n.m52427w(arrayList));
        return CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: androidx.camera.core.impl.u0
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
            /* renamed from: a */
            public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                return AbstractC1123w0.m4432a(interfaceFutureC11769oM52421q, executor, z11, collection, c1421a);
            }
        });
    }
}
