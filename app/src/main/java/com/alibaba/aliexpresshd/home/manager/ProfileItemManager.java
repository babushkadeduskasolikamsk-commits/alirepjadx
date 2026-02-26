package com.alibaba.aliexpresshd.home.manager;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.alibaba.aliexpresshd.C4145R;
import com.alibaba.aliexpresshd.home.manager.ProfileItemManager;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.service.utils.AbstractC8190i;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.InterfaceC8447f;
import com.google.android.material.bottomnavigation.BottomNavigationItemView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p365kj.AbstractC17781e;
import p462oi.AbstractC19675b;
import p533qv.InterfaceC20534i;
import p735x7.AbstractC22921a;
import s30.C21415i;

/* loaded from: classes.dex */
public final class ProfileItemManager {

    /* renamed from: e */
    public static final C4183a f14248e = new C4183a(null);

    /* renamed from: a */
    public final BottomNavigationView f14249a;

    /* renamed from: b */
    public final Lazy f14250b;

    /* renamed from: c */
    public final Lazy f14251c;

    /* renamed from: d */
    public final C4184b f14252d;

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/alibaba/aliexpresshd/home/manager/ProfileItemManager$AERIconImageDownloadingException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "AliExpressHD_playRelease"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class AERIconImageDownloadingException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AERIconImageDownloadingException(@NotNull Throwable cause) {
            super(cause);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }
    }

    @Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m57991d2 = {"Lcom/alibaba/aliexpresshd/home/manager/ProfileItemManager$ProfileIconContainerAddedToWrongTabException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "AliExpressHD_playRelease"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class ProfileIconContainerAddedToWrongTabException extends Exception {
    }

    /* renamed from: com.alibaba.aliexpresshd.home.manager.ProfileItemManager$a */
    public static final class C4183a {
        public /* synthetic */ C4183a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C4183a() {
        }
    }

    /* renamed from: com.alibaba.aliexpresshd.home.manager.ProfileItemManager$b */
    public static final class C4184b implements InterfaceC8447f {
        public C4184b() {
        }

        @Override // com.bumptech.glide.request.InterfaceC8447f
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean mo17584j(Drawable resource, Object model, InterfaceC20534i interfaceC20534i, DataSource dataSource, boolean z11) {
            Intrinsics.checkNotNullParameter(resource, "resource");
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(dataSource, "dataSource");
            ProfileItemManager.this.m17573e();
            MenuItem menuItemM17578j = ProfileItemManager.this.m17578j();
            if (menuItemM17578j == null) {
                return false;
            }
            menuItemM17578j.setIcon((Drawable) null);
            return false;
        }

        @Override // com.bumptech.glide.request.InterfaceC8447f
        /* renamed from: c */
        public boolean mo17583c(GlideException glideException, Object obj, InterfaceC20534i target, boolean z11) {
            Intrinsics.checkNotNullParameter(target, "target");
            return false;
        }
    }

    public ProfileItemManager(BottomNavigationView navigation) {
        Intrinsics.checkNotNullParameter(navigation, "navigation");
        this.f14249a = navigation;
        this.f14250b = LazyKt.lazy(new Function0() { // from class: r8.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ProfileItemManager.m17571m(this.f60889a);
            }
        });
        this.f14251c = LazyKt.lazy(new Function0() { // from class: r8.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ProfileItemManager.m17572n(this.f60890a);
            }
        });
        this.f14252d = new C4184b();
    }

    /* renamed from: m */
    public static final View m17571m(ProfileItemManager profileItemManager) {
        return profileItemManager.m17574f();
    }

    /* renamed from: n */
    public static final ImageView m17572n(ProfileItemManager profileItemManager) {
        return (ImageView) profileItemManager.m17577i().findViewById(C4145R.c.f14139r);
    }

    /* renamed from: e */
    public final void m17573e() {
        BottomNavigationItemView bottomNavigationItemView = (BottomNavigationItemView) this.f14249a.findViewById(C4145R.c.f14138q);
        if (m17577i().getParent() != null && !Intrinsics.areEqual(m17577i().getParent(), bottomNavigationItemView)) {
            C21415i.m68740b().m68743e(new ProfileIconContainerAddedToWrongTabException());
        }
        AbstractC19675b.m62813a(m17577i());
        bottomNavigationItemView.addView(m17577i());
    }

    /* renamed from: f */
    public final View m17574f() {
        View viewInflate = LayoutInflater.from(m17575g()).inflate(C4145R.d.f14145d, (ViewGroup) this.f14249a, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    /* renamed from: g */
    public final Context m17575g() {
        return this.f14249a.getContext();
    }

    /* renamed from: h */
    public final ImageView m17576h() {
        Object value = this.f14251c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    /* renamed from: i */
    public final View m17577i() {
        return (View) this.f14250b.getValue();
    }

    /* renamed from: j */
    public final MenuItem m17578j() {
        return this.f14249a.getMenu().findItem(C4145R.c.f14138q);
    }

    /* renamed from: k */
    public final void m17579k() {
        try {
            String str = C7039f.f22165a.m26850i().portraitUrl;
            if (str != null) {
                m17580l(m17576h(), str);
            }
        } catch (IllegalStateException unused) {
            AbstractC8190i.m30867e("ProfileIconManager", "User is not logged in", new Object[0]);
        } catch (Exception e11) {
            C21415i.m68740b().m68743e(new AERIconImageDownloadingException(e11));
        }
    }

    /* renamed from: l */
    public final void m17580l(ImageView imageView, String str) {
        AbstractC22921a.m72631a(imageView.getContext()).mo31328w(str).m72703i1().mo31292P0(this.f14252d).m31290N0(imageView);
    }

    /* renamed from: o */
    public final void m17581o(boolean z11) {
        if (z11) {
            m17579k();
            return;
        }
        AbstractC19675b.m62813a(m17577i());
        MenuItem menuItemM17578j = m17578j();
        if (menuItemM17578j != null) {
            menuItemM17578j.setIcon(AbstractC17781e.f52819G);
        }
    }
}
