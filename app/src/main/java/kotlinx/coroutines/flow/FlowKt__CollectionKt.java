package kotlinx.coroutines.flow;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public abstract /* synthetic */ class FlowKt__CollectionKt {

    /* renamed from: kotlinx.coroutines.flow.FlowKt__CollectionKt$a */
    public static final class C18240a implements InterfaceC18297e {

        /* renamed from: a */
        public final /* synthetic */ Collection f53407a;

        public C18240a(Collection collection) {
            this.f53407a = collection;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC18297e
        public final Object emit(Object obj, Continuation continuation) {
            this.f53407a.add(obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object m58649a(kotlinx.coroutines.flow.InterfaceC18294d r4, java.util.Collection r5, kotlin.coroutines.Continuation r6) {
        /*
            boolean r0 = r6 instanceof kotlinx.coroutines.flow.FlowKt__CollectionKt$toCollection$1
            if (r0 == 0) goto L13
            r0 = r6
            kotlinx.coroutines.flow.FlowKt__CollectionKt$toCollection$1 r0 = (kotlinx.coroutines.flow.FlowKt__CollectionKt$toCollection$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.FlowKt__CollectionKt$toCollection$1 r0 = new kotlinx.coroutines.flow.FlowKt__CollectionKt$toCollection$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.L$0
            java.util.Collection r4 = (java.util.Collection) r4
            kotlin.ResultKt.throwOnFailure(r6)
            return r4
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.flow.FlowKt__CollectionKt$a r6 = new kotlinx.coroutines.flow.FlowKt__CollectionKt$a
            r6.<init>(r5)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r4 = r4.mo7947a(r6, r0)
            if (r4 != r1) goto L48
            return r1
        L48:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__CollectionKt.m58649a(kotlinx.coroutines.flow.d, java.util.Collection, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: b */
    public static final Object m58650b(InterfaceC18294d interfaceC18294d, List list, Continuation continuation) {
        return AbstractC18300f.m58816g0(interfaceC18294d, list, continuation);
    }

    /* renamed from: c */
    public static /* synthetic */ Object m58651c(InterfaceC18294d interfaceC18294d, List list, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = new ArrayList();
        }
        return AbstractC18300f.m58818h0(interfaceC18294d, list, continuation);
    }
}
