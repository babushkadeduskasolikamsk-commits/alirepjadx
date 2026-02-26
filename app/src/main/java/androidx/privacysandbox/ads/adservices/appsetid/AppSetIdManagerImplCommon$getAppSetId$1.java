package androidx.privacysandbox.ads.adservices.appsetid;

import io.appmetrica.analytics.impl.C16177c9;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {1, 8, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "androidx.privacysandbox.ads.adservices.appsetid.AppSetIdManagerImplCommon", m58029f = "AppSetIdManagerImplCommon.kt", m58030i = {}, m58031l = {C16177c9.f47436M}, m58032m = "getAppSetId$suspendImpl", m58033n = {}, m58034s = {})
/* loaded from: classes3.dex */
public final class AppSetIdManagerImplCommon$getAppSetId$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AppSetIdManagerImplCommon this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppSetIdManagerImplCommon$getAppSetId$1(AppSetIdManagerImplCommon appSetIdManagerImplCommon, Continuation<? super AppSetIdManagerImplCommon$getAppSetId$1> continuation) {
        super(continuation);
        this.this$0 = appSetIdManagerImplCommon;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return AppSetIdManagerImplCommon.m11495d(this.this$0, this);
    }
}
