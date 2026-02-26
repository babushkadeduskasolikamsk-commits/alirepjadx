package com.aliexpress.aer.login.p077ui;

import androidx.fragment.app.FragmentActivity;
import com.aliexpress.aer.core.utils.summer.AbstractC5305c;
import com.aliexpress.aer.login.data.models.LoginFlow;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p301ik.AbstractC15412g;
import p301ik.C15407b;

/* renamed from: com.aliexpress.aer.login.ui.f */
/* loaded from: classes4.dex */
public abstract class AbstractC5818f extends AbstractC5305c implements InterfaceC6457p, InterfaceC6673s {

    /* renamed from: c1 */
    public final boolean f19893c1;

    /* renamed from: d1 */
    public final boolean f19894d1;

    /* renamed from: e1 */
    public LoginFlow f19895e1;

    /* renamed from: f1 */
    public final Lazy f19896f1;

    /* renamed from: g1 */
    public final Function1 f19897g1;

    /* renamed from: h1 */
    public final Function0 f19898h1;

    public AbstractC5818f(int i11) {
        super(i11);
        this.f19893c1 = true;
        this.f19894d1 = true;
        this.f19895e1 = LoginFlow.Unknown.f19322b;
        this.f19896f1 = AbstractC15412g.m53514c(new Function0() { // from class: com.aliexpress.aer.login.ui.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbstractC5818f.m23419P5(this.f19890a);
            }
        });
        this.f19897g1 = new Function1() { // from class: com.aliexpress.aer.login.ui.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractC5818f.m23417N5(this.f19891a, (Function1) obj);
            }
        };
        this.f19898h1 = new Function0() { // from class: com.aliexpress.aer.login.ui.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbstractC5818f.m23416M5(this.f19892a);
            }
        };
    }

    /* renamed from: M5 */
    public static final Unit m23416M5(AbstractC5818f abstractC5818f) {
        abstractC5818f.m69162l5();
        return Unit.INSTANCE;
    }

    /* renamed from: N5 */
    public static final Unit m23417N5(AbstractC5818f abstractC5818f, Function1 command) {
        Intrinsics.checkNotNullParameter(command, "command");
        command.invoke(abstractC5818f.m23418O5());
        return Unit.INSTANCE;
    }

    /* renamed from: O5 */
    private final C15407b m23418O5() {
        return (C15407b) this.f19896f1.getValue();
    }

    /* renamed from: P5 */
    public static final FragmentActivity m23419P5(AbstractC5818f abstractC5818f) {
        FragmentActivity fragmentActivityM9613p4 = abstractC5818f.m9613p4();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p4, "requireActivity(...)");
        return fragmentActivityM9613p4;
    }

    @Override // com.aliexpress.aer.login.p077ui.InterfaceC6673s
    /* renamed from: A0 */
    public Function0 mo23412A0() {
        return this.f19898h1;
    }

    @Override // com.aliexpress.aer.login.p077ui.InterfaceC6457p
    public Function1 getExecuteNavigation() {
        return this.f19897g1;
    }

    @Override // sj.AbstractC21559d
    /* renamed from: p5 */
    public boolean getOpenExpanded() {
        return this.f19894d1;
    }
}
