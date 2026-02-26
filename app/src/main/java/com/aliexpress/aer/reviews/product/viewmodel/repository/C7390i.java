package com.aliexpress.aer.reviews.product.viewmodel.repository;

import android.content.SharedPreferences;
import androidx.view.C2155j0;
import com.aliexpress.aer.reviews.product.data.pojo.ConfigResult;
import com.aliexpress.aer.reviews.product.viewmodel.data.ProductState;
import com.aliexpress.aer.reviews.product.viewmodel.model.Photo;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p222fn.AbstractC14516e;

/* renamed from: com.aliexpress.aer.reviews.product.viewmodel.repository.i */
/* loaded from: classes4.dex */
public final class C7390i implements InterfaceC7389h, InterfaceC7383b, InterfaceC7386e, InterfaceC7382a {

    /* renamed from: d */
    public static final a f23038d = new a(null);

    /* renamed from: a */
    public final C2155j0 f23039a;

    /* renamed from: b */
    public final SharedPreferences f23040b;

    /* renamed from: c */
    public final Gson f23041c;

    /* renamed from: com.aliexpress.aer.reviews.product.viewmodel.repository.i$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C7390i(C2155j0 savedStateHandle, SharedPreferences prefs) {
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        this.f23039a = savedStateHandle;
        this.f23040b = prefs;
        this.f23041c = new Gson();
    }

    @Override // com.aliexpress.aer.reviews.product.viewmodel.repository.InterfaceC7382a
    /* renamed from: a */
    public void mo28073a(ProductState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state.getPage().isLoading() || state.getPage().getError() != null) {
            return;
        }
        this.f23039a.m10373h("state", this.f23041c.m44593w(ProductState.copy$default(state, null, null, null, null, false, false, false, new LinkedHashMap(), null, null, null, 1915, null)));
    }

    @Override // com.aliexpress.aer.reviews.product.viewmodel.repository.InterfaceC7382a
    /* renamed from: b */
    public ProductState mo28074b() {
        String str = (String) this.f23039a.m10370d("state");
        if (str == null) {
            return null;
        }
        try {
            return (ProductState) this.f23041c.m44585n(str, ProductState.class);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.aliexpress.aer.reviews.product.viewmodel.repository.InterfaceC7386e
    /* renamed from: c */
    public void mo28077c(Map photos) {
        Intrinsics.checkNotNullParameter(photos, "photos");
        C2155j0 c2155j0 = this.f23039a;
        List list = MapsKt.toList(photos);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC14516e.m51080e((Photo) ((Pair) it.next()).getSecond()));
        }
        c2155j0.m10373h("photos", arrayList);
    }

    @Override // com.aliexpress.aer.reviews.product.viewmodel.repository.InterfaceC7386e
    /* renamed from: d */
    public List mo28078d() {
        return (List) this.f23039a.m10370d("photos");
    }

    @Override // com.aliexpress.aer.reviews.product.viewmodel.repository.InterfaceC7383b
    /* renamed from: e */
    public void mo28075e(ConfigResult config) {
        Intrinsics.checkNotNullParameter(config, "config");
        try {
            this.f23040b.edit().putString("config", this.f23041c.m44593w(config)).apply();
            this.f23039a.m10373h("config", Boolean.TRUE);
        } catch (Exception unused) {
        }
    }

    @Override // com.aliexpress.aer.reviews.product.viewmodel.repository.InterfaceC7383b
    /* renamed from: f */
    public ConfigResult mo28076f() {
        String string;
        if (this.f23039a.m10369c("config") && (string = this.f23040b.getString("config", null)) != null) {
            try {
                return (ConfigResult) this.f23041c.m44585n(string, ConfigResult.class);
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
