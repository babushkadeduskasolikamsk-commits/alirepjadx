package ru.aliexpress.mixer.experimental.components.fusion;

import android.app.Activity;
import com.fusion.FusionContext;
import com.fusion.InterfaceC8789k;
import com.fusion.engine.AbstractC8638f;
import com.fusion.engine.FusionView;
import com.fusion.engine.utils.AbstractC8676t;
import com.fusion.external.InterfaceC8678b;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.nodes.standard.LazyListNode;
import com.fusion.parser.atom.standard.LazyListNodeFactory;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import java.util.LinkedHashSet;
import java.util.Set;
import je0.AbstractC17495a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import ru.aliexpress.mixer.experimental.InterfaceC20933k;

/* loaded from: classes3.dex */
public final class InlineMixerControllerImpl implements InterfaceC8678b {

    /* renamed from: a */
    public final FusionMixerViewModel f62013a;

    /* renamed from: b */
    public final FusionContext f62014b;

    /* renamed from: c */
    public final Set f62015c;

    /* renamed from: ru.aliexpress.mixer.experimental.components.fusion.InlineMixerControllerImpl$a */
    /* loaded from: classes6.dex */
    public static final class C20910a implements InterfaceC8789k {

        /* renamed from: a */
        public FusionView f62016a;

        /* renamed from: b */
        public Activity f62017b;

        /* renamed from: d */
        public final /* synthetic */ FusionContext f62019d;

        public C20910a(FusionContext fusionContext) {
            this.f62019d = fusionContext;
        }

        @Override // com.fusion.InterfaceC8789k
        /* renamed from: a */
        public void mo33006a() {
            FusionView fusionViewM32741b = AbstractC8638f.m32741b(InlineMixerControllerImpl.this.f62014b);
            this.f62016a = fusionViewM32741b;
            Activity activityM32853d = AbstractC8676t.m32853d(fusionViewM32741b);
            this.f62017b = activityM32853d;
            this.f62019d.mo32413d(Reflection.getOrCreateKotlinClass(Activity.class), activityM32853d);
            AbstractC8638f.m32740a(this.f62019d, fusionViewM32741b);
            this.f62019d.m32408N(fusionViewM32741b);
        }

        @Override // com.fusion.InterfaceC8789k
        /* renamed from: b */
        public void mo33007b() {
            FusionView fusionView = this.f62016a;
            if (fusionView != null) {
                FusionContext fusionContext = this.f62019d;
                fusionContext.m32409O(fusionView);
                AbstractC8638f.m32742c(fusionContext, fusionView);
                this.f62016a = null;
            }
            Activity activity = this.f62017b;
            if (activity != null) {
                this.f62019d.mo32419k(Reflection.getOrCreateKotlinClass(Activity.class), activity);
                this.f62017b = null;
            }
        }
    }

    public InlineMixerControllerImpl(FusionMixerViewModel viewModel, FusionContext context) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f62013a = viewModel;
        this.f62014b = context;
        this.f62015c = new LinkedHashSet();
    }

    @Override // com.fusion.external.InterfaceC8678b
    /* renamed from: a */
    public LazyListNode mo32859a(String childId) {
        Intrinsics.checkNotNullParameter(childId, "childId");
        FusionContext fusionContextM57194a = AbstractC17495a.m57194a(this.f62013a, new InterfaceC20933k.b(childId));
        if (fusionContextM57194a == null) {
            return null;
        }
        ViewNodeFactory viewNodeFactoryM32402H = fusionContextM57194a.m32402H();
        LazyListNodeFactory lazyListNodeFactory = viewNodeFactoryM32402H instanceof LazyListNodeFactory ? (LazyListNodeFactory) viewNodeFactoryM32402H : null;
        AbstractC8853p abstractC8853pM33470t = lazyListNodeFactory != null ? lazyListNodeFactory.m33470t(fusionContextM57194a, null) : null;
        if (abstractC8853pM33470t instanceof LazyListNode) {
            return (LazyListNode) abstractC8853pM33470t;
        }
        return null;
    }

    @Override // com.fusion.external.InterfaceC8678b
    /* renamed from: b */
    public void mo32860b(String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        FusionContext fusionContextM57194a = AbstractC17495a.m57194a(this.f62013a, new InterfaceC20933k.b(id2));
        if (fusionContextM57194a == null) {
            return;
        }
        if (!this.f62015c.contains(id2)) {
            m66981d(fusionContextM57194a);
            this.f62015c.add(id2);
        }
        ViewNodeFactory viewNodeFactoryM32402H = fusionContextM57194a.m32402H();
        if (viewNodeFactoryM32402H instanceof LazyListNodeFactory) {
            ((LazyListNodeFactory) viewNodeFactoryM32402H).m33452b(fusionContextM57194a);
        }
    }

    /* renamed from: d */
    public final void m66981d(FusionContext fusionContext) {
        fusionContext.m32405K(new Function0<Unit>() { // from class: ru.aliexpress.mixer.experimental.components.fusion.InlineMixerControllerImpl$initializeController$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.this$0.f62014b.m32432y().invoke();
            }
        });
        this.f62014b.m32429v(new C20910a(fusionContext));
    }
}
