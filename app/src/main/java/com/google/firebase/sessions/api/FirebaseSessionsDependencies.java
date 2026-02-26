package com.google.firebase.sessions.api;

import com.google.firebase.sessions.api.SessionSubscriber;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.InterfaceC18492a;
import kotlinx.coroutines.sync.MutexKt;
import p315j$.util.DesugarCollections;
import p315j$.util.Objects;

/* loaded from: classes5.dex */
public final class FirebaseSessionsDependencies {

    /* renamed from: a */
    public static final FirebaseSessionsDependencies f36928a = new FirebaseSessionsDependencies();

    /* renamed from: b */
    public static final Map f36929b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    /* renamed from: com.google.firebase.sessions.api.FirebaseSessionsDependencies$a */
    public static final class C12288a {

        /* renamed from: a */
        public final InterfaceC18492a f36930a;

        /* renamed from: b */
        public SessionSubscriber f36931b;

        public C12288a(InterfaceC18492a mutex, SessionSubscriber sessionSubscriber) {
            Intrinsics.checkNotNullParameter(mutex, "mutex");
            this.f36930a = mutex;
            this.f36931b = sessionSubscriber;
        }

        /* renamed from: a */
        public final InterfaceC18492a m44413a() {
            return this.f36930a;
        }

        /* renamed from: b */
        public final SessionSubscriber m44414b() {
            return this.f36931b;
        }

        /* renamed from: c */
        public final void m44415c(SessionSubscriber sessionSubscriber) {
            this.f36931b = sessionSubscriber;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C12288a)) {
                return false;
            }
            C12288a c12288a = (C12288a) obj;
            return Intrinsics.areEqual(this.f36930a, c12288a.f36930a) && Intrinsics.areEqual(this.f36931b, c12288a.f36931b);
        }

        public int hashCode() {
            int iHashCode = this.f36930a.hashCode() * 31;
            SessionSubscriber sessionSubscriber = this.f36931b;
            return iHashCode + (sessionSubscriber == null ? 0 : sessionSubscriber.hashCode());
        }

        public String toString() {
            return "Dependency(mutex=" + this.f36930a + ", subscriber=" + this.f36931b + ')';
        }

        public /* synthetic */ C12288a(InterfaceC18492a interfaceC18492a, SessionSubscriber sessionSubscriber, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(interfaceC18492a, (i11 & 2) != 0 ? null : sessionSubscriber);
        }
    }

    /* renamed from: a */
    public static final void m44408a(SessionSubscriber.Name subscriberName) {
        Intrinsics.checkNotNullParameter(subscriberName, "subscriberName");
        if (subscriberName == SessionSubscriber.Name.PERFORMANCE) {
            throw new IllegalArgumentException("Incompatible versions of Firebase Perf and Firebase Sessions.\nA safe combination would be:\n  firebase-sessions:1.1.0\n  firebase-crashlytics:18.5.0\n  firebase-perf:20.5.0\nFor more information contact Firebase Support.");
        }
        Map dependencies = f36929b;
        if (dependencies.containsKey(subscriberName)) {
            Objects.toString(subscriberName);
            return;
        }
        Intrinsics.checkNotNullExpressionValue(dependencies, "dependencies");
        dependencies.put(subscriberName, new C12288a(MutexKt.m59322a(true), null, 2, 0 == true ? 1 : 0));
        Objects.toString(subscriberName);
    }

    /* renamed from: e */
    public static final void m44409e(SessionSubscriber subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        SessionSubscriber.Name nameMo43247b = subscriber.mo43247b();
        C12288a c12288aM44410b = f36928a.m44410b(nameMo43247b);
        if (c12288aM44410b.m44414b() != null) {
            Objects.toString(nameMo43247b);
            return;
        }
        c12288aM44410b.m44415c(subscriber);
        Objects.toString(nameMo43247b);
        InterfaceC18492a.a.m59360c(c12288aM44410b.m44413a(), null, 1, null);
    }

    /* renamed from: b */
    public final C12288a m44410b(SessionSubscriber.Name name) {
        Map dependencies = f36929b;
        Intrinsics.checkNotNullExpressionValue(dependencies, "dependencies");
        Object obj = dependencies.get(name);
        if (obj != null) {
            Intrinsics.checkNotNullExpressionValue(obj, "dependencies.getOrElse(s…load time.\"\n      )\n    }");
            return (C12288a) obj;
        }
        throw new IllegalStateException("Cannot get dependency " + name + ". Dependencies should be added at class load time.");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x009f -> B:27:0x00a0). Please report as a decompilation issue!!! */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m44411c(kotlin.coroutines.Continuation r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof com.google.firebase.sessions.api.FirebaseSessionsDependencies$getRegisteredSubscribers$1
            if (r0 == 0) goto L13
            r0 = r11
            com.google.firebase.sessions.api.FirebaseSessionsDependencies$getRegisteredSubscribers$1 r0 = (com.google.firebase.sessions.api.FirebaseSessionsDependencies$getRegisteredSubscribers$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.google.firebase.sessions.api.FirebaseSessionsDependencies$getRegisteredSubscribers$1 r0 = new com.google.firebase.sessions.api.FirebaseSessionsDependencies$getRegisteredSubscribers$1
            r0.<init>(r10, r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L48
            if (r2 != r3) goto L40
            java.lang.Object r2 = r0.L$5
            java.lang.Object r5 = r0.L$4
            java.util.Map r5 = (java.util.Map) r5
            java.lang.Object r6 = r0.L$3
            kotlinx.coroutines.sync.a r6 = (kotlinx.coroutines.sync.InterfaceC18492a) r6
            java.lang.Object r7 = r0.L$2
            com.google.firebase.sessions.api.SessionSubscriber$Name r7 = (com.google.firebase.sessions.api.SessionSubscriber.Name) r7
            java.lang.Object r8 = r0.L$1
            java.util.Iterator r8 = (java.util.Iterator) r8
            java.lang.Object r9 = r0.L$0
            java.util.Map r9 = (java.util.Map) r9
            kotlin.ResultKt.throwOnFailure(r11)
            goto La0
        L40:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L48:
            kotlin.ResultKt.throwOnFailure(r11)
            java.util.Map r11 = com.google.firebase.sessions.api.FirebaseSessionsDependencies.f36929b
            java.lang.String r2 = "dependencies"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r2)
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            int r5 = r11.size()
            int r5 = kotlin.collections.MapsKt.mapCapacity(r5)
            r2.<init>(r5)
            java.util.Set r11 = r11.entrySet()
            java.util.Iterator r11 = r11.iterator()
            r8 = r11
            r5 = r2
        L69:
            boolean r11 = r8.hasNext()
            if (r11 == 0) goto Lb3
            java.lang.Object r11 = r8.next()
            java.util.Map$Entry r11 = (java.util.Map.Entry) r11
            java.lang.Object r2 = r11.getKey()
            java.lang.Object r6 = r11.getKey()
            r7 = r6
            com.google.firebase.sessions.api.SessionSubscriber$Name r7 = (com.google.firebase.sessions.api.SessionSubscriber.Name) r7
            java.lang.Object r11 = r11.getValue()
            com.google.firebase.sessions.api.FirebaseSessionsDependencies$a r11 = (com.google.firebase.sessions.api.FirebaseSessionsDependencies.C12288a) r11
            kotlinx.coroutines.sync.a r6 = r11.m44413a()
            r0.L$0 = r5
            r0.L$1 = r8
            r0.L$2 = r7
            r0.L$3 = r6
            r0.L$4 = r5
            r0.L$5 = r2
            r0.label = r3
            java.lang.Object r11 = r6.mo12825g(r4, r0)
            if (r11 != r1) goto L9f
            return r1
        L9f:
            r9 = r5
        La0:
            com.google.firebase.sessions.api.FirebaseSessionsDependencies r11 = com.google.firebase.sessions.api.FirebaseSessionsDependencies.f36928a     // Catch: java.lang.Throwable -> Lae
            com.google.firebase.sessions.api.SessionSubscriber r11 = r11.m44412d(r7)     // Catch: java.lang.Throwable -> Lae
            r6.mo12826h(r4)
            r5.put(r2, r11)
            r5 = r9
            goto L69
        Lae:
            r11 = move-exception
            r6.mo12826h(r4)
            throw r11
        Lb3:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.sessions.api.FirebaseSessionsDependencies.m44411c(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: d */
    public final SessionSubscriber m44412d(SessionSubscriber.Name subscriberName) {
        Intrinsics.checkNotNullParameter(subscriberName, "subscriberName");
        SessionSubscriber sessionSubscriberM44414b = m44410b(subscriberName).m44414b();
        if (sessionSubscriberM44414b != null) {
            return sessionSubscriberM44414b;
        }
        throw new IllegalStateException("Subscriber " + subscriberName + " has not been registered.");
    }
}
