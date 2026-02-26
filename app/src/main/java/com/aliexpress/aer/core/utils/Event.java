package com.aliexpress.aer.core.utils;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.AbstractC18311i1;
import kotlinx.coroutines.flow.InterfaceC18297e;
import kotlinx.coroutines.flow.InterfaceC18369w0;

/* loaded from: classes4.dex */
public abstract class Event {

    /* renamed from: a */
    public final InterfaceC18369w0 f18284a = AbstractC18311i1.m58842a(Integer.MIN_VALUE);

    public static final class NotifierFlowCollector implements InterfaceC18297e {

        /* renamed from: a */
        public final int f18285a;

        /* renamed from: b */
        public final Function0 f18286b;

        public NotifierFlowCollector(int i11, Function0 listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.f18285a = i11;
            this.f18286b = listener;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object m21513d(int r5, kotlin.coroutines.Continuation r6) {
            /*
                r4 = this;
                boolean r0 = r6 instanceof com.aliexpress.aer.core.utils.Event$NotifierFlowCollector$emit$1
                if (r0 == 0) goto L13
                r0 = r6
                com.aliexpress.aer.core.utils.Event$NotifierFlowCollector$emit$1 r0 = (com.aliexpress.aer.core.utils.Event$NotifierFlowCollector$emit$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.aliexpress.aer.core.utils.Event$NotifierFlowCollector$emit$1 r0 = new com.aliexpress.aer.core.utils.Event$NotifierFlowCollector$emit$1
                r0.<init>(r4, r6)
            L18:
                java.lang.Object r6 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L33
                if (r2 != r3) goto L2b
                kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L29
                goto L52
            L29:
                r5 = move-exception
                goto L59
            L2b:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L33:
                kotlin.ResultKt.throwOnFailure(r6)
                int r6 = r4.f18285a
                if (r5 != r6) goto L3d
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            L3d:
                kotlin.Result$Companion r5 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L29
                kotlinx.coroutines.c2 r5 = kotlinx.coroutines.C18527z0.m59438c()     // Catch: java.lang.Throwable -> L29
                com.aliexpress.aer.core.utils.Event$NotifierFlowCollector$emit$2$1 r6 = new com.aliexpress.aer.core.utils.Event$NotifierFlowCollector$emit$2$1     // Catch: java.lang.Throwable -> L29
                r2 = 0
                r6.<init>(r4, r2)     // Catch: java.lang.Throwable -> L29
                r0.label = r3     // Catch: java.lang.Throwable -> L29
                java.lang.Object r5 = kotlinx.coroutines.AbstractC18380h.m58946g(r5, r6, r0)     // Catch: java.lang.Throwable -> L29
                if (r5 != r1) goto L52
                return r1
            L52:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L29
                java.lang.Object r5 = kotlin.Result.m74317constructorimpl(r5)     // Catch: java.lang.Throwable -> L29
                goto L63
            L59:
                kotlin.Result$Companion r6 = kotlin.Result.INSTANCE
                java.lang.Object r5 = kotlin.ResultKt.createFailure(r5)
                java.lang.Object r5 = kotlin.Result.m74317constructorimpl(r5)
            L63:
                java.lang.Throwable r5 = kotlin.Result.m74320exceptionOrNullimpl(r5)
                if (r5 == 0) goto L8d
                java.lang.Class<com.aliexpress.aer.core.utils.Event$NotifierFlowCollector> r6 = com.aliexpress.aer.core.utils.Event.NotifierFlowCollector.class
                kotlin.reflect.KClass r6 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r6)
                java.lang.String r6 = r6.getSimpleName()
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "exception on notifying about "
                r0.append(r1)
                r0.append(r6)
                java.lang.String r6 = r0.toString()
                java.lang.String r0 = "Event"
                int r5 = android.util.Log.e(r0, r6, r5)
                kotlin.coroutines.jvm.internal.Boxing.boxInt(r5)
            L8d:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.utils.Event.NotifierFlowCollector.m21513d(int, kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Override // kotlinx.coroutines.flow.InterfaceC18297e
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return m21513d(((Number) obj).intValue(), continuation);
        }
    }

    /* renamed from: b */
    public final void m21510b() {
        InterfaceC18369w0 interfaceC18369w0 = this.f18284a;
        interfaceC18369w0.setValue(Integer.valueOf(((Number) interfaceC18369w0.getValue()).intValue() + 1));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m21511c(kotlin.jvm.functions.Function0 r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.aliexpress.aer.core.utils.Event$subscribeInternal$1
            if (r0 == 0) goto L13
            r0 = r7
            com.aliexpress.aer.core.utils.Event$subscribeInternal$1 r0 = (com.aliexpress.aer.core.utils.Event$subscribeInternal$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.core.utils.Event$subscribeInternal$1 r0 = new com.aliexpress.aer.core.utils.Event$subscribeInternal$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L2d:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L50
        L31:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.flow.w0 r7 = r5.f18284a
            java.lang.Object r7 = r7.getValue()
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            kotlinx.coroutines.flow.w0 r2 = r5.f18284a
            com.aliexpress.aer.core.utils.Event$NotifierFlowCollector r4 = new com.aliexpress.aer.core.utils.Event$NotifierFlowCollector
            r4.<init>(r7, r6)
            r0.label = r3
            java.lang.Object r6 = r2.mo7947a(r4, r0)
            if (r6 != r1) goto L50
            return r1
        L50:
            kotlin.KotlinNothingValueException r6 = new kotlin.KotlinNothingValueException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.utils.Event.m21511c(kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
