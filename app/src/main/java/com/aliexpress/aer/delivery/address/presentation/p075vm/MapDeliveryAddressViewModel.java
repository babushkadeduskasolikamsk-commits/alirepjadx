package com.aliexpress.aer.delivery.address.presentation.p075vm;

import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2167p0;
import com.aliexpress.aer.core.mixer.experimental.view.modules.C5086b;
import com.aliexpress.aer.delivery.address.domain.C5384d;
import com.aliexpress.aer.delivery.address.domain.C5388h;
import com.aliexpress.aer.delivery.address.domain.GetAddressByIdUseCase;
import com.aliexpress.aer.delivery.address.domain.GetAddressByLocationUseCase;
import com.aliexpress.aer.delivery.address.domain.GetCainiaoAddressUseCase;
import com.aliexpress.aer.delivery.address.domain.InterfaceC5382b;
import com.aliexpress.aer.delivery.address.domain.UpdateAddressUseCase;
import com.aliexpress.aer.delivery.address.domain.model.Address;
import com.aliexpress.aer.delivery.address.domain.model.AddressUpdateResult;
import com.aliexpress.aer.delivery.address.domain.model.GeoAddress;
import com.aliexpress.aer.delivery.address.domain.model.GeoPoint;
import com.aliexpress.aer.delivery.address.domain.model.IdAddress;
import com.aliexpress.aer.delivery.address.domain.model.InputAddress;
import com.aliexpress.aer.delivery.address.domain.model.Location;
import com.aliexpress.aer.delivery.address.domain.model.MoscowLocation;
import com.aliexpress.aer.delivery.address.presentation.model.LocationChangeReason;
import com.aliexpress.aer.delivery.address.presentation.model.NotificationStyle;
import com.aliexpress.aer.delivery.address.presentation.model.NotificationType;
import com.aliexpress.aer.delivery.address.presentation.p075vm.MapDeliveryAddressAnalytics;
import com.aliexpress.aer.delivery.address.presentation.p075vm.state.C5466b;
import com.aliexpress.aer.delivery.address.presentation.p075vm.state.C5479o;
import com.aliexpress.aer.delivery.address.presentation.p075vm.state.FieldErrorType;
import com.aliexpress.aer.delivery.address.presentation.p075vm.state.InterfaceC5467c;
import com.aliexpress.aer.delivery.address.presentation.p075vm.state.InterfaceC5468d;
import com.aliexpress.aer.delivery.address.presentation.p075vm.state.InterfaceC5470f;
import com.aliexpress.aer.delivery.address.presentation.p075vm.state.InterfaceC5472h;
import com.aliexpress.aer.delivery.address.presentation.p075vm.state.InterfaceC5475k;
import com.aliexpress.aer.delivery.address.presentation.p075vm.state.InterfaceC5476l;
import com.aliexpress.aer.delivery.address.presentation.p075vm.state.UiStateManager;
import com.aliexpress.aer.delivery.address.presentation.view.AbstractC5422j0;
import com.aliexpress.aer.delivery.address.util.AbstractC5480a;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.flow.AbstractC18290b1;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.AbstractC18311i1;
import kotlinx.coroutines.flow.InterfaceC18287a1;
import kotlinx.coroutines.flow.InterfaceC18308h1;
import kotlinx.coroutines.flow.InterfaceC18367v0;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import kw.C18798h;
import kw.InterfaceC18801k;
import org.android.agoo.common.AgooConstants;
import p340jr.C17534b;
import p746xi.InterfaceC23006a;
import p746xi.InterfaceC23008c;
import p782yi.InterfaceC23224a;
import p817zi.InterfaceC23418a;

/* loaded from: classes4.dex */
public final class MapDeliveryAddressViewModel extends AbstractC2165o0 {

    /* renamed from: J */
    public static final C5439a f18663J = new C5439a(null);

    /* renamed from: K */
    public static final MoscowLocation f18664K = new MoscowLocation();

    /* renamed from: A */
    public final InterfaceC18308h1 f18665A;

    /* renamed from: B */
    public final GetAddressByLocationUseCase f18666B;

    /* renamed from: C */
    public final UpdateAddressUseCase f18667C;

    /* renamed from: D */
    public final UiStateManager f18668D;

    /* renamed from: E */
    public final C5453k f18669E;

    /* renamed from: F */
    public final Function1 f18670F;

    /* renamed from: G */
    public Location f18671G;

    /* renamed from: H */
    public float f18672H;

    /* renamed from: I */
    public boolean f18673I;

    /* renamed from: d */
    public final InputAddress f18674d;

    /* renamed from: e */
    public final C5086b f18675e;

    /* renamed from: f */
    public final C5446d f18676f;

    /* renamed from: g */
    public final MapDeliveryAddressAnalytics f18677g;

    /* renamed from: h */
    public final C5444b f18678h;

    /* renamed from: i */
    public final InterfaceC23224a f18679i;

    /* renamed from: j */
    public final InterfaceC23418a f18680j;

    /* renamed from: k */
    public final InterfaceC23008c f18681k;

    /* renamed from: l */
    public final InterfaceC23006a f18682l;

    /* renamed from: m */
    public final InterfaceC5476l f18683m;

    /* renamed from: n */
    public final InterfaceC5475k f18684n;

    /* renamed from: o */
    public final InterfaceC18287a1 f18685o;

    /* renamed from: p */
    public final GetAddressByIdUseCase f18686p;

    /* renamed from: q */
    public final C5388h f18687q;

    /* renamed from: r */
    public final GetCainiaoAddressUseCase f18688r;

    /* renamed from: s */
    public final C17534b f18689s;

    /* renamed from: t */
    public final InterfaceC5382b f18690t;

    /* renamed from: u */
    public final InterfaceC18369w0 f18691u;

    /* renamed from: v */
    public final InterfaceC18308h1 f18692v;

    /* renamed from: w */
    public final InterfaceC18367v0 f18693w;

    /* renamed from: x */
    public final InterfaceC18287a1 f18694x;

    /* renamed from: y */
    public final InterfaceC18367v0 f18695y;

    /* renamed from: z */
    public final InterfaceC18287a1 f18696z;

    /* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.MapDeliveryAddressViewModel$a */
    public static final class C5439a {
        public /* synthetic */ C5439a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C5439a() {
        }
    }

    public MapDeliveryAddressViewModel(InputAddress initialAddress, C5086b broadcastCenter, C5446d navigator, MapDeliveryAddressAnalytics analytics, C5444b localAnalytics, InterfaceC23224a mapController, InterfaceC23418a screenState, InterfaceC23008c addressStateSupplier, InterfaceC23006a addressStateConsumer, InterfaceC5476l savingRequestStateConsumer, InterfaceC5475k getAddressByLocationResultSignalSupplier, InterfaceC18287a1 addressUpdateResult, C5454l saveButtonManagerFactory, C5479o uiStateManagerFactory, C5384d getAddressByLocationUseCaseFactory, UpdateAddressUseCase.C5380a addressUpdateUseCaseFactory, GetAddressByIdUseCase getAddressByIdUseCase, C5388h jvCountryManager, GetCainiaoAddressUseCase getCainiaoAddressUseCase, C17534b updateShipToUseCase, InterfaceC5382b createPartialAddressLightRepository) {
        Intrinsics.checkNotNullParameter(initialAddress, "initialAddress");
        Intrinsics.checkNotNullParameter(broadcastCenter, "broadcastCenter");
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(localAnalytics, "localAnalytics");
        Intrinsics.checkNotNullParameter(mapController, "mapController");
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        Intrinsics.checkNotNullParameter(addressStateSupplier, "addressStateSupplier");
        Intrinsics.checkNotNullParameter(addressStateConsumer, "addressStateConsumer");
        Intrinsics.checkNotNullParameter(savingRequestStateConsumer, "savingRequestStateConsumer");
        Intrinsics.checkNotNullParameter(getAddressByLocationResultSignalSupplier, "getAddressByLocationResultSignalSupplier");
        Intrinsics.checkNotNullParameter(addressUpdateResult, "addressUpdateResult");
        Intrinsics.checkNotNullParameter(saveButtonManagerFactory, "saveButtonManagerFactory");
        Intrinsics.checkNotNullParameter(uiStateManagerFactory, "uiStateManagerFactory");
        Intrinsics.checkNotNullParameter(getAddressByLocationUseCaseFactory, "getAddressByLocationUseCaseFactory");
        Intrinsics.checkNotNullParameter(addressUpdateUseCaseFactory, "addressUpdateUseCaseFactory");
        Intrinsics.checkNotNullParameter(getAddressByIdUseCase, "getAddressByIdUseCase");
        Intrinsics.checkNotNullParameter(jvCountryManager, "jvCountryManager");
        Intrinsics.checkNotNullParameter(getCainiaoAddressUseCase, "getCainiaoAddressUseCase");
        Intrinsics.checkNotNullParameter(updateShipToUseCase, "updateShipToUseCase");
        Intrinsics.checkNotNullParameter(createPartialAddressLightRepository, "createPartialAddressLightRepository");
        this.f18674d = initialAddress;
        this.f18675e = broadcastCenter;
        this.f18676f = navigator;
        this.f18677g = analytics;
        this.f18678h = localAnalytics;
        this.f18679i = mapController;
        this.f18680j = screenState;
        this.f18681k = addressStateSupplier;
        this.f18682l = addressStateConsumer;
        this.f18683m = savingRequestStateConsumer;
        this.f18684n = getAddressByLocationResultSignalSupplier;
        this.f18685o = addressUpdateResult;
        this.f18686p = getAddressByIdUseCase;
        this.f18687q = jvCountryManager;
        this.f18688r = getCainiaoAddressUseCase;
        this.f18689s = updateShipToUseCase;
        this.f18690t = createPartialAddressLightRepository;
        InterfaceC18369w0 interfaceC18369w0M58842a = AbstractC18311i1.m58842a(null);
        this.f18691u = interfaceC18369w0M58842a;
        this.f18692v = AbstractC18300f.m58811e(interfaceC18369w0M58842a);
        InterfaceC18367v0 interfaceC18367v0M58764b = AbstractC18290b1.m58764b(0, 0, null, 7, null);
        this.f18693w = interfaceC18367v0M58764b;
        this.f18694x = AbstractC18300f.m58809d(interfaceC18367v0M58764b);
        InterfaceC18367v0 interfaceC18367v0M58764b2 = AbstractC18290b1.m58764b(0, 0, null, 7, null);
        this.f18695y = interfaceC18367v0M58764b2;
        this.f18696z = AbstractC18300f.m58809d(interfaceC18367v0M58764b2);
        this.f18665A = navigator.m22035b();
        this.f18666B = getAddressByLocationUseCaseFactory.m21803a(AbstractC2167p0.m10401a(this));
        this.f18667C = addressUpdateUseCaseFactory.m21797a(AbstractC2167p0.m10401a(this));
        this.f18668D = uiStateManagerFactory.m22094a(AbstractC2167p0.m10401a(this));
        this.f18669E = saveButtonManagerFactory.m22040a(new Function0() { // from class: com.aliexpress.aer.delivery.address.presentation.vm.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MapDeliveryAddressViewModel.m21955X0(this.f18708a);
            }
        }, new Function0() { // from class: com.aliexpress.aer.delivery.address.presentation.vm.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MapDeliveryAddressViewModel.m21957Y0(this.f18709a);
            }
        });
        this.f18670F = new Function1() { // from class: com.aliexpress.aer.delivery.address.presentation.vm.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MapDeliveryAddressViewModel.m21947A0(this.f18710a, (Address) obj);
            }
        };
        this.f18671G = f18664K;
        m21993b1();
        if (initialAddress instanceof Address) {
            this.f18671G = ((Address) initialAddress).getGeoAddress().getLocation();
            m21988U0(((Address) initialAddress).getGeoAddress().getLocation());
        } else {
            if (!(initialAddress instanceof IdAddress)) {
                throw new NoWhenBranchMatchedException();
            }
            m21987T0(((IdAddress) initialAddress).getId());
        }
    }

    /* renamed from: A0 */
    public static final Unit m21947A0(MapDeliveryAddressViewModel mapDeliveryAddressViewModel, Address address) {
        Intrinsics.checkNotNullParameter(address, "address");
        mapDeliveryAddressViewModel.f18677g.mo21940d(address);
        return Unit.INSTANCE;
    }

    /* renamed from: X0 */
    public static final Unit m21955X0(MapDeliveryAddressViewModel mapDeliveryAddressViewModel) {
        mapDeliveryAddressViewModel.m22011w0();
        return Unit.INSTANCE;
    }

    /* renamed from: Y0 */
    public static final Unit m21957Y0(MapDeliveryAddressViewModel mapDeliveryAddressViewModel) {
        mapDeliveryAddressViewModel.m22010v0();
        return Unit.INSTANCE;
    }

    /* renamed from: c1 */
    public static final Unit m21962c1(MapDeliveryAddressViewModel mapDeliveryAddressViewModel, InterfaceC18801k interfaceC18801k) {
        Intrinsics.checkNotNull(interfaceC18801k, "null cannot be cast to non-null type com.fusion.data.FusionMap");
        mapDeliveryAddressViewModel.m22012x0(((C18798h) interfaceC18801k).m60488d());
        return Unit.INSTANCE;
    }

    /* renamed from: d1 */
    public static final Unit m21964d1(MapDeliveryAddressViewModel mapDeliveryAddressViewModel, InterfaceC18801k interfaceC18801k) {
        mapDeliveryAddressViewModel.f18676f.m22034a();
        return Unit.INSTANCE;
    }

    /* renamed from: B0 */
    public final void m21970B0() {
        this.f18680j.mo74130a(true);
    }

    /* renamed from: C0 */
    public final void m21971C0() {
        Address addressM21996j0 = m21996j0();
        this.f18677g.mo21941e();
        this.f18678h.m22027d(m21999m0(addressM21996j0.getGeoAddress()), m21998l0(), m21997k0());
        m22008t0();
    }

    /* renamed from: E0 */
    public final void m21972E0(double d11, double d12, float f11, LocationChangeReason reason, boolean z11) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.f18673I = !z11;
        this.f18666B.m21788e();
        this.f18672H = f11;
        this.f18671G = new GeoPoint(AbstractC5480a.m22099b(d11), AbstractC5480a.m22099b(d12));
        if (z11) {
            AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new MapDeliveryAddressViewModel$onLocationChange$1(this, null), 3, null);
        }
    }

    /* renamed from: F0 */
    public final void m21973F0(double d11, double d12) {
        this.f18677g.mo21944h(true);
        this.f18678h.m22031i(true);
        GeoPoint geoPoint = new GeoPoint(AbstractC5480a.m22099b(d11), AbstractC5480a.m22099b(d12));
        this.f18671G = geoPoint;
        m21988U0(geoPoint);
    }

    /* renamed from: G0 */
    public final void m21974G0() {
        this.f18677g.mo21944h(false);
        this.f18678h.m22031i(false);
    }

    /* renamed from: H0 */
    public final void m21975H0() {
        if (this.f18673I) {
            return;
        }
        this.f18679i.mo73576a(this.f18672H);
        if (this.f18681k.getState().getValue() instanceof InterfaceC5468d.c) {
            Object value = this.f18681k.getState().getValue();
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.aliexpress.aer.delivery.address.presentation.vm.state.AddressState.Presented");
            if (!m22007s0((InterfaceC5468d.c) value)) {
                return;
            }
        }
        m21988U0(this.f18671G);
    }

    /* renamed from: I0 */
    public final void m21976I0() {
        Object value = this.f18692v.getValue();
        InterfaceC5472h.a aVar = value instanceof InterfaceC5472h.a ? (InterfaceC5472h.a) value : null;
        InterfaceC5467c interfaceC5467cM22085b = aVar != null ? aVar.m22085b() : null;
        InterfaceC5467c.a aVar2 = interfaceC5467cM22085b instanceof InterfaceC5467c.a ? (InterfaceC5467c.a) interfaceC5467cM22085b : null;
        if (aVar2 != null) {
            this.f18678h.m22024a(MapDeliveryAddressAnalytics.AddressField.ADDRESS, aVar2.m22077c() != null);
        }
        this.f18677g.mo21939c(MapDeliveryAddressAnalytics.AddressField.ADDRESS, null);
        C5446d c5446d = this.f18676f;
        InputAddress inputAddress = this.f18674d;
        c5446d.m22036c(inputAddress instanceof IdAddress ? Long.valueOf(((IdAddress) inputAddress).getId()) : null, m21996j0());
    }

    /* renamed from: J0 */
    public final void m21977J0() {
        this.f18676f.m22038e();
    }

    /* renamed from: K0 */
    public final void m21978K0() {
        if (this.f18674d instanceof IdAddress) {
            Double dValueOf = Double.valueOf(this.f18671G.getLatitude());
            MoscowLocation moscowLocation = f18664K;
            if (dValueOf.equals(Double.valueOf(moscowLocation.getLatitude())) && Double.valueOf(this.f18671G.getLongitude()).equals(Double.valueOf(moscowLocation.getLongitude()))) {
                m21987T0(((IdAddress) this.f18674d).getId());
                return;
            }
        }
        m21988U0(this.f18671G);
    }

    /* renamed from: L0 */
    public final void m21979L0() {
        this.f18677g.mo21943g();
        InputAddress inputAddress = this.f18674d;
        if (inputAddress instanceof Address) {
            m21995f1(m21996j0());
        } else {
            if (!(inputAddress instanceof IdAddress)) {
                throw new NoWhenBranchMatchedException();
            }
            this.f18667C.m21796d(((IdAddress) inputAddress).getId(), m21996j0());
        }
    }

    /* renamed from: M0 */
    public final void m21980M0(InterfaceC5470f dialog) {
        String str;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Address addressM21996j0 = m21996j0();
        if (Intrinsics.areEqual(dialog, InterfaceC5470f.a.f18775a)) {
            str = "NoSpecificAddress";
        } else {
            if (!Intrinsics.areEqual(dialog, InterfaceC5470f.b.f18776a)) {
                throw new NoWhenBranchMatchedException();
            }
            str = "OutsideServiceArea";
        }
        this.f18678h.m22029g(m21999m0(addressM21996j0.getGeoAddress()), str);
    }

    /* renamed from: N0 */
    public final void m21981N0() {
        this.f18678h.m22029g(m21999m0(m21996j0().getGeoAddress()), "GeocodingError");
    }

    /* renamed from: O0 */
    public final void m21982O0(MapDeliveryAddressAnalytics.AddressField field) {
        Intrinsics.checkNotNullParameter(field, "field");
        this.f18678h.m22030h(m21999m0(m21996j0().getGeoAddress()), field);
    }

    @Override // androidx.view.AbstractC2165o0
    /* renamed from: P */
    public void mo9939P() {
        super.mo9939P();
        EventCenter.m30729a().m30733e(EventBean.build(EventType.build("GeoOnboardingStepScreenClosed", 0), MapsKt.mapOf(TuplesKt.m57998to("isFlowFinished", Boolean.TRUE))));
        this.f18675e.m20913d();
    }

    /* renamed from: P0 */
    public final void m21983P0() {
        this.f18676f.m22039f();
    }

    /* renamed from: Q0 */
    public final void m21984Q0() {
        Object value = this.f18692v.getValue();
        InterfaceC5472h.a aVar = value instanceof InterfaceC5472h.a ? (InterfaceC5472h.a) value : null;
        InterfaceC5467c interfaceC5467cM22085b = aVar != null ? aVar.m22085b() : null;
        InterfaceC5467c.a aVar2 = interfaceC5467cM22085b instanceof InterfaceC5467c.a ? (InterfaceC5467c.a) interfaceC5467cM22085b : null;
        if (aVar2 != null) {
            C5444b c5444b = this.f18678h;
            MapDeliveryAddressAnalytics.AddressField addressField = MapDeliveryAddressAnalytics.AddressField.ZIP_CODE;
            C5466b c5466bM22076b = aVar2.m22076b();
            c5444b.m22024a(addressField, (c5466bM22076b != null ? c5466bM22076b.m22074c() : null) != null);
        }
        this.f18677g.mo21939c(MapDeliveryAddressAnalytics.AddressField.ZIP_CODE, m21996j0().getGeoAddress().getZipCode());
        C5446d c5446d = this.f18676f;
        InputAddress inputAddress = this.f18674d;
        c5446d.m22036c(inputAddress instanceof IdAddress ? Long.valueOf(((IdAddress) inputAddress).getId()) : null, m21996j0());
    }

    /* renamed from: R0 */
    public final void m21985R0() {
        this.f18679i.zoomIn();
    }

    /* renamed from: S0 */
    public final void m21986S0() {
        this.f18679i.zoomOut();
    }

    /* renamed from: T0 */
    public final void m21987T0(long j11) {
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new MapDeliveryAddressViewModel$requestAddressFor$1(this, j11, null), 3, null);
    }

    /* renamed from: U0 */
    public final void m21988U0(Location location) {
        this.f18666B.m21789f(location);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* renamed from: V0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m21989V0(java.lang.String r22, com.aliexpress.aer.delivery.address.domain.model.Address r23, kotlin.coroutines.Continuation r24) {
        /*
            Method dump skipped, instructions count: 353
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.delivery.address.presentation.p075vm.MapDeliveryAddressViewModel.m21989V0(java.lang.String, com.aliexpress.aer.delivery.address.domain.model.Address, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* renamed from: W0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m21990W0(java.lang.String r20, com.aliexpress.aer.delivery.address.domain.model.Address r21, kotlin.coroutines.Continuation r22) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.delivery.address.presentation.p075vm.MapDeliveryAddressViewModel.m21990W0(java.lang.String, com.aliexpress.aer.delivery.address.domain.model.Address, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: Z0 */
    public final void m21991Z0() {
        this.f18677g.mo21937a();
    }

    /* renamed from: a1 */
    public final void m21992a1(NotificationStyle notificationStyle, NotificationType notificationType) {
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new MapDeliveryAddressViewModel$showToast$1(this, notificationStyle, notificationType, null), 3, null);
    }

    /* renamed from: b1 */
    public final void m21993b1() {
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new MapDeliveryAddressViewModel$subscribeToAddressUpdates$1(this, null), 3, null);
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new MapDeliveryAddressViewModel$subscribeToAddressUpdates$2(this, null), 3, null);
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new MapDeliveryAddressViewModel$subscribeToAddressUpdates$3(this, null), 3, null);
        C5086b c5086b = this.f18675e;
        c5086b.m20912b("Name:AddressSuggestSelected Id:1", new Function1() { // from class: com.aliexpress.aer.delivery.address.presentation.vm.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MapDeliveryAddressViewModel.m21962c1(this.f18711a, (InterfaceC18801k) obj);
            }
        });
        c5086b.m20912b("Name:InternationalShippingFlowFinished Id:1", new Function1() { // from class: com.aliexpress.aer.delivery.address.presentation.vm.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MapDeliveryAddressViewModel.m21964d1(this.f18712a, (InterfaceC18801k) obj);
            }
        });
    }

    /* renamed from: e1 */
    public final void m21994e1(boolean z11) {
        this.f18678h.m22028e(false, m21998l0(), Boolean.valueOf(z11));
    }

    /* renamed from: f1 */
    public final void m21995f1(Address address) {
        if (address.getGeoAddress().getCountry() == null) {
            m21992a1(NotificationStyle.ERROR, NotificationType.SavingError.INSTANCE);
            return;
        }
        String strM21806a = this.f18687q.m21806a(address.getGeoAddress().getCountry());
        if (strM21806a == null) {
            m21992a1(NotificationStyle.ERROR, NotificationType.SavingError.INSTANCE);
        } else {
            AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new MapDeliveryAddressViewModel$tryToSaveAddress$1(this, strM21806a, address, null), 3, null);
        }
    }

    /* renamed from: j0 */
    public final Address m21996j0() {
        InterfaceC5468d interfaceC5468d = (InterfaceC5468d) this.f18681k.getState().getValue();
        return interfaceC5468d instanceof InterfaceC5468d.c ? ((InterfaceC5468d.c) interfaceC5468d).m22078a() : new Address(new GeoAddress(null, null, null, null, null, null, null, null, null, this.f18671G, 511, null), null);
    }

    /* renamed from: k0 */
    public final Map m21997k0() {
        Object value = this.f18692v.getValue();
        InterfaceC5472h.a aVar = value instanceof InterfaceC5472h.a ? (InterfaceC5472h.a) value : null;
        InterfaceC5467c interfaceC5467cM22085b = aVar != null ? aVar.m22085b() : null;
        if (!(interfaceC5467cM22085b instanceof InterfaceC5467c.a)) {
            return Intrinsics.areEqual(interfaceC5467cM22085b, InterfaceC5467c.b.f18762a) ? MapsKt.mapOf(TuplesKt.m57998to(AgooConstants.MESSAGE_POPUP, "GeocodingError")) : MapsKt.emptyMap();
        }
        InterfaceC5467c.a aVar2 = (InterfaceC5467c.a) interfaceC5467cM22085b;
        Pair pairM57998to = TuplesKt.m57998to(MapDeliveryAddressAnalytics.AddressField.ADDRESS, aVar2.m22077c());
        MapDeliveryAddressAnalytics.AddressField addressField = MapDeliveryAddressAnalytics.AddressField.ZIP_CODE;
        C5466b c5466bM22076b = aVar2.m22076b();
        Map mapMapOf = MapsKt.mapOf(pairM57998to, TuplesKt.m57998to(addressField, c5466bM22076b != null ? c5466bM22076b.m22074c() : null));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapMapOf.entrySet()) {
            if (((FieldErrorType) entry.getValue()) != null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Set setKeySet = linkedHashMap.keySet();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setKeySet, 10)), 16));
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            Pair pairM57998to2 = TuplesKt.m57998to("error", ((MapDeliveryAddressAnalytics.AddressField) it.next()).getLocalName());
            linkedHashMap2.put(pairM57998to2.getFirst(), pairM57998to2.getSecond());
        }
        return linkedHashMap2;
    }

    /* renamed from: l0 */
    public final Map m21998l0() {
        C5466b c5466bM22076b;
        C5466b c5466bM22076b2;
        Object value = this.f18692v.getValue();
        InterfaceC5472h.a aVar = value instanceof InterfaceC5472h.a ? (InterfaceC5472h.a) value : null;
        InterfaceC5467c interfaceC5467cM22085b = aVar != null ? aVar.m22085b() : null;
        InterfaceC5467c.a aVar2 = interfaceC5467cM22085b instanceof InterfaceC5467c.a ? (InterfaceC5467c.a) interfaceC5467cM22085b : null;
        if (aVar2 == null) {
            return MapsKt.emptyMap();
        }
        InterfaceC5467c.a aVarM22054m = this.f18668D.m22054m();
        boolean z11 = !Intrinsics.areEqual(aVarM22054m != null ? aVarM22054m.m22075a() : null, aVar2.m22075a());
        String strM22073b = (aVarM22054m == null || (c5466bM22076b2 = aVarM22054m.m22076b()) == null) ? null : c5466bM22076b2.m22073b();
        C5466b c5466bM22076b3 = aVar2.m22076b();
        boolean z12 = !Intrinsics.areEqual(strM22073b, c5466bM22076b3 != null ? c5466bM22076b3.m22073b() : null);
        String strM22072a = (aVarM22054m == null || (c5466bM22076b = aVarM22054m.m22076b()) == null) ? null : c5466bM22076b.m22072a();
        return MapsKt.mapOf(TuplesKt.m57998to(MapDeliveryAddressAnalytics.AddressField.ADDRESS, Boolean.valueOf(z11)), TuplesKt.m57998to(MapDeliveryAddressAnalytics.AddressField.ZIP_CODE, Boolean.valueOf(z12)), TuplesKt.m57998to(MapDeliveryAddressAnalytics.AddressField.APARTMENT, Boolean.valueOf(!Intrinsics.areEqual(strM22072a, aVar2.m22076b() != null ? r0.m22072a() : null))));
    }

    /* renamed from: m0 */
    public final String m21999m0(GeoAddress geoAddress) {
        String country = geoAddress.getCountry();
        if (country != null) {
            return this.f18687q.m21806a(country);
        }
        return null;
    }

    /* renamed from: n0 */
    public final InterfaceC18308h1 m22000n0() {
        return this.f18665A;
    }

    /* renamed from: o */
    public final void m22001o() {
        this.f18678h.m22025b(m21998l0(), m21997k0());
        this.f18677g.mo21938b();
    }

    /* renamed from: o0 */
    public final InterfaceC18287a1 m22002o0() {
        return this.f18694x;
    }

    /* renamed from: p0 */
    public final InterfaceC18287a1 m22003p0() {
        return this.f18696z;
    }

    /* renamed from: q0 */
    public final void m22004q0(GetAddressByLocationUseCase.InterfaceC5378b interfaceC5378b) {
        if (!(interfaceC5378b instanceof GetAddressByLocationUseCase.InterfaceC5378b.a) || (((GetAddressByLocationUseCase.InterfaceC5378b.a) interfaceC5378b).m21790a() instanceof CancellationException)) {
            return;
        }
        m21992a1(NotificationStyle.DEFAULT, NotificationType.GeocodingError.INSTANCE);
    }

    /* renamed from: r0 */
    public final void m22005r0(AddressUpdateResult addressUpdateResult) {
        if (!(addressUpdateResult instanceof AddressUpdateResult.Success)) {
            if (!(addressUpdateResult instanceof AddressUpdateResult.Fail)) {
                throw new NoWhenBranchMatchedException();
            }
            m21992a1(NotificationStyle.ERROR, NotificationType.SavingError.INSTANCE);
            m21994e1(false);
            return;
        }
        Address addressM21996j0 = m21996j0();
        C5388h c5388h = this.f18687q;
        String country = addressM21996j0.getGeoAddress().getCountry();
        Intrinsics.checkNotNull(country);
        AddressUpdateResult.Success success = (AddressUpdateResult.Success) addressUpdateResult;
        this.f18689s.m57281a(c5388h.m21806a(country), String.valueOf(success.getStatus().getProvinceCode()), null, String.valueOf(success.getStatus().getCityCode()), null, Double.valueOf(addressM21996j0.getGeoAddress().getLocation().getLatitude()), Double.valueOf(addressM21996j0.getGeoAddress().getLocation().getLongitude()), addressM21996j0.getGeoAddress().getZipCode(), addressM21996j0.getGeoAddress().getStreet(), addressM21996j0.getApartment());
        EventCenter.m30729a().m30733e(EventBean.build(EventType.build("OnAddressUpdatedEvent", 1), MapsKt.mapOf(TuplesKt.m57998to("addressId", Long.valueOf(success.getStatus().getAddressId())))));
        m21994e1(true);
        this.f18676f.m22034a();
    }

    /* renamed from: s */
    public final InterfaceC18308h1 m22006s() {
        return this.f18692v;
    }

    /* renamed from: s0 */
    public final boolean m22007s0(InterfaceC5468d.c cVar) {
        Location location = cVar.m22078a().getGeoAddress().getLocation();
        return (location.getLatitude() == this.f18671G.getLatitude() && location.getLongitude() == this.f18671G.getLongitude()) ? false : true;
    }

    /* renamed from: t0 */
    public final void m22008t0() {
        C5446d c5446d = this.f18676f;
        InputAddress inputAddress = this.f18674d;
        c5446d.m22037d(inputAddress instanceof IdAddress ? Long.valueOf(((IdAddress) inputAddress).getId()) : null, m21996j0());
    }

    /* renamed from: u0 */
    public final void m22009u0() {
        C5446d c5446d = this.f18676f;
        InputAddress inputAddress = this.f18674d;
        c5446d.m22036c(inputAddress instanceof IdAddress ? Long.valueOf(((IdAddress) inputAddress).getId()) : null, m21996j0());
    }

    /* renamed from: v0 */
    public final void m22010v0() {
    }

    /* renamed from: w0 */
    public final void m22011w0() {
    }

    /* renamed from: x0 */
    public final void m22012x0(Map map) {
        Address addressM21935a = AbstractC5422j0.m21935a(map);
        this.f18682l.mo72890a().setValue(new InterfaceC5468d.c(addressM21935a));
        String house = addressM21935a.getGeoAddress().getHouse();
        if (house == null || StringsKt.isBlank(house)) {
            this.f18679i.mo73578c();
        } else {
            this.f18679i.mo73577b();
        }
        this.f18671G = addressM21935a.getGeoAddress().getLocation();
    }

    /* renamed from: y0 */
    public final void m22013y0() {
        Object value = this.f18692v.getValue();
        InterfaceC5472h.a aVar = value instanceof InterfaceC5472h.a ? (InterfaceC5472h.a) value : null;
        InterfaceC5467c interfaceC5467cM22085b = aVar != null ? aVar.m22085b() : null;
        if ((interfaceC5467cM22085b instanceof InterfaceC5467c.a ? (InterfaceC5467c.a) interfaceC5467cM22085b : null) != null) {
            this.f18678h.m22024a(MapDeliveryAddressAnalytics.AddressField.APARTMENT, false);
        }
        this.f18677g.mo21939c(MapDeliveryAddressAnalytics.AddressField.APARTMENT, m21996j0().getApartment());
        C5446d c5446d = this.f18676f;
        InputAddress inputAddress = this.f18674d;
        c5446d.m22036c(inputAddress instanceof IdAddress ? Long.valueOf(((IdAddress) inputAddress).getId()) : null, m21996j0());
    }

    /* renamed from: z0 */
    public final void m22014z0() {
        C5444b.m22023f(this.f18678h, true, m21998l0(), null, 4, null);
        m22008t0();
    }
}
