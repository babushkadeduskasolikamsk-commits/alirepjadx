package com.aliexpress.aer.reviews.product.viewmodel;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.view.AbstractC2136a;
import androidx.view.AbstractC2165o0;
import androidx.view.C2155j0;
import androidx.view.InterfaceC2770e;
import com.aliexpress.aer.aernetwork.core.AERNetworkClient;
import com.aliexpress.aer.aernetwork.core.C4603d;
import com.aliexpress.aer.aernetwork.core.compatibility.AbstractC4595a;
import com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat;
import com.aliexpress.aer.reviews.product.viewmodel.repository.C7390i;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.reviews.product.viewmodel.e */
/* loaded from: classes4.dex */
public final class C7381e extends AbstractC2136a {

    /* renamed from: j */
    public static final a f23029j = new a(null);

    /* renamed from: e */
    public final Context f23030e;

    /* renamed from: f */
    public final C7379d f23031f;

    /* renamed from: g */
    public final Long f23032g;

    /* renamed from: h */
    public final boolean f23033h;

    /* renamed from: i */
    public final Float f23034i;

    /* renamed from: com.aliexpress.aer.reviews.product.viewmodel.e$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7381e(Context context, C7379d analytics, Long l11, boolean z11, Float f11, InterfaceC2770e savedStateRegistryOwner) {
        super(savedStateRegistryOwner, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(savedStateRegistryOwner, "savedStateRegistryOwner");
        this.f23030e = context;
        this.f23031f = analytics;
        this.f23032g = l11;
        this.f23033h = z11;
        this.f23034i = f11;
    }

    @Override // androidx.view.AbstractC2136a
    /* renamed from: c */
    public AbstractC2165o0 mo10316c(String key, Class modelClass, C2155j0 handle) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(handle, "handle");
        if (!modelClass.isAssignableFrom(ReviewViewModel.class) || this.f23032g == null) {
            throw new IllegalArgumentException("Unknown ViewModel class");
        }
        AERNetworkClient aERNetworkClientM19289l = C4603d.f16735t.m19289l();
        SharedPreferences sharedPreferences = this.f23030e.getSharedPreferences("review_create_prefs", 0);
        ClientCompat clientCompatM19235a = AbstractC4595a.m19235a(aERNetworkClientM19289l);
        C7379d c7379d = this.f23031f;
        Long l11 = this.f23032g;
        Float f11 = this.f23034i;
        boolean z11 = this.f23033h;
        Intrinsics.checkNotNull(sharedPreferences);
        return new ReviewViewModel(f11, l11.longValue(), c7379d, clientCompatM19235a, z11, new C7390i(handle, sharedPreferences), null, null, 192, null);
    }
}
