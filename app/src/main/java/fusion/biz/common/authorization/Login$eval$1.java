package fusion.biz.common.authorization;

import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class Login$eval$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    final /* synthetic */ FusionFunction.Args $args;
    final /* synthetic */ FusionScope $scope;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Login$eval$1(FusionScope fusionScope, FusionFunction.Args args) {
        super(1, Intrinsics.Kotlin.class, "setResult", "eval$setResult(Lcom/fusion/nodes/FusionScope;Lcom/fusion/functions/FusionFunction$Args;Z)V", 0);
        this.$scope = fusionScope;
        this.$args = args;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z11) {
        Login.m51122e(this.$scope, this.$args, z11);
    }
}
