package kd0;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.view.InterfaceC2770e;
import com.bumptech.glide.ComponentCallbacks2C8299c;
import com.bumptech.glide.ComponentCallbacks2C8308j;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.manager.C8441r;
import com.bumptech.glide.request.InterfaceC8445d;
import com.bumptech.glide.request.InterfaceC8447f;
import com.fusion.engine.FusionView;
import id0.InterfaceC15377c;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import p252h.AbstractC14982b;
import p331jf.AbstractC17497a;
import p533qv.AbstractC20531f;
import p533qv.InterfaceC20534i;
import ru.aliexpress.mobile.performance.AbstractC21011s;
import ru.aliexpress.mobile.performance.InterfaceC20987c0;
import ru.aliexpress.mobile.performance.InterfaceC21017v;

/* renamed from: kd0.d */
/* loaded from: classes3.dex */
public abstract class AbstractC17745d {

    /* renamed from: kd0.d$a */
    public static final class a implements InterfaceC8447f {

        /* renamed from: a */
        public final Set f52623a;

        /* renamed from: b */
        public final /* synthetic */ String f52624b;

        /* renamed from: c */
        public final /* synthetic */ WeakReference f52625c;

        /* renamed from: d */
        public final /* synthetic */ List f52626d;

        public a(ComponentCallbacks2C8308j componentCallbacks2C8308j, String str, WeakReference weakReference, List list) {
            this.f52624b = str;
            this.f52625c = weakReference;
            this.f52626d = list;
            this.f52623a = AbstractC17745d.m57759f(AbstractC17745d.m57760g(componentCallbacks2C8308j));
        }

        /* renamed from: a */
        public final FusionView m57765a(View view) {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                if (parent instanceof FusionView) {
                    return (FusionView) parent;
                }
            }
            return null;
        }

        /* renamed from: b */
        public final String m57766b(View view) {
            String moleculeName;
            FusionView fusionViewM57765a = m57765a(view);
            if (fusionViewM57765a != null && (moleculeName = fusionViewM57765a.getMoleculeName()) != null) {
                return moleculeName;
            }
            String str = this.f52624b;
            return str == null ? "Unknown" : str;
        }

        @Override // com.bumptech.glide.request.InterfaceC8447f
        /* renamed from: c */
        public boolean mo17583c(GlideException glideException, Object obj, InterfaceC20534i target, boolean z11) {
            Intrinsics.checkNotNullParameter(target, "target");
            m57768e(target, true);
            return false;
        }

        /* renamed from: d */
        public final boolean m57767d(View view) {
            Fragment fragmentM9687o0;
            try {
                fragmentM9687o0 = FragmentManager.m9687o0(view);
            } catch (Exception unused) {
                fragmentM9687o0 = null;
            }
            if (fragmentM9687o0 == null) {
                return false;
            }
            return Intrinsics.areEqual(fragmentM9687o0, this.f52625c.get());
        }

        /* renamed from: e */
        public final void m57768e(InterfaceC20534i interfaceC20534i, boolean z11) {
            ImageView imageView;
            int iHeight;
            ImageView imageView2;
            InterfaceC17746e interfaceC17746eMo20666A1;
            InterfaceC21017v interfaceC21017vM57779b;
            AbstractC20531f abstractC20531f = interfaceC20534i instanceof AbstractC20531f ? (AbstractC20531f) interfaceC20534i : null;
            if (abstractC20531f == null || (imageView = (ImageView) abstractC20531f.getView()) == null || !m57767d(imageView)) {
                return;
            }
            String strM57766b = m57766b(imageView);
            Rect rect = new Rect();
            boolean z12 = false;
            boolean z13 = !z11 && imageView.getGlobalVisibleRect(rect);
            if (z13) {
                iHeight = rect.height() * rect.width();
            } else {
                if (z13) {
                    throw new NoWhenBranchMatchedException();
                }
                iHeight = -1;
            }
            Set<InterfaceC20534i> set = this.f52623a;
            if (AbstractC14982b.m52392a(set) && set.isEmpty()) {
                z12 = true;
            } else {
                for (InterfaceC20534i interfaceC20534i2 : set) {
                    InterfaceC8445d interfaceC8445dMo31909a = interfaceC20534i2.mo31909a();
                    if (interfaceC8445dMo31909a != null && interfaceC8445dMo31909a.isRunning()) {
                        AbstractC20531f abstractC20531f2 = interfaceC20534i2 instanceof AbstractC20531f ? (AbstractC20531f) interfaceC20534i2 : null;
                        if (abstractC20531f2 != null && (imageView2 = (ImageView) abstractC20531f2.getView()) != null && m57767d(imageView2)) {
                            break;
                        }
                    }
                }
                z12 = true;
            }
            InterfaceC2770e interfaceC2770e = (Fragment) this.f52625c.get();
            if (interfaceC2770e != null && (interfaceC17746eMo20666A1 = ((InterfaceC17752k) interfaceC2770e).mo20666A1()) != null && (interfaceC21017vM57779b = AbstractC17751j.m57779b(interfaceC17746eMo20666A1)) != null) {
                interfaceC21017vM57779b.mo67235g(strM57766b, iHeight, z12);
            }
            if (z12) {
                InterfaceC20987c0.a.m67296b(AbstractC21011s.m67327a(), "heap_size", this.f52624b, null, AbstractC17497a.m57197b(), 4, null);
                InterfaceC20987c0.a.m67296b(AbstractC21011s.m67327a(), "full_memory_size", this.f52624b, null, AbstractC17497a.m57198c(), 4, null);
                this.f52626d.remove(this);
            }
        }

        @Override // com.bumptech.glide.request.InterfaceC8447f
        /* renamed from: j */
        public boolean mo17584j(Object resource, Object model, InterfaceC20534i interfaceC20534i, DataSource dataSource, boolean z11) {
            Intrinsics.checkNotNullParameter(resource, "resource");
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(dataSource, "dataSource");
            m57768e(interfaceC20534i, false);
            return false;
        }
    }

    /* renamed from: e */
    public static final List m57758e(ComponentCallbacks2C8308j componentCallbacks2C8308j) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Field declaredField = ComponentCallbacks2C8308j.class.getDeclaredField("defaultRequestListeners");
        declaredField.setAccessible(true);
        Object obj = declaredField.get(componentCallbacks2C8308j);
        if (obj != null) {
            return TypeIntrinsics.asMutableList(obj);
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableList<com.bumptech.glide.request.RequestListener<*>>");
    }

    /* renamed from: f */
    public static final Set m57759f(C8441r c8441r) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Field declaredField = C8441r.class.getDeclaredField("targets");
        declaredField.setAccessible(true);
        Object obj = declaredField.get(c8441r);
        if (obj != null) {
            return (Set) obj;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Set<com.bumptech.glide.request.target.Target<*>>");
    }

    /* renamed from: g */
    public static final C8441r m57760g(ComponentCallbacks2C8308j componentCallbacks2C8308j) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Field declaredField = ComponentCallbacks2C8308j.class.getDeclaredField("targetTracker");
        declaredField.setAccessible(true);
        Object obj = declaredField.get(componentCallbacks2C8308j);
        if (obj != null) {
            return (C8441r) obj;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bumptech.glide.manager.TargetTracker");
    }

    /* renamed from: h */
    public static final InterfaceC15377c m57761h(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        return m57762i(new WeakReference(fragment));
    }

    /* renamed from: i */
    public static final InterfaceC15377c m57762i(final WeakReference weakReference) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        FragmentActivity fragmentActivityM9613p4;
        ComponentCallbacks2C8308j componentCallbacks2C8308jM31214z;
        InterfaceC17746e interfaceC17746eMo20666A1;
        Fragment fragment = (Fragment) weakReference.get();
        if (fragment == null || (fragmentActivityM9613p4 = fragment.m9613p4()) == null || (componentCallbacks2C8308jM31214z = ComponentCallbacks2C8299c.m31214z(fragmentActivityM9613p4)) == null) {
            return new InterfaceC15377c() { // from class: kd0.b
                @Override // id0.InterfaceC15377c
                /* renamed from: a */
                public final void mo53417a() {
                    AbstractC17745d.m57763j();
                }
            };
        }
        final List listM57758e = m57758e(componentCallbacks2C8308jM31214z);
        InterfaceC2770e interfaceC2770e = (Fragment) weakReference.get();
        final a aVar = new a(componentCallbacks2C8308jM31214z, (interfaceC2770e == null || (interfaceC17746eMo20666A1 = ((InterfaceC17752k) interfaceC2770e).mo20666A1()) == null) ? null : interfaceC17746eMo20666A1.getPageName(), weakReference, listM57758e);
        componentCallbacks2C8308jM31214z.mo31314b(aVar);
        return new InterfaceC15377c() { // from class: kd0.c
            @Override // id0.InterfaceC15377c
            /* renamed from: a */
            public final void mo53417a() {
                AbstractC17745d.m57764k(weakReference, listM57758e, aVar);
            }
        };
    }

    /* renamed from: k */
    public static final void m57764k(WeakReference weakReference, List list, InterfaceC8447f interfaceC8447f) {
        InterfaceC17746e interfaceC17746eMo20666A1;
        InterfaceC21017v interfaceC21017vM57779b;
        InterfaceC2770e interfaceC2770e = (Fragment) weakReference.get();
        if (interfaceC2770e != null && (interfaceC17746eMo20666A1 = ((InterfaceC17752k) interfaceC2770e).mo20666A1()) != null && (interfaceC21017vM57779b = AbstractC17751j.m57779b(interfaceC17746eMo20666A1)) != null) {
            interfaceC21017vM57779b.setEnabled(false);
        }
        list.remove(interfaceC8447f);
    }

    /* renamed from: j */
    public static final void m57763j() {
    }
}
