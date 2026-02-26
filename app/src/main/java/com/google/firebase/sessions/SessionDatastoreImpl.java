package com.google.firebase.sessions;

import androidx.datastore.core.InterfaceC1757f;
import androidx.datastore.preferences.core.AbstractC1794c;
import androidx.datastore.preferences.core.AbstractC1796e;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.AbstractC18452o0;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.InterfaceC18294d;
import kotlinx.coroutines.flow.InterfaceC18297e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes5.dex */
public final class SessionDatastoreImpl implements InterfaceC12338w {

    /* renamed from: f */
    public static final C12277a f36886f = new C12277a(null);

    /* renamed from: b */
    public final CoroutineContext f36887b;

    /* renamed from: c */
    public final InterfaceC1757f f36888c;

    /* renamed from: d */
    public final AtomicReference f36889d;

    /* renamed from: e */
    public final InterfaceC18294d f36890e;

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {1, 8, 0})
    @DebugMetadata(m58028c = "com.google.firebase.sessions.SessionDatastoreImpl$1", m58029f = "SessionDatastore.kt", m58030i = {}, m58031l = {84}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.google.firebase.sessions.SessionDatastoreImpl$1 */
    public static final class C122761 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        int label;

        /* renamed from: com.google.firebase.sessions.SessionDatastoreImpl$1$a */
        public static final class a implements InterfaceC18297e {

            /* renamed from: a */
            public final /* synthetic */ SessionDatastoreImpl f36895a;

            public a(SessionDatastoreImpl sessionDatastoreImpl) {
                this.f36895a = sessionDatastoreImpl;
            }

            @Override // kotlinx.coroutines.flow.InterfaceC18297e
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C12317p c12317p, Continuation continuation) {
                this.f36895a.f36889d.set(c12317p);
                return Unit.INSTANCE;
            }
        }

        public C122761(Continuation<? super C122761> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return SessionDatastoreImpl.this.new C122761(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                InterfaceC18294d interfaceC18294d = SessionDatastoreImpl.this.f36890e;
                a aVar = new a(SessionDatastoreImpl.this);
                this.label = 1;
                if (interfaceC18294d.mo7947a(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull InterfaceC18448n0 interfaceC18448n0, @Nullable Continuation<? super Unit> continuation) {
            return ((C122761) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* renamed from: com.google.firebase.sessions.SessionDatastoreImpl$a */
    public static final class C12277a {
        public /* synthetic */ C12277a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C12277a() {
        }
    }

    /* renamed from: com.google.firebase.sessions.SessionDatastoreImpl$b */
    public static final class C12278b {

        /* renamed from: a */
        public static final C12278b f36896a = new C12278b();

        /* renamed from: b */
        public static final AbstractC1794c.a f36897b = AbstractC1796e.m8118g("session_id");

        /* renamed from: a */
        public final AbstractC1794c.a m44362a() {
            return f36897b;
        }
    }

    public SessionDatastoreImpl(CoroutineContext backgroundDispatcher, InterfaceC1757f dataStore) {
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.checkNotNullParameter(dataStore, "dataStore");
        this.f36887b = backgroundDispatcher;
        this.f36888c = dataStore;
        this.f36889d = new AtomicReference();
        final InterfaceC18294d interfaceC18294dM58821j = AbstractC18300f.m58821j(dataStore.getData(), new SessionDatastoreImpl$firebaseSessionDataFlow$1(null));
        this.f36890e = new InterfaceC18294d() { // from class: com.google.firebase.sessions.SessionDatastoreImpl$special$$inlined$map$1

            /* renamed from: com.google.firebase.sessions.SessionDatastoreImpl$special$$inlined$map$1$2 */
            public static final class C122752 implements InterfaceC18297e {

                /* renamed from: a */
                public final /* synthetic */ InterfaceC18297e f36893a;

                /* renamed from: b */
                public final /* synthetic */ SessionDatastoreImpl f36894b;

                @Metadata(m57992k = 3, m57993mv = {1, 8, 0}, m57995xi = 48)
                @DebugMetadata(m58028c = "com.google.firebase.sessions.SessionDatastoreImpl$special$$inlined$map$1$2", m58029f = "SessionDatastore.kt", m58030i = {}, m58031l = {223}, m58032m = "emit", m58033n = {}, m58034s = {})
                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,222:1\n*E\n"})
                /* renamed from: com.google.firebase.sessions.SessionDatastoreImpl$special$$inlined$map$1$2$1, reason: invalid class name */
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
                        return C122752.this.emit(null, this);
                    }
                }

                public C122752(InterfaceC18297e interfaceC18297e, SessionDatastoreImpl sessionDatastoreImpl) {
                    this.f36893a = interfaceC18297e;
                    this.f36894b = sessionDatastoreImpl;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.InterfaceC18297e
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.google.firebase.sessions.SessionDatastoreImpl$special$$inlined$map$1.C122752.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.google.firebase.sessions.SessionDatastoreImpl$special$$inlined$map$1$2$1 r0 = (com.google.firebase.sessions.SessionDatastoreImpl$special$$inlined$map$1.C122752.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.google.firebase.sessions.SessionDatastoreImpl$special$$inlined$map$1$2$1 r0 = new com.google.firebase.sessions.SessionDatastoreImpl$special$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.throwOnFailure(r6)
                        goto L47
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        kotlin.ResultKt.throwOnFailure(r6)
                        kotlinx.coroutines.flow.e r6 = r4.f36893a
                        androidx.datastore.preferences.core.c r5 = (androidx.datastore.preferences.core.AbstractC1794c) r5
                        com.google.firebase.sessions.SessionDatastoreImpl r2 = r4.f36894b
                        com.google.firebase.sessions.p r5 = com.google.firebase.sessions.SessionDatastoreImpl.m44357f(r2, r5)
                        r0.label = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L47
                        return r1
                    L47:
                        kotlin.Unit r5 = kotlin.Unit.INSTANCE
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.sessions.SessionDatastoreImpl$special$$inlined$map$1.C122752.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // kotlinx.coroutines.flow.InterfaceC18294d
            /* renamed from: a */
            public Object mo7947a(InterfaceC18297e interfaceC18297e, Continuation continuation) {
                Object objMo7947a = interfaceC18294dM58821j.mo7947a(new C122752(interfaceC18297e, this), continuation);
                return objMo7947a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo7947a : Unit.INSTANCE;
            }
        };
        AbstractC18431j.m59116d(AbstractC18452o0.m59180a(backgroundDispatcher), null, null, new C122761(null), 3, null);
    }

    @Override // com.google.firebase.sessions.InterfaceC12338w
    /* renamed from: a */
    public String mo44358a() {
        C12317p c12317p = (C12317p) this.f36889d.get();
        if (c12317p != null) {
            return c12317p.m44488a();
        }
        return null;
    }

    @Override // com.google.firebase.sessions.InterfaceC12338w
    /* renamed from: b */
    public void mo44359b(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        AbstractC18431j.m59116d(AbstractC18452o0.m59180a(this.f36887b), null, null, new SessionDatastoreImpl$updateSessionId$1(this, sessionId, null), 3, null);
    }

    /* renamed from: g */
    public final C12317p m44360g(AbstractC1794c abstractC1794c) {
        return new C12317p((String) abstractC1794c.mo8091b(C12278b.f36896a.m44362a()));
    }
}
