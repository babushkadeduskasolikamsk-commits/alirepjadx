package com.bumptech.glide.manager;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.view.Lifecycle;
import com.bumptech.glide.ComponentCallbacks2C8299c;
import com.bumptech.glide.ComponentCallbacks2C8308j;
import com.bumptech.glide.manager.C8437n;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import tv.AbstractC21946l;

/* renamed from: com.bumptech.glide.manager.l */
/* loaded from: classes.dex */
public final class C8435l {

    /* renamed from: a */
    public final Map f26001a = new HashMap();

    /* renamed from: b */
    public final C8437n.b f26002b;

    /* renamed from: com.bumptech.glide.manager.l$a */
    public class a implements InterfaceC8434k {

        /* renamed from: a */
        public final /* synthetic */ Lifecycle f26003a;

        public a(Lifecycle lifecycle) {
            this.f26003a = lifecycle;
        }

        @Override // com.bumptech.glide.manager.InterfaceC8434k
        public void onDestroy() {
            C8435l.this.f26001a.remove(this.f26003a);
        }

        @Override // com.bumptech.glide.manager.InterfaceC8434k
        public void onStart() {
        }

        @Override // com.bumptech.glide.manager.InterfaceC8434k
        public void onStop() {
        }
    }

    /* renamed from: com.bumptech.glide.manager.l$b */
    public final class b implements InterfaceC8438o {

        /* renamed from: a */
        public final FragmentManager f26005a;

        public b(FragmentManager fragmentManager) {
            this.f26005a = fragmentManager;
        }

        @Override // com.bumptech.glide.manager.InterfaceC8438o
        /* renamed from: a */
        public Set mo31764a() {
            HashSet hashSet = new HashSet();
            m31768b(this.f26005a, hashSet);
            return hashSet;
        }

        /* renamed from: b */
        public final void m31768b(FragmentManager fragmentManager, Set set) {
            List listM9705F0 = fragmentManager.m9705F0();
            int size = listM9705F0.size();
            for (int i11 = 0; i11 < size; i11++) {
                Fragment fragment = (Fragment) listM9705F0.get(i11);
                m31768b(fragment.m9591i2(), set);
                ComponentCallbacks2C8308j componentCallbacks2C8308jM31766a = C8435l.this.m31766a(fragment.mo1133U1());
                if (componentCallbacks2C8308jM31766a != null) {
                    set.add(componentCallbacks2C8308jM31766a);
                }
            }
        }
    }

    public C8435l(C8437n.b bVar) {
        this.f26002b = bVar;
    }

    /* renamed from: a */
    public ComponentCallbacks2C8308j m31766a(Lifecycle lifecycle) {
        AbstractC21946l.m70056b();
        return (ComponentCallbacks2C8308j) this.f26001a.get(lifecycle);
    }

    /* renamed from: b */
    public ComponentCallbacks2C8308j m31767b(Context context, ComponentCallbacks2C8299c componentCallbacks2C8299c, Lifecycle lifecycle, FragmentManager fragmentManager, boolean z11) {
        AbstractC21946l.m70056b();
        ComponentCallbacks2C8308j componentCallbacks2C8308jM31766a = m31766a(lifecycle);
        if (componentCallbacks2C8308jM31766a != null) {
            return componentCallbacks2C8308jM31766a;
        }
        LifecycleLifecycle lifecycleLifecycle = new LifecycleLifecycle(lifecycle);
        ComponentCallbacks2C8308j componentCallbacks2C8308jMo31201a = this.f26002b.mo31201a(componentCallbacks2C8299c, lifecycleLifecycle, new b(fragmentManager), context);
        this.f26001a.put(lifecycle, componentCallbacks2C8308jMo31201a);
        lifecycleLifecycle.mo31759c(new a(lifecycle));
        if (z11) {
            componentCallbacks2C8308jMo31201a.onStart();
        }
        return componentCallbacks2C8308jMo31201a;
    }
}
