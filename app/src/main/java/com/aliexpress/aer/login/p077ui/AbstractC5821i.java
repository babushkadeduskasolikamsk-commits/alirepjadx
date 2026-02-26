package com.aliexpress.aer.login.p077ui;

import androidx.fragment.app.FragmentActivity;
import com.aliexpress.aer.core.utils.summer.AbstractC5307e;
import com.aliexpress.aer.login.data.models.LoginFlow;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p301ik.AbstractC15412g;
import p301ik.C15407b;

/* renamed from: com.aliexpress.aer.login.ui.i */
/* loaded from: classes4.dex */
public abstract class AbstractC5821i extends AbstractC5307e implements InterfaceC6457p {

    /* renamed from: Q0 */
    public static final a f19901Q0 = new a(null);

    /* renamed from: N0 */
    public final LoginFlow f19902N0;

    /* renamed from: O0 */
    public final Lazy f19903O0;

    /* renamed from: P0 */
    public final Function1 f19904P0;

    /* renamed from: com.aliexpress.aer.login.ui.i$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public AbstractC5821i(int i11) {
        super(i11);
        this.f19902N0 = LoginFlow.Unknown.f19322b;
        this.f19903O0 = AbstractC15412g.m53514c(new Function0() { // from class: com.aliexpress.aer.login.ui.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbstractC5821i.m23424i5(this.f19899a);
            }
        });
        this.f19904P0 = new Function1() { // from class: com.aliexpress.aer.login.ui.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractC5821i.m23422g5(this.f19900a, (Function1) obj);
            }
        };
    }

    /* renamed from: g5 */
    public static final Unit m23422g5(AbstractC5821i abstractC5821i, Function1 command) {
        Intrinsics.checkNotNullParameter(command, "command");
        command.invoke(abstractC5821i.m23423h5());
        return Unit.INSTANCE;
    }

    /* renamed from: h5 */
    private final C15407b m23423h5() {
        return (C15407b) this.f19903O0.getValue();
    }

    /* renamed from: i5 */
    public static final FragmentActivity m23424i5(AbstractC5821i abstractC5821i) {
        FragmentActivity fragmentActivityM9613p4 = abstractC5821i.m9613p4();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p4, "requireActivity(...)");
        return fragmentActivityM9613p4;
    }

    @Override // com.aliexpress.aer.login.p077ui.InterfaceC6457p
    public Function1 getExecuteNavigation() {
        return this.f19904P0;
    }
}
