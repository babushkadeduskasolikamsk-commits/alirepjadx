package ke0;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8561d;
import he0.C15111b;
import kotlin.jvm.internal.Intrinsics;
import ne0.AbstractC19437f;
import ne0.AbstractC19445n;
import ne0.AbstractC19447p;
import ne0.AbstractC19450s;
import ne0.C19444m;
import ne0.InterfaceC19446o;
import py.C20302a;
import ru.aliexpress.mixer.experimental.AbstractC20907b;
import ru.aliexpress.mixer.experimental.C20906a;
import ru.aliexpress.mixer.experimental.InterfaceC20930h;
import ru.aliexpress.mixer.experimental.InterfaceC20931i;
import ru.aliexpress.mixer.experimental.InterfaceC20933k;
import ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel;

/* renamed from: ke0.c */
/* loaded from: classes3.dex */
public final class C17758c implements InterfaceC20931i {

    /* renamed from: a */
    public final InterfaceC8561d f52649a;

    /* renamed from: b */
    public final NewMixerViewModel f52650b;

    /* renamed from: c */
    public C15111b f52651c;

    /* renamed from: d */
    public final C20302a f52652d;

    /* renamed from: e */
    public final C20906a f52653e;

    public C17758c(InterfaceC8561d contextFactory, NewMixerViewModel viewModel, C15111b widget, C20302a molecule) {
        Intrinsics.checkNotNullParameter(contextFactory, "contextFactory");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(molecule, "molecule");
        this.f52649a = contextFactory;
        this.f52650b = viewModel;
        this.f52651c = widget;
        this.f52652d = molecule;
        this.f52653e = new C20906a(widget);
    }

    @Override // ru.aliexpress.mixer.experimental.InterfaceC20931i
    /* renamed from: a */
    public InterfaceC20930h mo57793a(InterfaceC20933k.c key, C19444m templateContext, InterfaceC19446o widgetControllerProvider) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(templateContext, "templateContext");
        Intrinsics.checkNotNullParameter(widgetControllerProvider, "widgetControllerProvider");
        if (AbstractC17756a.m57786d(this.f52652d)) {
            return m57796d(templateContext, widgetControllerProvider);
        }
        return null;
    }

    @Override // ru.aliexpress.mixer.experimental.InterfaceC20931i
    /* renamed from: b */
    public void mo57794b(C15111b widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.f52651c = widget;
        this.f52653e.m66941a(widget);
    }

    @Override // ru.aliexpress.mixer.experimental.InterfaceC20931i
    /* renamed from: c */
    public InterfaceC20930h mo57795c(C19444m templateContext, InterfaceC19446o widgetControllerProvider) {
        Intrinsics.checkNotNullParameter(templateContext, "templateContext");
        Intrinsics.checkNotNullParameter(widgetControllerProvider, "widgetControllerProvider");
        if (AbstractC17756a.m57784b(this.f52652d)) {
            return m57796d(templateContext, widgetControllerProvider);
        }
        return null;
    }

    /* renamed from: d */
    public final C17757b m57796d(C19444m c19444m, InterfaceC19446o interfaceC19446o) {
        FusionContext fusionContextMo32461j = this.f52649a.mo32461j(this.f52652d);
        AbstractC19437f.m62343a(fusionContextMo32461j, this.f52650b.m67085A0());
        AbstractC19450s.m62387a(fusionContextMo32461j, this.f52650b);
        AbstractC19445n.m62368a(fusionContextMo32461j, c19444m);
        AbstractC20907b.m66952a(fusionContextMo32461j, this.f52653e);
        AbstractC19447p.m62372b(fusionContextMo32461j, interfaceC19446o);
        this.f52650b.m67116t0(fusionContextMo32461j);
        return new C17757b(this.f52652d, fusionContextMo32461j, this.f52653e);
    }
}
