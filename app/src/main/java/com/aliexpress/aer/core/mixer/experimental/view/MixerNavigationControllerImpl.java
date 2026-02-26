package com.aliexpress.aer.core.mixer.experimental.view;

import androidx.fragment.app.AbstractC2075o0;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.view.AbstractC0472t;
import androidx.view.AbstractC0474v;
import androidx.view.AbstractC2180w;
import androidx.view.OnBackPressedDispatcher;
import com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18512v1;
import kotlinx.coroutines.flow.AbstractC18290b1;
import kotlinx.coroutines.flow.InterfaceC18287a1;
import kotlinx.coroutines.flow.InterfaceC18367v0;
import p364kf.C17759a;
import p649uj.AbstractC22250b;

/* loaded from: classes.dex */
public final class MixerNavigationControllerImpl implements InterfaceC5091o0 {

    /* renamed from: h */
    public static final C4995b f17670h = new C4995b(null);

    /* renamed from: a */
    public final FragmentActivity f17671a;

    /* renamed from: b */
    public final Function0 f17672b;

    /* renamed from: c */
    public final Function1 f17673c;

    /* renamed from: d */
    public final Function0 f17674d;

    /* renamed from: e */
    public final Function0 f17675e;

    /* renamed from: f */
    public List f17676f;

    /* renamed from: g */
    public final InterfaceC18367v0 f17677g;

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.MixerNavigationControllerImpl$a */
    public static final class C4994a implements Function0 {

        /* renamed from: a */
        public static final C4994a f17678a = new C4994a();

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke() {
            return null;
        }
    }

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.MixerNavigationControllerImpl$b */
    public static final class C4995b {
        public /* synthetic */ C4995b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C4995b() {
        }
    }

    public MixerNavigationControllerImpl(FragmentActivity hostActivity, Function0 function0, Function1 function1, Function0 mixerEventsControllerProvider, Function0 containerId) {
        Intrinsics.checkNotNullParameter(hostActivity, "hostActivity");
        Intrinsics.checkNotNullParameter(mixerEventsControllerProvider, "mixerEventsControllerProvider");
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        this.f17671a = hostActivity;
        this.f17672b = function0;
        this.f17673c = function1;
        this.f17674d = mixerEventsControllerProvider;
        this.f17675e = containerId;
        m20766n();
        this.f17676f = CollectionsKt.emptyList();
        this.f17677g = AbstractC18290b1.m58764b(1, 0, null, 6, null);
    }

    /* renamed from: o */
    public static final Unit m20754o(MixerNavigationControllerImpl mixerNavigationControllerImpl, AbstractC0472t addCallback) {
        Intrinsics.checkNotNullParameter(addCallback, "$this$addCallback");
        mixerNavigationControllerImpl.mo20760f();
        return Unit.INSTANCE;
    }

    @Override // com.aliexpress.aer.core.mixer.experimental.view.InterfaceC5091o0
    /* renamed from: a */
    public void mo20755a(MixerArgs args) {
        AerMixerFragment aerMixerFragmentM20700b;
        Intrinsics.checkNotNullParameter(args, "args");
        Integer num = (Integer) this.f17675e.invoke();
        if (num != null) {
            int iIntValue = num.intValue();
            m20767p();
            m20768q(CollectionsKt.plus((Collection<? extends MixerArgs>) CollectionsKt.dropLast(this.f17676f, 1), args));
            Function1 function1 = this.f17673c;
            if (function1 == null || (aerMixerFragmentM20700b = (AerMixerFragment) function1.invoke(args)) == null) {
                aerMixerFragmentM20700b = AerMixerFragment.Companion.m20700b(AerMixerFragment.INSTANCE, args, false, false, 6, null);
            }
            AbstractC2075o0 abstractC2075o0M10024p = m20764l().m9794r().m10024p(iIntValue, aerMixerFragmentM20700b);
            Intrinsics.checkNotNullExpressionValue(abstractC2075o0M10024p, "replace(...)");
            AbstractC22250b.m70891a(abstractC2075o0M10024p).mo9919h();
        }
    }

    @Override // com.aliexpress.aer.core.mixer.experimental.view.InterfaceC5091o0
    /* renamed from: b */
    public InterfaceC18287a1 mo20756b() {
        return this.f17677g;
    }

    @Override // com.aliexpress.aer.core.mixer.experimental.view.InterfaceC5091o0
    /* renamed from: c */
    public void mo20757c(MixerArgs args) {
        Intrinsics.checkNotNullParameter(args, "args");
        m20768q(CollectionsKt.plus((Collection<? extends MixerArgs>) this.f17676f, args));
    }

    @Override // com.aliexpress.aer.core.mixer.experimental.view.InterfaceC5091o0
    /* renamed from: d */
    public void mo20758d(MixerArgs args) {
        MixerArgs mixerArgs;
        AerMixerFragment aerMixerFragmentM20700b;
        Intrinsics.checkNotNullParameter(args, "args");
        Integer num = (Integer) this.f17675e.invoke();
        if (num != null) {
            int iIntValue = num.intValue();
            mo20757c(args);
            Function1 function1 = this.f17673c;
            if (function1 == null || (aerMixerFragmentM20700b = (AerMixerFragment) function1.invoke(args)) == null) {
                mixerArgs = args;
                aerMixerFragmentM20700b = AerMixerFragment.Companion.m20700b(AerMixerFragment.INSTANCE, mixerArgs, false, false, 6, null);
            } else {
                mixerArgs = args;
            }
            AbstractC2075o0 abstractC2075o0M10024p = m20764l().m9794r().m10024p(iIntValue, aerMixerFragmentM20700b);
            Intrinsics.checkNotNullExpressionValue(abstractC2075o0M10024p, "replace(...)");
            AbstractC22250b.m70891a(abstractC2075o0M10024p).m10022g(AbstractC5084m0.m20905a(mixerArgs)).mo9919h();
        }
    }

    @Override // com.aliexpress.aer.core.mixer.experimental.view.InterfaceC5091o0
    /* renamed from: e */
    public List mo20759e() {
        List list = this.f17676f;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new C5020d0(AbstractC5084m0.m20905a((MixerArgs) it.next())));
        }
        return arrayList;
    }

    @Override // com.aliexpress.aer.core.mixer.experimental.view.InterfaceC5091o0
    /* renamed from: f */
    public void mo20760f() {
        if (this.f17676f.size() <= 1) {
            mo20761g();
            return;
        }
        m20767p();
        m20768q(CollectionsKt.dropLast(this.f17676f, 1));
        m20764l().m9772i1();
    }

    @Override // com.aliexpress.aer.core.mixer.experimental.view.InterfaceC5091o0
    /* renamed from: g */
    public void mo20761g() {
        m20767p();
        this.f17671a.finish();
    }

    @Override // com.aliexpress.aer.core.mixer.experimental.view.InterfaceC5091o0
    /* renamed from: h */
    public void mo20762h(String path, boolean z11) {
        Object objPrevious;
        Intrinsics.checkNotNullParameter(path, "path");
        List list = this.f17676f;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC5084m0.m20905a((MixerArgs) it.next()));
        }
        Iterable iterableWithIndex = CollectionsKt.withIndex(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : iterableWithIndex) {
            if (((IndexedValue) obj).getValue() != null) {
                arrayList2.add(obj);
            }
        }
        ListIterator listIterator = arrayList2.listIterator(arrayList2.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            IndexedValue indexedValue = (IndexedValue) objPrevious;
            if (Intrinsics.areEqual(indexedValue.getValue(), path) || (z11 && C5024f0.f17742a.m20846c(path, (String) indexedValue.getValue()))) {
                break;
            }
        }
        IndexedValue indexedValue2 = (IndexedValue) objPrevious;
        IndexedValue indexedValue3 = (IndexedValue) (indexedValue2 != null && indexedValue2.getIndex() == CollectionsKt.getLastIndex(this.f17676f) ? null : objPrevious);
        if (indexedValue3 != null) {
            int index = indexedValue3.getIndex();
            if (index == 0) {
                mo20763i();
                return;
            }
            String name = m20764l().m9814y0(index).getName();
            if (name == null) {
                return;
            }
            m20767p();
            m20768q(this.f17676f.subList(0, index + 1));
            m20764l().m9776k1(name, 1);
        }
    }

    @Override // com.aliexpress.aer.core.mixer.experimental.view.InterfaceC5091o0
    /* renamed from: i */
    public void mo20763i() {
        if (this.f17676f.size() <= 1) {
            return;
        }
        m20767p();
        m20768q(this.f17676f.subList(0, 1));
        m20764l().m9776k1(null, 1);
    }

    /* renamed from: l */
    public final FragmentManager m20764l() {
        FragmentManager fragmentManager;
        Function0 function0 = this.f17672b;
        if (function0 != null && (fragmentManager = (FragmentManager) function0.invoke()) != null) {
            return fragmentManager;
        }
        FragmentManager fragmentManagerM9661l1 = this.f17671a.m9661l1();
        Intrinsics.checkNotNullExpressionValue(fragmentManagerM9661l1, "getSupportFragmentManager(...)");
        return fragmentManagerM9661l1;
    }

    /* renamed from: m */
    public final InterfaceC18512v1 m20765m() {
        return AbstractC2180w.m10425a(this.f17671a).m10266c(new MixerNavigationControllerImpl$onBackstackUpdated$1(this, null));
    }

    /* renamed from: n */
    public final void m20766n() {
        if (C17759a.m57808F0()) {
            return;
        }
        OnBackPressedDispatcher onBackPressedDispatcherMo1132N0 = this.f17671a.mo1132N0();
        Intrinsics.checkNotNullExpressionValue(onBackPressedDispatcherMo1132N0, "<get-onBackPressedDispatcher>(...)");
        AbstractC0474v.m1274b(onBackPressedDispatcherMo1132N0, this.f17671a, false, new Function1() { // from class: com.aliexpress.aer.core.mixer.experimental.view.p0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MixerNavigationControllerImpl.m20754o(this.f17848a, (AbstractC0472t) obj);
            }
        }, 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m20767p() {
        /*
            r7 = this;
            kotlin.jvm.functions.Function0 r0 = r7.f17674d
            java.lang.Object r0 = r0.invoke()
            zd0.b r0 = (zd0.C23396b) r0
            if (r0 != 0) goto L3d
            kotlin.jvm.functions.Function0 r0 = r7.f17675e
            java.lang.Object r0 = r0.invoke()
            java.lang.Integer r0 = (java.lang.Integer) r0
            r1 = 0
            if (r0 == 0) goto L3c
            int r0 = r0.intValue()
            androidx.fragment.app.FragmentManager r2 = r7.m20764l()
            androidx.fragment.app.Fragment r0 = r2.m9789p0(r0)
            boolean r2 = r0 instanceof com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment
            if (r2 == 0) goto L28
            com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment r0 = (com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment) r0
            goto L29
        L28:
            r0 = r1
        L29:
            if (r0 == 0) goto L3c
            com.aliexpress.aer.core.mixer.experimental.view.NewAerMixerView r0 = r0.getMixerView()
            if (r0 == 0) goto L3c
            com.aliexpress.aer.core.mixer.experimental.presentation.NewAerMixerViewModel r0 = r0.getViewModel()
            if (r0 == 0) goto L3c
            zd0.b r0 = r0.m67121z0()
            goto L3d
        L3c:
            r0 = r1
        L3d:
            r1 = r0
            if (r1 == 0) goto L53
            va0.z r0 = new va0.z
            r0.<init>()
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            kotlinx.serialization.json.JsonObject r3 = r0.m71745a()
            r5 = 4
            r6 = 0
            java.lang.String r2 = "screenDidCloseMixerEvent"
            r4 = 0
            zd0.C23396b.m74045g(r1, r2, r3, r4, r5, r6)
        L53:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.mixer.experimental.view.MixerNavigationControllerImpl.m20767p():void");
    }

    /* renamed from: q */
    public final void m20768q(List list) {
        this.f17676f = list;
        m20765m();
    }

    public /* synthetic */ MixerNavigationControllerImpl(FragmentActivity fragmentActivity, Function0 function0, Function1 function1, Function0 function02, Function0 function03, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(fragmentActivity, (i11 & 2) != 0 ? null : function0, (i11 & 4) != 0 ? null : function1, (i11 & 8) != 0 ? C4994a.f17678a : function02, function03);
    }
}
