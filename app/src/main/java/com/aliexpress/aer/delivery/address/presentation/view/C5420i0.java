package com.aliexpress.aer.delivery.address.presentation.view;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.C1496a;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.transition.AbstractC2835e;
import com.aliexpress.aer.delivery.address.presentation.p075vm.MapDeliveryAddressAnalytics;
import com.aliexpress.aer.delivery.address.presentation.p075vm.state.C5466b;
import com.aliexpress.aer.delivery.address.presentation.p075vm.state.C5469e;
import com.aliexpress.aer.delivery.address.presentation.p075vm.state.FieldErrorType;
import com.aliexpress.aer.delivery.address.presentation.p075vm.state.InterfaceC5465a;
import com.aliexpress.aer.delivery.address.presentation.p075vm.state.InterfaceC5467c;
import com.aliexpress.aer.delivery.address.presentation.p075vm.state.InterfaceC5470f;
import com.aliexpress.aer.delivery.address.presentation.p075vm.state.InterfaceC5472h;
import com.aliexpress.aer.delivery.address.util.AbstractC5480a;
import com.aliexpress.aer.delivery.address.util.AbstractC5481b;
import com.aliexpress.aer.delivery.address.widget.LimePseudoInput;
import com.aliexpress.service.utils.AbstractC8190i;
import com.yandex.mapkit.Animation;
import com.yandex.mapkit.geometry.Point;
import com.yandex.mapkit.map.CameraPosition;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p017aj.C0246g;
import p624ti.AbstractC21876c;
import p624ti.AbstractC21879f;
import vi.C22511a;

/* renamed from: com.aliexpress.aer.delivery.address.presentation.view.i0 */
/* loaded from: classes4.dex */
public final class C5420i0 {

    /* renamed from: j */
    public static final a f18633j = new a(null);

    /* renamed from: k */
    public static final Animation f18634k = new Animation(Animation.Type.LINEAR, 1.0f);

    /* renamed from: l */
    public static final Animation f18635l = new Animation(Animation.Type.SMOOTH, 0.4f);

    /* renamed from: a */
    public final Fragment f18636a;

    /* renamed from: b */
    public final C22511a f18637b;

    /* renamed from: c */
    public final MapDeliveryAddressAnalytics f18638c;

    /* renamed from: d */
    public final Function0 f18639d;

    /* renamed from: e */
    public final Function0 f18640e;

    /* renamed from: f */
    public final Function0 f18641f;

    /* renamed from: g */
    public final Function1 f18642g;

    /* renamed from: h */
    public final Function1 f18643h;

    /* renamed from: i */
    public final Function0 f18644i;

    /* renamed from: com.aliexpress.aer.delivery.address.presentation.view.i0$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: com.aliexpress.aer.delivery.address.presentation.view.i0$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f18645a;

        static {
            int[] iArr = new int[FieldErrorType.values().length];
            try {
                iArr[FieldErrorType.NO_PROVINCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FieldErrorType.NO_CITY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FieldErrorType.NO_HOUSE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FieldErrorType.NO_ZIP_CODE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f18645a = iArr;
        }
    }

    public C5420i0(Fragment fragment, C22511a binding, MapDeliveryAddressAnalytics analytics, Function0 onManualAddressEnteringClickListener, Function0 onSaveClick, Function0 onContinueClick, Function1 onShowFieldError, Function1 onShowDialog, Function0 onShowErrorState) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(onManualAddressEnteringClickListener, "onManualAddressEnteringClickListener");
        Intrinsics.checkNotNullParameter(onSaveClick, "onSaveClick");
        Intrinsics.checkNotNullParameter(onContinueClick, "onContinueClick");
        Intrinsics.checkNotNullParameter(onShowFieldError, "onShowFieldError");
        Intrinsics.checkNotNullParameter(onShowDialog, "onShowDialog");
        Intrinsics.checkNotNullParameter(onShowErrorState, "onShowErrorState");
        this.f18636a = fragment;
        this.f18637b = binding;
        this.f18638c = analytics;
        this.f18639d = onManualAddressEnteringClickListener;
        this.f18640e = onSaveClick;
        this.f18641f = onContinueClick;
        this.f18642g = onShowFieldError;
        this.f18643h = onShowDialog;
        this.f18644i = onShowErrorState;
    }

    /* renamed from: A */
    public static final C0246g m21900A(C5420i0 c5420i0) {
        return c5420i0.m21924n();
    }

    /* renamed from: B */
    public static final C0246g m21901B(C5420i0 c5420i0, String str) {
        return c5420i0.m21923l(str);
    }

    /* renamed from: D */
    public static final Unit m21902D(C5420i0 c5420i0, C1496a constraints) {
        Intrinsics.checkNotNullParameter(constraints, "$this$constraints");
        constraints.m6443h(c5420i0.f18637b.f66840c.getId(), 3);
        constraints.m6443h(c5420i0.f18637b.f66840c.getId(), 4);
        constraints.m6448m(c5420i0.f18637b.f66862y.getId(), 4, c5420i0.f18637b.f66840c.getId(), 3, 0);
        int id2 = c5420i0.f18637b.f66840c.getId();
        int id3 = c5420i0.f18637b.f66861x.getId();
        Resources resourcesM9520G2 = c5420i0.f18636a.m9520G2();
        Intrinsics.checkNotNullExpressionValue(resourcesM9520G2, "getResources(...)");
        constraints.m6448m(id2, 4, id3, 3, AbstractC5481b.m22101b(resourcesM9520G2, 8.0f));
        return Unit.INSTANCE;
    }

    /* renamed from: E */
    public static final Unit m21903E(C5420i0 c5420i0, C1496a constraints) {
        Intrinsics.checkNotNullParameter(constraints, "$this$constraints");
        constraints.m6443h(c5420i0.f18637b.f66841d.getId(), 3);
        constraints.m6443h(c5420i0.f18637b.f66841d.getId(), 4);
        constraints.m6448m(c5420i0.f18637b.f66862y.getId(), 4, c5420i0.f18637b.f66841d.getId(), 3, 0);
        int id2 = c5420i0.f18637b.f66841d.getId();
        int id3 = c5420i0.f18637b.f66861x.getId();
        Resources resourcesM9520G2 = c5420i0.f18636a.m9520G2();
        Intrinsics.checkNotNullExpressionValue(resourcesM9520G2, "getResources(...)");
        constraints.m6448m(id2, 4, id3, 3, AbstractC5481b.m22101b(resourcesM9520G2, 8.0f));
        return Unit.INSTANCE;
    }

    /* renamed from: F */
    public static final Unit m21904F(C5420i0 c5420i0, C1496a constraints) {
        Intrinsics.checkNotNullParameter(constraints, "$this$constraints");
        constraints.m6448m(c5420i0.f18637b.f66862y.getId(), 4, c5420i0.f18637b.f66839b.getId(), 3, 0);
        return Unit.INSTANCE;
    }

    /* renamed from: G */
    public static final void m21905G(C5420i0 c5420i0, View view) {
        c5420i0.f18640e.invoke();
    }

    /* renamed from: H */
    public static final void m21906H(C5420i0 c5420i0, View view) {
        c5420i0.f18641f.invoke();
    }

    /* renamed from: m */
    public static final Unit m21916m(C5420i0 c5420i0, C0246g it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c5420i0.f18639d.invoke();
        return Unit.INSTANCE;
    }

    /* renamed from: o */
    public static final Unit m21917o(C5420i0 c5420i0, C0246g it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c5420i0.f18638c.mo21942f();
        return Unit.INSTANCE;
    }

    /* renamed from: r */
    public static final C0246g m21918r(C5420i0 c5420i0, String str) {
        Fragment fragmentM9792q0 = c5420i0.f18636a.m9502A2().m9792q0(str);
        if (fragmentM9792q0 instanceof C0246g) {
            return (C0246g) fragmentM9792q0;
        }
        return null;
    }

    /* renamed from: C */
    public final void m21919C(InterfaceC5472h.a aVar) {
        FieldErrorType fieldErrorTypeM22074c;
        AbstractC2835e.m13361a(this.f18637b.f66860w);
        InterfaceC5467c interfaceC5467cM22085b = aVar.m22085b();
        if (interfaceC5467cM22085b instanceof InterfaceC5467c.c) {
            this.f18637b.f66840c.setVisibility(0);
            this.f18637b.f66841d.setVisibility(8);
            this.f18637b.f66839b.setVisibility(8);
            ConstraintLayout root = this.f18637b.f66860w;
            Intrinsics.checkNotNullExpressionValue(root, "root");
            AbstractC5481b.m22100a(root, new Function1() { // from class: com.aliexpress.aer.delivery.address.presentation.view.z
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C5420i0.m21902D(this.f18662a, (C1496a) obj);
                }
            });
        } else if (interfaceC5467cM22085b instanceof InterfaceC5467c.b) {
            this.f18637b.f66840c.setVisibility(8);
            this.f18637b.f66841d.setVisibility(0);
            this.f18637b.f66839b.setVisibility(8);
            ConstraintLayout root2 = this.f18637b.f66860w;
            Intrinsics.checkNotNullExpressionValue(root2, "root");
            AbstractC5481b.m22100a(root2, new Function1() { // from class: com.aliexpress.aer.delivery.address.presentation.view.a0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C5420i0.m21903E(this.f18616a, (C1496a) obj);
                }
            });
            this.f18644i.invoke();
        } else {
            if (!(interfaceC5467cM22085b instanceof InterfaceC5467c.a)) {
                throw new NoWhenBranchMatchedException();
            }
            this.f18637b.f66840c.setVisibility(8);
            this.f18637b.f66841d.setVisibility(8);
            this.f18637b.f66839b.setVisibility(0);
            ConstraintLayout root3 = this.f18637b.f66860w;
            Intrinsics.checkNotNullExpressionValue(root3, "root");
            AbstractC5481b.m22100a(root3, new Function1() { // from class: com.aliexpress.aer.delivery.address.presentation.view.b0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C5420i0.m21904F(this.f18618a, (C1496a) obj);
                }
            });
            boolean z11 = ((InterfaceC5467c.a) aVar.m22085b()).m22076b() != null;
            m21922k(z11, aVar.m22088e());
            this.f18637b.f66845h.setHint(z11 ? this.f18636a.m9539N2(AbstractC21879f.f65021c) : this.f18636a.m9539N2(AbstractC21879f.f65023e));
            this.f18637b.f66845h.setText(((InterfaceC5467c.a) aVar.m22085b()).m22075a());
            LimePseudoInput limePseudoInput = this.f18637b.f66845h;
            FieldErrorType fieldErrorTypeM22077c = ((InterfaceC5467c.a) aVar.m22085b()).m22077c();
            limePseudoInput.setError(fieldErrorTypeM22077c != null ? m21928t(fieldErrorTypeM22077c) : null);
            CharSequence error = this.f18637b.f66845h.getError();
            if (error != null && !StringsKt.isBlank(error)) {
                this.f18642g.invoke(MapDeliveryAddressAnalytics.AddressField.ADDRESS);
            }
            LimePseudoInput limePseudoInput2 = this.f18637b.f66847j;
            C5466b c5466bM22076b = ((InterfaceC5467c.a) aVar.m22085b()).m22076b();
            limePseudoInput2.setText(c5466bM22076b != null ? c5466bM22076b.m22073b() : null);
            LimePseudoInput limePseudoInput3 = this.f18637b.f66847j;
            C5466b c5466bM22076b2 = ((InterfaceC5467c.a) aVar.m22085b()).m22076b();
            limePseudoInput3.setError((c5466bM22076b2 == null || (fieldErrorTypeM22074c = c5466bM22076b2.m22074c()) == null) ? null : m21928t(fieldErrorTypeM22074c));
            CharSequence error2 = this.f18637b.f66847j.getError();
            if (error2 != null && !StringsKt.isBlank(error2)) {
                this.f18642g.invoke(MapDeliveryAddressAnalytics.AddressField.ZIP_CODE);
            }
            LimePseudoInput limePseudoInput4 = this.f18637b.f66846i;
            C5466b c5466bM22076b3 = ((InterfaceC5467c.a) aVar.m22085b()).m22076b();
            limePseudoInput4.setText(c5466bM22076b3 != null ? c5466bM22076b3.m22072a() : null);
        }
        this.f18637b.f66858u.setText(m21932x(aVar.m22084a()));
        InterfaceC5465a interfaceC5465aM22084a = aVar.m22084a();
        if (interfaceC5465aM22084a instanceof InterfaceC5465a.b) {
            this.f18637b.f66858u.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.delivery.address.presentation.view.c0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C5420i0.m21905G(this.f18620a, view);
                }
            });
        } else {
            if (!(interfaceC5465aM22084a instanceof InterfaceC5465a.a)) {
                throw new NoWhenBranchMatchedException();
            }
            this.f18637b.f66858u.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.delivery.address.presentation.view.d0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C5420i0.m21906H(this.f18622a, view);
                }
            });
        }
        this.f18637b.f66858u.setProgress(aVar.m22090g());
        if (aVar.m22090g()) {
            return;
        }
        this.f18637b.f66858u.setEnabled(aVar.m22089f());
    }

    /* renamed from: I */
    public final void m21920I(boolean z11) {
        this.f18637b.f66848k.setEnabled(z11);
        this.f18637b.f66849l.setEnabled(z11);
        this.f18637b.f66850m.setEnabled(z11);
    }

    /* renamed from: j */
    public final void m21921j(boolean z11) {
        LimePseudoInput btnIndex = this.f18637b.f66847j;
        Intrinsics.checkNotNullExpressionValue(btnIndex, "btnIndex");
        btnIndex.setVisibility(z11 ? 0 : 8);
        LimePseudoInput btnApartment = this.f18637b.f66846i;
        Intrinsics.checkNotNullExpressionValue(btnApartment, "btnApartment");
        btnApartment.setVisibility(z11 ? 0 : 8);
    }

    /* renamed from: k */
    public final void m21922k(boolean z11, boolean z12) {
        if (z11) {
            m21921j(true);
        } else {
            m21921j(false);
        }
        TextView showIntrDeliveryAddress = this.f18637b.f66861x;
        Intrinsics.checkNotNullExpressionValue(showIntrDeliveryAddress, "showIntrDeliveryAddress");
        showIntrDeliveryAddress.setVisibility(z12 ? 0 : 8);
    }

    /* renamed from: l */
    public final C0246g m21923l(String str) {
        C0246g.Companion companion = C0246g.INSTANCE;
        String strM9539N2 = this.f18636a.m9539N2(AbstractC21879f.f65034p);
        Intrinsics.checkNotNullExpressionValue(strM9539N2, "getString(...)");
        String strM9539N22 = this.f18636a.m9539N2(AbstractC21879f.f65033o);
        String strM9539N23 = this.f18636a.m9539N2(AbstractC21879f.f65029k);
        Intrinsics.checkNotNullExpressionValue(strM9539N23, "getString(...)");
        return C0246g.Companion.m793b(companion, strM9539N2, str, strM9539N22, null, strM9539N23, AbstractC21876c.f64971c, null, new Function1() { // from class: com.aliexpress.aer.delivery.address.presentation.view.g0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5420i0.m21916m(this.f18629a, (C0246g) obj);
            }
        }, null, 328, null);
    }

    /* renamed from: n */
    public final C0246g m21924n() {
        C0246g.Companion companion = C0246g.INSTANCE;
        String strM9539N2 = this.f18636a.m9539N2(AbstractC21879f.f65036r);
        Intrinsics.checkNotNullExpressionValue(strM9539N2, "getString(...)");
        String strM9539N22 = this.f18636a.m9539N2(AbstractC21879f.f65039u);
        String strM9539N23 = this.f18636a.m9539N2(AbstractC21879f.f65040v);
        Intrinsics.checkNotNullExpressionValue(strM9539N23, "getString(...)");
        return C0246g.Companion.m793b(companion, strM9539N2, strM9539N22, null, null, strM9539N23, 0, null, null, new Function1() { // from class: com.aliexpress.aer.delivery.address.presentation.view.h0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5420i0.m21917o(this.f18631a, (C0246g) obj);
            }
        }, 236, null);
    }

    /* renamed from: p */
    public final CameraPosition m21925p() {
        return new CameraPosition(new Point(AbstractC5480a.m22099b(this.f18637b.f66855r.getMapWindow().getMap().getCameraPosition().getTarget().getLatitude()), AbstractC5480a.m22099b(this.f18637b.f66855r.getMapWindow().getMap().getCameraPosition().getTarget().getLongitude())), this.f18637b.f66855r.getMapWindow().getMap().getCameraPosition().getZoom(), this.f18637b.f66855r.getMapWindow().getMap().getCameraPosition().getAzimuth(), this.f18637b.f66855r.getMapWindow().getMap().getCameraPosition().getTilt());
    }

    /* renamed from: q */
    public final void m21926q() {
        Iterator it = CollectionsKt.listOf((Object[]) new String[]{"DialogOutsideServiceAreaLocation", "DialogNoSpecificAddress"}).iterator();
        while (it.hasNext()) {
            C0246g c0246gM21918r = m21918r(this, (String) it.next());
            if (c0246gM21918r != null) {
                c0246gM21918r.mo9955P4();
            }
        }
    }

    /* renamed from: s */
    public final boolean m21927s(C5469e c5469e, CameraPosition cameraPosition) {
        return (Double.valueOf(c5469e.m22079a().getLatitude()).equals(Double.valueOf(cameraPosition.getTarget().getLatitude())) && Double.valueOf(c5469e.m22079a().getLongitude()).equals(Double.valueOf(cameraPosition.getTarget().getLongitude())) && Float.valueOf(c5469e.m22080b()).equals(Float.valueOf(cameraPosition.getZoom()))) ? false : true;
    }

    /* renamed from: t */
    public final String m21928t(FieldErrorType fieldErrorType) {
        int i11 = b.f18645a[fieldErrorType.ordinal()];
        if (i11 == 1) {
            String strM9539N2 = this.f18636a.m9539N2(AbstractC21879f.f65032n);
            Intrinsics.checkNotNullExpressionValue(strM9539N2, "getString(...)");
            return strM9539N2;
        }
        if (i11 == 2) {
            String strM9539N22 = this.f18636a.m9539N2(AbstractC21879f.f65032n);
            Intrinsics.checkNotNullExpressionValue(strM9539N22, "getString(...)");
            return strM9539N22;
        }
        if (i11 == 3) {
            String strM9539N23 = this.f18636a.m9539N2(AbstractC21879f.f65032n);
            Intrinsics.checkNotNullExpressionValue(strM9539N23, "getString(...)");
            return strM9539N23;
        }
        if (i11 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        String strM9539N24 = this.f18636a.m9539N2(AbstractC21879f.f65035q);
        Intrinsics.checkNotNullExpressionValue(strM9539N24, "getString(...)");
        return strM9539N24;
    }

    /* renamed from: u */
    public final void m21929u(C5469e c5469e, CameraPosition cameraPosition) {
        this.f18637b.f66855r.getMapWindow().getMap().move(new CameraPosition(AbstractC5422j0.m21936b(c5469e.m22079a()), c5469e.m22080b(), cameraPosition.getAzimuth(), cameraPosition.getTilt()), c5469e.m22081c() ? f18634k : f18635l, null);
    }

    /* renamed from: v */
    public final void m21930v(InterfaceC5472h.a state) {
        Intrinsics.checkNotNullParameter(state, "state");
        AbstractC8190i.m30863a("MapDeliveryAddressStateRenderer", "render", new Object[0]);
        m21933y(state.m22087d().m22092a());
        m21920I(state.m22087d().m22093b());
        m21919C(state);
        if (state.m22085b() instanceof InterfaceC5467c.a) {
            m21934z(state.m22086c(), ((InterfaceC5467c.a) state.m22085b()).m22075a());
        }
    }

    /* renamed from: w */
    public final void m21931w(String str, Function0 function0) {
        if (this.f18636a.m9502A2().m9792q0(str) == null) {
            ((C0246g) function0.invoke()).mo75d5(this.f18636a.m9502A2(), str);
        }
    }

    /* renamed from: x */
    public final String m21932x(InterfaceC5465a interfaceC5465a) {
        String strM9539N2;
        if (interfaceC5465a instanceof InterfaceC5465a.b) {
            strM9539N2 = this.f18636a.m9539N2(AbstractC21879f.f65038t);
        } else {
            if (!(interfaceC5465a instanceof InterfaceC5465a.a)) {
                throw new NoWhenBranchMatchedException();
            }
            strM9539N2 = this.f18636a.m9539N2(AbstractC21879f.f65025g);
        }
        Intrinsics.checkNotNull(strM9539N2);
        return strM9539N2;
    }

    /* renamed from: y */
    public final void m21933y(C5469e c5469e) {
        if (c5469e != null) {
            CameraPosition cameraPositionM21925p = m21925p();
            if (m21927s(c5469e, cameraPositionM21925p)) {
                m21929u(c5469e, cameraPositionM21925p);
            }
        }
    }

    /* renamed from: z */
    public final void m21934z(InterfaceC5470f interfaceC5470f, final String str) {
        if (interfaceC5470f != null) {
            this.f18643h.invoke(interfaceC5470f);
        }
        if (interfaceC5470f instanceof InterfaceC5470f.b) {
            m21931w("DialogOutsideServiceAreaLocation", new Function0() { // from class: com.aliexpress.aer.delivery.address.presentation.view.e0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C5420i0.m21900A(this.f18624a);
                }
            });
        } else if (interfaceC5470f instanceof InterfaceC5470f.a) {
            m21931w("DialogNoSpecificAddress", new Function0() { // from class: com.aliexpress.aer.delivery.address.presentation.view.f0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C5420i0.m21901B(this.f18626a, str);
                }
            });
        } else {
            if (interfaceC5470f != null) {
                throw new NoWhenBranchMatchedException();
            }
            m21926q();
        }
    }
}
