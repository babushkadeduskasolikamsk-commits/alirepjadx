package androidx.navigation.fragment;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.core.os.AbstractC1586d;
import androidx.navigation.C2256k;
import androidx.view.C2177u0;
import androidx.view.C2768c;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m57991d2 = {"Landroidx/navigation/k;", "invoke", "()Landroidx/navigation/k;", "<anonymous>"}, m57992k = 3, m57993mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class NavHostFragment$navHostController$2 extends Lambda implements Function0<C2256k> {
    final /* synthetic */ NavHostFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavHostFragment$navHostController$2(NavHostFragment navHostFragment) {
        super(0);
        this.this$0 = navHostFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle invoke$lambda$5$lambda$2(C2256k this_apply) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        Bundle bundleM10606d0 = this_apply.m10606d0();
        if (bundleM10606d0 != null) {
            return bundleM10606d0;
        }
        Bundle EMPTY = Bundle.EMPTY;
        Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
        return EMPTY;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle invoke$lambda$5$lambda$4(NavHostFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.graphId != 0) {
            return AbstractC1586d.m7068b(TuplesKt.m57998to("android-support-nav:fragment:graphId", Integer.valueOf(this$0.graphId)));
        }
        Bundle bundle = Bundle.EMPTY;
        Intrinsics.checkNotNullExpressionValue(bundle, "{\n                    Bu…e.EMPTY\n                }");
        return bundle;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final C2256k invoke() throws Resources.NotFoundException {
        Context contextM9594j2 = this.this$0.m9594j2();
        if (contextM9594j2 == null) {
            throw new IllegalStateException("NavController cannot be created before the fragment is attached");
        }
        Intrinsics.checkNotNullExpressionValue(contextM9594j2, "checkNotNull(context) {\n…nt is attached\"\n        }");
        final C2256k c2256k = new C2256k(contextM9594j2);
        final NavHostFragment navHostFragment = this.this$0;
        c2256k.mo10610h0(navHostFragment);
        C2177u0 viewModelStore = navHostFragment.mo1134W();
        Intrinsics.checkNotNullExpressionValue(viewModelStore, "viewModelStore");
        c2256k.mo10611i0(viewModelStore);
        navHostFragment.m10788S4(c2256k);
        Bundle bundleM13074b = navHostFragment.mo1138e0().m13074b("android-support-nav:fragment:navControllerState");
        if (bundleM13074b != null) {
            c2256k.m10604b0(bundleM13074b);
        }
        navHostFragment.mo1138e0().m13079h("android-support-nav:fragment:navControllerState", new C2768c.c() { // from class: androidx.navigation.fragment.f
            @Override // androidx.view.C2768c.c
            /* renamed from: a */
            public final Bundle mo1208a() {
                return NavHostFragment$navHostController$2.invoke$lambda$5$lambda$2(c2256k);
            }
        });
        Bundle bundleM13074b2 = navHostFragment.mo1138e0().m13074b("android-support-nav:fragment:graphId");
        if (bundleM13074b2 != null) {
            navHostFragment.graphId = bundleM13074b2.getInt("android-support-nav:fragment:graphId");
        }
        navHostFragment.mo1138e0().m13079h("android-support-nav:fragment:graphId", new C2768c.c() { // from class: androidx.navigation.fragment.g
            @Override // androidx.view.C2768c.c
            /* renamed from: a */
            public final Bundle mo1208a() {
                return NavHostFragment$navHostController$2.invoke$lambda$5$lambda$4(navHostFragment);
            }
        });
        if (navHostFragment.graphId != 0) {
            c2256k.m10607e0(navHostFragment.graphId);
            return c2256k;
        }
        Bundle bundleM9588h2 = navHostFragment.m9588h2();
        int i11 = bundleM9588h2 != null ? bundleM9588h2.getInt("android-support-nav:fragment:graphId") : 0;
        Bundle bundle = bundleM9588h2 != null ? bundleM9588h2.getBundle("android-support-nav:fragment:startDestinationArgs") : null;
        if (i11 != 0) {
            c2256k.m10608f0(i11, bundle);
        }
        return c2256k;
    }
}
