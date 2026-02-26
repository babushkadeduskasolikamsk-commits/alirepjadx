package androidx.room;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.room.InterfaceC2681j;
import androidx.room.InterfaceC2683k;
import androidx.room.InvalidationTracker;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.AbstractC18290b1;
import kotlinx.coroutines.flow.InterfaceC18294d;
import kotlinx.coroutines.flow.InterfaceC18297e;
import kotlinx.coroutines.flow.InterfaceC18367v0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes3.dex */
public final class MultiInstanceInvalidationClient {

    /* renamed from: a */
    public final String f9581a;

    /* renamed from: b */
    public final InvalidationTracker f9582b;

    /* renamed from: c */
    public final Context f9583c;

    /* renamed from: d */
    public final InterfaceC18448n0 f9584d;

    /* renamed from: e */
    public final AtomicBoolean f9585e;

    /* renamed from: f */
    public int f9586f;

    /* renamed from: g */
    public InterfaceC2683k f9587g;

    /* renamed from: h */
    public final InterfaceC18367v0 f9588h;

    /* renamed from: i */
    public final C2623a f9589i;

    /* renamed from: j */
    public final InterfaceC2681j f9590j;

    /* renamed from: k */
    public final ServiceConnection f9591k;

    /* renamed from: androidx.room.MultiInstanceInvalidationClient$a */
    public static final class C2623a extends InvalidationTracker.AbstractC2621b {
        public C2623a(String[] strArr) {
            super(strArr);
        }

        @Override // androidx.room.InvalidationTracker.AbstractC2621b
        /* renamed from: b */
        public boolean mo12564b() {
            return true;
        }

        @Override // androidx.room.InvalidationTracker.AbstractC2621b
        /* renamed from: c */
        public void mo12565c(Set tables) {
            Intrinsics.checkNotNullParameter(tables, "tables");
            if (MultiInstanceInvalidationClient.this.f9585e.get()) {
                return;
            }
            try {
                InterfaceC2683k interfaceC2683k = MultiInstanceInvalidationClient.this.f9587g;
                if (interfaceC2683k != null) {
                    interfaceC2683k.mo12583K0(MultiInstanceInvalidationClient.this.f9586f, (String[]) tables.toArray(new String[0]));
                }
            } catch (RemoteException unused) {
            }
        }
    }

    /* renamed from: androidx.room.MultiInstanceInvalidationClient$b */
    public static final class ServiceConnectionC2624b implements ServiceConnection {
        public ServiceConnectionC2624b() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder service) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(service, "service");
            MultiInstanceInvalidationClient.this.f9587g = InterfaceC2683k.a.m12904u(service);
            MultiInstanceInvalidationClient.this.m12575j();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
            Intrinsics.checkNotNullParameter(name, "name");
            MultiInstanceInvalidationClient.this.f9587g = null;
        }
    }

    public MultiInstanceInvalidationClient(Context context, String name, InvalidationTracker invalidationTracker) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(invalidationTracker, "invalidationTracker");
        this.f9581a = name;
        this.f9582b = invalidationTracker;
        this.f9583c = context.getApplicationContext();
        this.f9584d = invalidationTracker.m12552n().m12648y();
        this.f9585e = new AtomicBoolean(true);
        this.f9588h = AbstractC18290b1.m58763a(0, 0, BufferOverflow.SUSPEND);
        this.f9589i = new C2623a(invalidationTracker.m12553o());
        this.f9590j = new InterfaceC2681j.a() { // from class: androidx.room.MultiInstanceInvalidationClient$invalidationCallback$1
            @Override // androidx.room.InterfaceC2681j
            /* renamed from: x */
            public void mo12578x(String[] tables) {
                Intrinsics.checkNotNullParameter(tables, "tables");
                AbstractC18431j.m59116d(this.f9598a.f9584d, null, null, new C2625x5cbf7351(tables, this.f9598a, null), 3, null);
            }
        };
        this.f9591k = new ServiceConnectionC2624b();
    }

    /* renamed from: h */
    public final InterfaceC18294d m12573h(final String[] resolvedTableNames) {
        Intrinsics.checkNotNullParameter(resolvedTableNames, "resolvedTableNames");
        final InterfaceC18367v0 interfaceC18367v0 = this.f9588h;
        return new InterfaceC18294d() { // from class: androidx.room.MultiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1

            /* renamed from: androidx.room.MultiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$2 */
            public static final class C26222 implements InterfaceC18297e {

                /* renamed from: a */
                public final /* synthetic */ InterfaceC18297e f9594a;

                /* renamed from: b */
                public final /* synthetic */ String[] f9595b;

                @Metadata(m57992k = 3, m57993mv = {2, 0, 0}, m57995xi = 48)
                @DebugMetadata(m58028c = "androidx.room.MultiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$2", m58029f = "MultiInstanceInvalidationClient.android.kt", m58030i = {}, m58031l = {239}, m58032m = "emit", m58033n = {}, m58034s = {})
                /* renamed from: androidx.room.MultiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C26222.this.emit(null, this);
                    }
                }

                public C26222(InterfaceC18297e interfaceC18297e, String[] strArr) {
                    this.f9594a = interfaceC18297e;
                    this.f9595b = strArr;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.InterfaceC18297e
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object emit(java.lang.Object r11, kotlin.coroutines.Continuation r12) {
                    /*
                        r10 = this;
                        boolean r0 = r12 instanceof androidx.room.MultiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1.C26222.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r12
                        androidx.room.MultiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$2$1 r0 = (androidx.room.MultiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1.C26222.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        androidx.room.MultiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$2$1 r0 = new androidx.room.MultiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$2$1
                        r0.<init>(r12)
                    L18:
                        java.lang.Object r12 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.throwOnFailure(r12)
                        goto L77
                    L29:
                        java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                        java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                        r11.<init>(r12)
                        throw r11
                    L31:
                        kotlin.ResultKt.throwOnFailure(r12)
                        kotlinx.coroutines.flow.e r12 = r10.f9594a
                        java.util.Set r11 = (java.util.Set) r11
                        java.util.Set r2 = kotlin.collections.SetsKt.createSetBuilder()
                        java.lang.String[] r4 = r10.f9595b
                        int r5 = r4.length
                        r6 = 0
                    L40:
                        if (r6 >= r5) goto L61
                        r7 = r4[r6]
                        java.util.Iterator r8 = r11.iterator()
                    L48:
                        boolean r9 = r8.hasNext()
                        if (r9 == 0) goto L5e
                        java.lang.Object r9 = r8.next()
                        java.lang.String r9 = (java.lang.String) r9
                        boolean r9 = kotlin.text.StringsKt.equals(r7, r9, r3)
                        if (r9 == 0) goto L48
                        r2.add(r7)
                        goto L48
                    L5e:
                        int r6 = r6 + 1
                        goto L40
                    L61:
                        java.util.Set r11 = kotlin.collections.SetsKt.build(r2)
                        boolean r2 = r11.isEmpty()
                        if (r2 == 0) goto L6c
                        r11 = 0
                    L6c:
                        if (r11 == 0) goto L77
                        r0.label = r3
                        java.lang.Object r11 = r12.emit(r11, r0)
                        if (r11 != r1) goto L77
                        return r1
                    L77:
                        kotlin.Unit r11 = kotlin.Unit.INSTANCE
                        return r11
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.room.MultiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1.C26222.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // kotlinx.coroutines.flow.InterfaceC18294d
            /* renamed from: a */
            public Object mo7947a(InterfaceC18297e interfaceC18297e, Continuation continuation) {
                Object objMo7947a = interfaceC18367v0.mo7947a(new C26222(interfaceC18297e, resolvedTableNames), continuation);
                return objMo7947a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo7947a : Unit.INSTANCE;
            }
        };
    }

    /* renamed from: i */
    public final InvalidationTracker m12574i() {
        return this.f9582b;
    }

    /* renamed from: j */
    public final void m12575j() {
        try {
            InterfaceC2683k interfaceC2683k = this.f9587g;
            if (interfaceC2683k != null) {
                this.f9586f = interfaceC2683k.mo12584k1(this.f9590j, this.f9581a);
            }
        } catch (RemoteException unused) {
        }
    }

    /* renamed from: k */
    public final void m12576k(Intent serviceIntent) {
        Intrinsics.checkNotNullParameter(serviceIntent, "serviceIntent");
        if (this.f9585e.compareAndSet(true, false)) {
            this.f9583c.bindService(serviceIntent, this.f9591k, 1);
            this.f9582b.m12549k(this.f9589i);
        }
    }

    /* renamed from: l */
    public final void m12577l() {
        if (this.f9585e.compareAndSet(false, true)) {
            this.f9582b.m12561y(this.f9589i);
            try {
                InterfaceC2683k interfaceC2683k = this.f9587g;
                if (interfaceC2683k != null) {
                    interfaceC2683k.mo12585w2(this.f9590j, this.f9586f);
                }
            } catch (RemoteException unused) {
            }
            this.f9583c.unbindService(this.f9591k);
        }
    }
}
