package androidx.paging.multicast;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.InterfaceC18514w;
import kotlinx.coroutines.channels.InterfaceC18221r;
import kotlinx.coroutines.flow.InterfaceC18294d;

/* loaded from: classes3.dex */
public final class ChannelManager {

    /* renamed from: a */
    public final Actor f8535a;

    /* renamed from: b */
    public final InterfaceC18448n0 f8536b;

    /* renamed from: c */
    public final int f8537c;

    /* renamed from: d */
    public final boolean f8538d;

    /* renamed from: e */
    public final Function2 f8539e;

    /* renamed from: f */
    public final boolean f8540f;

    /* renamed from: g */
    public final InterfaceC18294d f8541g;

    public final class Actor extends StoreRealActor {

        /* renamed from: f */
        public final InterfaceC2387a f8542f;

        /* renamed from: g */
        public SharedFlowProducer f8543g;

        /* renamed from: h */
        public boolean f8544h;

        /* renamed from: i */
        public InterfaceC18514w f8545i;

        /* renamed from: j */
        public final List f8546j;

        public Actor() {
            super(ChannelManager.this.f8536b);
            this.f8542f = AbstractC2389c.m11285a(ChannelManager.this.f8537c);
            this.f8546j = new ArrayList();
        }

        @Override // androidx.paging.multicast.StoreRealActor
        /* renamed from: f */
        public void mo11238f() {
            Iterator it = this.f8546j.iterator();
            while (it.hasNext()) {
                ((C2379a) it.next()).m11248a();
            }
            this.f8546j.clear();
            SharedFlowProducer sharedFlowProducer = this.f8543g;
            if (sharedFlowProducer != null) {
                sharedFlowProducer.m11272d();
            }
        }

        /* renamed from: h */
        public final void m11239h() {
            if (this.f8543g == null) {
                SharedFlowProducer sharedFlowProducerM11247p = m11247p();
                this.f8543g = sharedFlowProducerM11247p;
                this.f8544h = false;
                Intrinsics.checkNotNull(sharedFlowProducerM11247p);
                sharedFlowProducerM11247p.m11274f();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x0071  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x00db  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* renamed from: i */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final /* synthetic */ java.lang.Object m11240i(androidx.paging.multicast.ChannelManager.C2379a r6, kotlin.coroutines.Continuation r7) {
            /*
                Method dump skipped, instructions count: 246
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.multicast.ChannelManager.Actor.m11240i(androidx.paging.multicast.ChannelManager$a, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* renamed from: j */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final /* synthetic */ java.lang.Object m11241j(androidx.paging.multicast.ChannelManager.AbstractC2380b.a r7, kotlin.coroutines.Continuation r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof androidx.paging.multicast.ChannelManager$Actor$doAdd$1
                if (r0 == 0) goto L13
                r0 = r8
                androidx.paging.multicast.ChannelManager$Actor$doAdd$1 r0 = (androidx.paging.multicast.ChannelManager$Actor$doAdd$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                androidx.paging.multicast.ChannelManager$Actor$doAdd$1 r0 = new androidx.paging.multicast.ChannelManager$Actor$doAdd$1
                r0.<init>(r6, r8)
            L18:
                java.lang.Object r8 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L35
                if (r2 != r3) goto L2d
                java.lang.Object r7 = r0.L$0
                androidx.paging.multicast.ChannelManager$Actor r7 = (androidx.paging.multicast.ChannelManager.Actor) r7
                kotlin.ResultKt.throwOnFailure(r8)
                goto L50
            L2d:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L35:
                kotlin.ResultKt.throwOnFailure(r8)
                androidx.paging.multicast.ChannelManager$a r8 = new androidx.paging.multicast.ChannelManager$a
                kotlinx.coroutines.channels.r r7 = r7.m11254a()
                r2 = 2
                r4 = 0
                r5 = 0
                r8.<init>(r7, r5, r2, r4)
                r0.L$0 = r6
                r0.label = r3
                java.lang.Object r7 = r6.m11240i(r8, r0)
                if (r7 != r1) goto L4f
                return r1
            L4f:
                r7 = r6
            L50:
                r7.m11239h()
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.multicast.ChannelManager.Actor.m11241j(androidx.paging.multicast.ChannelManager$b$a, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* renamed from: k */
        public final void m11242k(AbstractC2380b.b.a aVar) {
            this.f8544h = true;
            Iterator it = this.f8546j.iterator();
            while (it.hasNext()) {
                ((C2379a) it.next()).m11249b(aVar.m11255a());
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x0088  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* renamed from: l */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final /* synthetic */ java.lang.Object m11243l(androidx.paging.multicast.ChannelManager.AbstractC2380b.b.c r6, kotlin.coroutines.Continuation r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof androidx.paging.multicast.ChannelManager$Actor$doDispatchValue$1
                if (r0 == 0) goto L13
                r0 = r7
                androidx.paging.multicast.ChannelManager$Actor$doDispatchValue$1 r0 = (androidx.paging.multicast.ChannelManager$Actor$doDispatchValue$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                androidx.paging.multicast.ChannelManager$Actor$doDispatchValue$1 r0 = new androidx.paging.multicast.ChannelManager$Actor$doDispatchValue$1
                r0.<init>(r5, r7)
            L18:
                java.lang.Object r7 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L48
                if (r2 == r4) goto L3c
                if (r2 != r3) goto L34
                java.lang.Object r6 = r0.L$1
                java.util.Iterator r6 = (java.util.Iterator) r6
                java.lang.Object r2 = r0.L$0
                androidx.paging.multicast.ChannelManager$b$b$c r2 = (androidx.paging.multicast.ChannelManager.AbstractC2380b.b.c) r2
                kotlin.ResultKt.throwOnFailure(r7)
                goto L82
            L34:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L3c:
                java.lang.Object r6 = r0.L$1
                androidx.paging.multicast.ChannelManager$b$b$c r6 = (androidx.paging.multicast.ChannelManager.AbstractC2380b.b.c) r6
                java.lang.Object r2 = r0.L$0
                androidx.paging.multicast.ChannelManager$Actor r2 = (androidx.paging.multicast.ChannelManager.Actor) r2
                kotlin.ResultKt.throwOnFailure(r7)
                goto L63
            L48:
                kotlin.ResultKt.throwOnFailure(r7)
                androidx.paging.multicast.ChannelManager r7 = androidx.paging.multicast.ChannelManager.this
                kotlin.jvm.functions.Function2 r7 = androidx.paging.multicast.ChannelManager.m11230c(r7)
                java.lang.Object r2 = r6.m11258b()
                r0.L$0 = r5
                r0.L$1 = r6
                r0.label = r4
                java.lang.Object r7 = r7.invoke(r2, r0)
                if (r7 != r1) goto L62
                goto L9a
            L62:
                r2 = r5
            L63:
                androidx.paging.multicast.a r7 = r2.f8542f
                r7.mo11281a(r6)
                r2.f8544h = r4
                androidx.paging.multicast.a r7 = r2.f8542f
                boolean r7 = r7.isEmpty()
                if (r7 == 0) goto L78
                kotlinx.coroutines.w r7 = r6.m11257a()
                r2.f8545i = r7
            L78:
                java.util.List r7 = r2.f8546j
                java.lang.Iterable r7 = (java.lang.Iterable) r7
                java.util.Iterator r7 = r7.iterator()
                r2 = r6
                r6 = r7
            L82:
                boolean r7 = r6.hasNext()
                if (r7 == 0) goto L9b
                java.lang.Object r7 = r6.next()
                androidx.paging.multicast.ChannelManager$a r7 = (androidx.paging.multicast.ChannelManager.C2379a) r7
                r0.L$0 = r2
                r0.L$1 = r6
                r0.label = r3
                java.lang.Object r7 = r7.m11250c(r2, r0)
                if (r7 != r1) goto L82
            L9a:
                return r1
            L9b:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.multicast.ChannelManager.Actor.m11243l(androidx.paging.multicast.ChannelManager$b$b$c, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* renamed from: m */
        public final void m11244m(SharedFlowProducer sharedFlowProducer) {
            if (this.f8543g != sharedFlowProducer) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (C2379a c2379a : this.f8546j) {
                if (c2379a.m11251d()) {
                    if (ChannelManager.this.f8538d) {
                        arrayList.add(c2379a);
                    } else {
                        c2379a.m11248a();
                    }
                } else if (this.f8544h) {
                    arrayList2.add(c2379a);
                } else if (ChannelManager.this.f8538d) {
                    arrayList.add(c2379a);
                } else {
                    c2379a.m11248a();
                }
            }
            this.f8546j.clear();
            this.f8546j.addAll(arrayList2);
            this.f8546j.addAll(arrayList);
            this.f8543g = null;
            if (arrayList2.isEmpty()) {
                return;
            }
            m11239h();
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* renamed from: n */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final /* synthetic */ java.lang.Object m11245n(kotlinx.coroutines.channels.InterfaceC18221r r6, kotlin.coroutines.Continuation r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof androidx.paging.multicast.ChannelManager$Actor$doRemove$1
                if (r0 == 0) goto L13
                r0 = r7
                androidx.paging.multicast.ChannelManager$Actor$doRemove$1 r0 = (androidx.paging.multicast.ChannelManager$Actor$doRemove$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                androidx.paging.multicast.ChannelManager$Actor$doRemove$1 r0 = new androidx.paging.multicast.ChannelManager$Actor$doRemove$1
                r0.<init>(r5, r7)
            L18:
                java.lang.Object r7 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L31
                if (r2 != r3) goto L29
                kotlin.ResultKt.throwOnFailure(r7)
                goto L7e
            L29:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L31:
                kotlin.ResultKt.throwOnFailure(r7)
                java.util.List r7 = r5.f8546j
                java.util.Iterator r7 = r7.iterator()
                r2 = 0
            L3b:
                boolean r4 = r7.hasNext()
                if (r4 == 0) goto L59
                java.lang.Object r4 = r7.next()
                androidx.paging.multicast.ChannelManager$a r4 = (androidx.paging.multicast.ChannelManager.C2379a) r4
                boolean r4 = r4.m11253f(r6)
                java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
                boolean r4 = r4.booleanValue()
                if (r4 == 0) goto L56
                goto L5a
            L56:
                int r2 = r2 + 1
                goto L3b
            L59:
                r2 = -1
            L5a:
                if (r2 < 0) goto L7e
                java.util.List r6 = r5.f8546j
                r6.remove(r2)
                java.util.List r6 = r5.f8546j
                boolean r6 = r6.isEmpty()
                if (r6 == 0) goto L7e
                androidx.paging.multicast.ChannelManager r6 = androidx.paging.multicast.ChannelManager.this
                boolean r6 = androidx.paging.multicast.ChannelManager.m11229b(r6)
                if (r6 != 0) goto L7e
                androidx.paging.multicast.SharedFlowProducer r6 = r5.f8543g
                if (r6 == 0) goto L7e
                r0.label = r3
                java.lang.Object r6 = r6.m11273e(r0)
                if (r6 != r1) goto L7e
                return r1
            L7e:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.multicast.ChannelManager.Actor.m11245n(kotlinx.coroutines.channels.r, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
        
            if (m11241j((androidx.paging.multicast.ChannelManager.AbstractC2380b.a) r7, r0) == r1) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x005a, code lost:
        
            if (m11245n(r7, r0) == r1) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0069, code lost:
        
            if (m11243l((androidx.paging.multicast.ChannelManager.AbstractC2380b.b.c) r7, r0) == r1) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x006b, code lost:
        
            return r1;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // androidx.paging.multicast.StoreRealActor
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object mo11237e(androidx.paging.multicast.ChannelManager.AbstractC2380b r7, kotlin.coroutines.Continuation r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof androidx.paging.multicast.ChannelManager$Actor$handle$1
                if (r0 == 0) goto L13
                r0 = r8
                androidx.paging.multicast.ChannelManager$Actor$handle$1 r0 = (androidx.paging.multicast.ChannelManager$Actor$handle$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                androidx.paging.multicast.ChannelManager$Actor$handle$1 r0 = new androidx.paging.multicast.ChannelManager$Actor$handle$1
                r0.<init>(r6, r8)
            L18:
                java.lang.Object r8 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 3
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L38
                if (r2 == r5) goto L34
                if (r2 == r4) goto L34
                if (r2 != r3) goto L2c
                goto L34
            L2c:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L34:
                kotlin.ResultKt.throwOnFailure(r8)
                goto L83
            L38:
                kotlin.ResultKt.throwOnFailure(r8)
                boolean r8 = r7 instanceof androidx.paging.multicast.ChannelManager.AbstractC2380b.a
                if (r8 == 0) goto L4a
                androidx.paging.multicast.ChannelManager$b$a r7 = (androidx.paging.multicast.ChannelManager.AbstractC2380b.a) r7
                r0.label = r5
                java.lang.Object r7 = r6.m11241j(r7, r0)
                if (r7 != r1) goto L83
                goto L6b
            L4a:
                boolean r8 = r7 instanceof androidx.paging.multicast.ChannelManager.AbstractC2380b.c
                if (r8 == 0) goto L5d
                androidx.paging.multicast.ChannelManager$b$c r7 = (androidx.paging.multicast.ChannelManager.AbstractC2380b.c) r7
                kotlinx.coroutines.channels.r r7 = r7.m11259a()
                r0.label = r4
                java.lang.Object r7 = r6.m11245n(r7, r0)
                if (r7 != r1) goto L83
                goto L6b
            L5d:
                boolean r8 = r7 instanceof androidx.paging.multicast.ChannelManager.AbstractC2380b.b.c
                if (r8 == 0) goto L6c
                androidx.paging.multicast.ChannelManager$b$b$c r7 = (androidx.paging.multicast.ChannelManager.AbstractC2380b.b.c) r7
                r0.label = r3
                java.lang.Object r7 = r6.m11243l(r7, r0)
                if (r7 != r1) goto L83
            L6b:
                return r1
            L6c:
                boolean r8 = r7 instanceof androidx.paging.multicast.ChannelManager.AbstractC2380b.b.a
                if (r8 == 0) goto L76
                androidx.paging.multicast.ChannelManager$b$b$a r7 = (androidx.paging.multicast.ChannelManager.AbstractC2380b.b.a) r7
                r6.m11242k(r7)
                goto L83
            L76:
                boolean r8 = r7 instanceof androidx.paging.multicast.ChannelManager.AbstractC2380b.b.C23504b
                if (r8 == 0) goto L83
                androidx.paging.multicast.ChannelManager$b$b$b r7 = (androidx.paging.multicast.ChannelManager.AbstractC2380b.b.C23504b) r7
                androidx.paging.multicast.SharedFlowProducer r7 = r7.m11256a()
                r6.m11244m(r7)
            L83:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.multicast.ChannelManager.Actor.mo11237e(androidx.paging.multicast.ChannelManager$b, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* renamed from: p */
        public final SharedFlowProducer m11247p() {
            return new SharedFlowProducer(ChannelManager.this.f8536b, ChannelManager.this.f8541g, new ChannelManager$Actor$newProducer$1(this));
        }
    }

    /* renamed from: androidx.paging.multicast.ChannelManager$a */
    public static final class C2379a {

        /* renamed from: a */
        public final InterfaceC18221r f8548a;

        /* renamed from: b */
        public boolean f8549b;

        public C2379a(InterfaceC18221r channel, boolean z11) {
            Intrinsics.checkNotNullParameter(channel, "channel");
            this.f8548a = channel;
            this.f8549b = z11;
        }

        /* renamed from: a */
        public final void m11248a() {
            InterfaceC18221r.a.m58603a(this.f8548a, null, 1, null);
        }

        /* renamed from: b */
        public final void m11249b(Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            this.f8549b = true;
            this.f8548a.mo11154z(error);
        }

        /* renamed from: c */
        public final Object m11250c(AbstractC2380b.b.c cVar, Continuation continuation) {
            this.f8549b = true;
            Object objMo11151B = this.f8548a.mo11151B(cVar, continuation);
            return objMo11151B == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo11151B : Unit.INSTANCE;
        }

        /* renamed from: d */
        public final boolean m11251d() {
            return this.f8549b;
        }

        /* renamed from: e */
        public final boolean m11252e(C2379a entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            return this.f8548a == entry.f8548a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C2379a)) {
                return false;
            }
            C2379a c2379a = (C2379a) obj;
            return Intrinsics.areEqual(this.f8548a, c2379a.f8548a) && this.f8549b == c2379a.f8549b;
        }

        /* renamed from: f */
        public final boolean m11253f(InterfaceC18221r channel) {
            Intrinsics.checkNotNullParameter(channel, "channel");
            return this.f8548a == channel;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int hashCode() {
            InterfaceC18221r interfaceC18221r = this.f8548a;
            int iHashCode = (interfaceC18221r != null ? interfaceC18221r.hashCode() : 0) * 31;
            boolean z11 = this.f8549b;
            int i11 = z11;
            if (z11 != 0) {
                i11 = 1;
            }
            return iHashCode + i11;
        }

        public String toString() {
            return "ChannelEntry(channel=" + this.f8548a + ", _receivedValue=" + this.f8549b + ")";
        }

        public /* synthetic */ C2379a(InterfaceC18221r interfaceC18221r, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(interfaceC18221r, (i11 & 2) != 0 ? false : z11);
        }
    }

    /* renamed from: androidx.paging.multicast.ChannelManager$b */
    public static abstract class AbstractC2380b {

        /* renamed from: androidx.paging.multicast.ChannelManager$b$a */
        public static final class a extends AbstractC2380b {

            /* renamed from: a */
            public final InterfaceC18221r f8550a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC18221r channel) {
                super(null);
                Intrinsics.checkNotNullParameter(channel, "channel");
                this.f8550a = channel;
            }

            /* renamed from: a */
            public final InterfaceC18221r m11254a() {
                return this.f8550a;
            }
        }

        /* renamed from: androidx.paging.multicast.ChannelManager$b$b */
        public static abstract class b extends AbstractC2380b {

            /* renamed from: androidx.paging.multicast.ChannelManager$b$b$a */
            public static final class a extends b {

                /* renamed from: a */
                public final Throwable f8551a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(Throwable error) {
                    super(null);
                    Intrinsics.checkNotNullParameter(error, "error");
                    this.f8551a = error;
                }

                /* renamed from: a */
                public final Throwable m11255a() {
                    return this.f8551a;
                }
            }

            /* renamed from: androidx.paging.multicast.ChannelManager$b$b$b, reason: collision with other inner class name */
            public static final class C23504b extends b {

                /* renamed from: a */
                public final SharedFlowProducer f8552a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C23504b(SharedFlowProducer producer) {
                    super(null);
                    Intrinsics.checkNotNullParameter(producer, "producer");
                    this.f8552a = producer;
                }

                /* renamed from: a */
                public final SharedFlowProducer m11256a() {
                    return this.f8552a;
                }
            }

            /* renamed from: androidx.paging.multicast.ChannelManager$b$b$c */
            public static final class c extends b {

                /* renamed from: a */
                public final Object f8553a;

                /* renamed from: b */
                public final InterfaceC18514w f8554b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(Object obj, InterfaceC18514w delivered) {
                    super(null);
                    Intrinsics.checkNotNullParameter(delivered, "delivered");
                    this.f8553a = obj;
                    this.f8554b = delivered;
                }

                /* renamed from: a */
                public final InterfaceC18514w m11257a() {
                    return this.f8554b;
                }

                /* renamed from: b */
                public final Object m11258b() {
                    return this.f8553a;
                }
            }

            public b() {
                super(null);
            }

            public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* renamed from: androidx.paging.multicast.ChannelManager$b$c */
        public static final class c extends AbstractC2380b {

            /* renamed from: a */
            public final InterfaceC18221r f8555a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(InterfaceC18221r channel) {
                super(null);
                Intrinsics.checkNotNullParameter(channel, "channel");
                this.f8555a = channel;
            }

            /* renamed from: a */
            public final InterfaceC18221r m11259a() {
                return this.f8555a;
            }
        }

        public AbstractC2380b() {
        }

        public /* synthetic */ AbstractC2380b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public ChannelManager(InterfaceC18448n0 scope, int i11, boolean z11, Function2 onEach, boolean z12, InterfaceC18294d upstream) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(onEach, "onEach");
        Intrinsics.checkNotNullParameter(upstream, "upstream");
        this.f8536b = scope;
        this.f8537c = i11;
        this.f8538d = z11;
        this.f8539e = onEach;
        this.f8540f = z12;
        this.f8541g = upstream;
        this.f8535a = new Actor();
    }

    /* renamed from: g */
    public final Object m11234g(InterfaceC18221r interfaceC18221r, Continuation continuation) {
        Object objM11279g = this.f8535a.m11279g(new AbstractC2380b.a(interfaceC18221r), continuation);
        return objM11279g == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM11279g : Unit.INSTANCE;
    }

    /* renamed from: h */
    public final Object m11235h(Continuation continuation) {
        Object objM11277c = this.f8535a.m11277c(continuation);
        return objM11277c == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM11277c : Unit.INSTANCE;
    }

    /* renamed from: i */
    public final Object m11236i(InterfaceC18221r interfaceC18221r, Continuation continuation) {
        Object objM11279g = this.f8535a.m11279g(new AbstractC2380b.c(interfaceC18221r), continuation);
        return objM11279g == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM11279g : Unit.INSTANCE;
    }
}
