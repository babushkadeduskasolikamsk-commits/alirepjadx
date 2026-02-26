package androidx.collection;

import com.alibaba.wireless.security.SecExceptionCode;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequenceScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010'\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00050\u0004H\u008a@"}, m57991d2 = {"<anonymous>", "", "K", "V", "Lkotlin/sequences/SequenceScope;", ""}, m57992k = 3, m57993mv = {1, 8, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "androidx.collection.MutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1", m58029f = "ScatterMap.kt", m58030i = {0, 0, 0, 0, 0, 0, 0}, m58031l = {SecExceptionCode.SEC_ERROR_SECURITYBODY_NO_DATA_FILE}, m58032m = "invokeSuspend", m58033n = {"$this$iterator", "m$iv", "lastIndex$iv", "i$iv", "slot$iv", "bitCount$iv", "j$iv"}, m58034s = {"L$0", "L$3", "I$0", "I$1", "J$0", "I$2", "I$3"})
@SourceDebugExtension({"SMAP\nScatterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1\n+ 2 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1980:1\n365#2,6:1981\n375#2,3:1988\n378#2,9:1992\n1956#3:1987\n1820#3:1991\n*S KotlinDebug\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1\n*L\n1410#1:1981,6\n1410#1:1988,3\n1410#1:1992,9\n1410#1:1987\n1410#1:1991\n*E\n"})
/* loaded from: classes3.dex */
final class MutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super Map.Entry<Object, Object>>, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ C1410x this$0;
    final /* synthetic */ AbstractC1409w this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1(C1410x c1410x, AbstractC1409w abstractC1409w, Continuation continuation) {
        super(2, continuation);
        this.this$0 = c1410x;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        MutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1 mutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1 = new MutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1(this.this$0, null, continuation);
        mutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1.L$0 = obj;
        return mutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0079  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0053 -> B:22:0x0077). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0055 -> B:14:0x0062). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006b -> B:17:0x006d). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r15) {
        /*
            r14 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r14.label
            r1 = 0
            r2 = 8
            r3 = 1
            if (r0 == 0) goto L34
            if (r0 != r3) goto L2c
            int r0 = r14.I$3
            int r4 = r14.I$2
            long r5 = r14.J$0
            int r7 = r14.I$1
            int r8 = r14.I$0
            java.lang.Object r9 = r14.L$3
            long[] r9 = (long[]) r9
            java.lang.Object r10 = r14.L$2
            androidx.collection.x r10 = (androidx.collection.C1410x) r10
            java.lang.Object r10 = r14.L$1
            android.support.v4.media.AbstractC0272a.m854a(r10)
            java.lang.Object r10 = r14.L$0
            kotlin.sequences.SequenceScope r10 = (kotlin.sequences.SequenceScope) r10
            kotlin.ResultKt.throwOnFailure(r15)
            goto L6d
        L2c:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L34:
            kotlin.ResultKt.throwOnFailure(r15)
            java.lang.Object r15 = r14.L$0
            kotlin.sequences.SequenceScope r15 = (kotlin.sequences.SequenceScope) r15
            androidx.collection.x r15 = r14.this$0
            long[] r15 = r15.f4792a
            int r0 = r15.length
            int r0 = r0 + (-2)
            if (r0 < 0) goto L7c
            r4 = 0
        L45:
            r5 = r15[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r11 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r11 == 0) goto L77
            int r7 = r4 - r0
            int r7 = ~r7
            int r7 = r7 >>> 31
            int r7 = 8 - r7
            r8 = r7
            r7 = r4
            r4 = r8
            r9 = r15
            r8 = r0
            r0 = 0
        L62:
            if (r0 >= r4) goto L72
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r15 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r15 < 0) goto L70
        L6d:
            long r5 = r5 >> r2
            int r0 = r0 + r3
            goto L62
        L70:
            r15 = 0
            throw r15
        L72:
            if (r4 != r2) goto L7c
            r4 = r7
            r0 = r8
            r15 = r9
        L77:
            if (r4 == r0) goto L7c
            int r4 = r4 + 1
            goto L45
        L7c:
            kotlin.Unit r15 = kotlin.Unit.INSTANCE
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.MutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull SequenceScope<? super Map.Entry<Object, Object>> sequenceScope, @Nullable Continuation<? super Unit> continuation) {
        return ((MutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
