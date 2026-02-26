package com.aliexpress.aer.delivery.address.presentation.p075vm;

import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2171r0;
import androidx.view.C2169q0;
import com.aliexpress.aer.aernetwork.core.AERNetworkClient;
import com.aliexpress.aer.aernetwork.core.C4603d;
import com.aliexpress.aer.core.mixer.experimental.view.modules.C5086b;
import com.aliexpress.aer.delivery.address.data.CreatePartialAddressLightRepositoryImpl;
import com.aliexpress.aer.delivery.address.data.GetByGpsRepositoryImpl;
import com.aliexpress.aer.delivery.address.data.GetByPostalCodeRepositoryImpl;
import com.aliexpress.aer.delivery.address.data.IdAddressRepositoryImpl;
import com.aliexpress.aer.delivery.address.data.ReverseGeocodingRepositoryImpl;
import com.aliexpress.aer.delivery.address.data.UpdateAddressRepositoryImpl;
import com.aliexpress.aer.delivery.address.domain.C5381a;
import com.aliexpress.aer.delivery.address.domain.C5383c;
import com.aliexpress.aer.delivery.address.domain.C5384d;
import com.aliexpress.aer.delivery.address.domain.C5388h;
import com.aliexpress.aer.delivery.address.domain.GetAddressByIdUseCase;
import com.aliexpress.aer.delivery.address.domain.GetCainiaoAddressUseCase;
import com.aliexpress.aer.delivery.address.domain.UpdateAddressUseCase;
import com.aliexpress.aer.delivery.address.domain.model.Address;
import com.aliexpress.aer.delivery.address.domain.model.IdAddress;
import com.aliexpress.aer.delivery.address.domain.model.InputAddress;
import com.aliexpress.aer.delivery.address.presentation.p075vm.state.C5471g;
import com.aliexpress.aer.delivery.address.presentation.p075vm.state.C5473i;
import com.aliexpress.aer.delivery.address.presentation.p075vm.state.C5479o;
import com.aliexpress.framework.manager.shipTo.C7940a;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.AbstractC18290b1;
import kotlinx.coroutines.flow.InterfaceC18367v0;
import p340jr.C17534b;
import p483p3.AbstractC20042a;
import p746xi.C23007b;
import p782yi.C23225b;
import p817zi.C23420c;

/* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.j */
/* loaded from: classes4.dex */
public final class C5452j implements C2169q0.b {

    /* renamed from: a */
    public final InputAddress f18713a;

    /* renamed from: b */
    public final MapDeliveryAddressAnalytics f18714b;

    /* renamed from: c */
    public final String f18715c;

    public C5452j(InputAddress address, MapDeliveryAddressAnalytics analytics, String str) {
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.f18713a = address;
        this.f18714b = analytics;
        this.f18715c = str;
    }

    @Override // androidx.view.C2169q0.b
    public /* synthetic */ AbstractC2165o0 create(Class cls, AbstractC20042a abstractC20042a) {
        return AbstractC2171r0.m10417b(this, cls, abstractC20042a);
    }

    @Override // androidx.view.C2169q0.b
    public AbstractC2165o0 create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (!modelClass.isAssignableFrom(MapDeliveryAddressViewModel.class)) {
            throw new IllegalArgumentException("Unknown ViewModel class");
        }
        AERNetworkClient aERNetworkClientM19289l = C4603d.f16735t.m19289l();
        IdAddressRepositoryImpl idAddressRepositoryImpl = new IdAddressRepositoryImpl(aERNetworkClientM19289l);
        ReverseGeocodingRepositoryImpl reverseGeocodingRepositoryImpl = new ReverseGeocodingRepositoryImpl(aERNetworkClientM19289l);
        C23420c c23420c = new C23420c();
        C23007b c23007b = new C23007b();
        C23225b c23225b = new C23225b();
        C5473i c5473i = new C5473i();
        C5473i c5473i2 = new C5473i();
        C5471g c5471g = new C5471g();
        C5388h c5388h = new C5388h();
        C5383c c5383c = new C5383c(c5388h);
        InterfaceC18367v0 interfaceC18367v0M58764b = AbstractC18290b1.m58764b(0, 0, null, 7, null);
        InputAddress inputAddress = this.f18713a;
        C5381a c5381a = new C5381a(inputAddress instanceof Address ? (Address) inputAddress : null);
        C5444b c5444b = new C5444b(this.f18713a instanceof IdAddress, this.f18715c);
        return new MapDeliveryAddressViewModel(this.f18713a, new C5086b(null, 1, null), new C5446d(), this.f18714b, c5444b, c23225b, c23420c, c23007b, c23007b, c5473i, c5471g, interfaceC18367v0M58764b, new C5454l(), new C5479o(c23007b, c23225b, c23420c, c5473i, c5473i2, c5383c, c5388h, this.f18714b, c5444b), new C5384d(reverseGeocodingRepositoryImpl, c23007b, c5471g, c5381a), new UpdateAddressUseCase.C5380a(new UpdateAddressRepositoryImpl(aERNetworkClientM19289l, c5388h), c5473i2, interfaceC18367v0M58764b), new GetAddressByIdUseCase(idAddressRepositoryImpl, c23007b), new C5388h(), new GetCainiaoAddressUseCase(new GetByPostalCodeRepositoryImpl(aERNetworkClientM19289l), new GetByGpsRepositoryImpl(aERNetworkClientM19289l)), new C17534b(C7940a.f24493a), new CreatePartialAddressLightRepositoryImpl(aERNetworkClientM19289l));
    }
}
