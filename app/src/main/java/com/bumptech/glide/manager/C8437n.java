package com.bumptech.glide.manager;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import androidx.collection.C1377a;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bumptech.glide.ComponentCallbacks2C8299c;
import com.bumptech.glide.ComponentCallbacks2C8308j;
import com.bumptech.glide.load.resource.bitmap.C8419v;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import tv.AbstractC21945k;
import tv.AbstractC21946l;

/* renamed from: com.bumptech.glide.manager.n */
/* loaded from: classes.dex */
public class C8437n implements Handler.Callback {

    /* renamed from: f */
    public static final b f26007f = new a();

    /* renamed from: a */
    public volatile ComponentCallbacks2C8308j f26008a;

    /* renamed from: b */
    public final b f26009b;

    /* renamed from: c */
    public final C1377a f26010c = new C1377a();

    /* renamed from: d */
    public final InterfaceC8432i f26011d;

    /* renamed from: e */
    public final C8435l f26012e;

    /* renamed from: com.bumptech.glide.manager.n$a */
    public class a implements b {
        @Override // com.bumptech.glide.manager.C8437n.b
        /* renamed from: a */
        public ComponentCallbacks2C8308j mo31201a(ComponentCallbacks2C8299c componentCallbacks2C8299c, InterfaceC8433j interfaceC8433j, InterfaceC8438o interfaceC8438o, Context context) {
            return new ComponentCallbacks2C8308j(componentCallbacks2C8299c, interfaceC8433j, interfaceC8438o, context);
        }
    }

    /* renamed from: com.bumptech.glide.manager.n$b */
    public interface b {
        /* renamed from: a */
        ComponentCallbacks2C8308j mo31201a(ComponentCallbacks2C8299c componentCallbacks2C8299c, InterfaceC8433j interfaceC8433j, InterfaceC8438o interfaceC8438o, Context context);
    }

    public C8437n(b bVar) {
        bVar = bVar == null ? f26007f : bVar;
        this.f26009b = bVar;
        this.f26012e = new C8435l(bVar);
        this.f26011d = m31770b();
    }

    /* renamed from: a */
    public static void m31769a(Activity activity) {
        if (activity.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
    }

    /* renamed from: b */
    public static InterfaceC8432i m31770b() {
        return (C8419v.f25971f && C8419v.f25970e) ? new C8431h() : new C8429f();
    }

    /* renamed from: c */
    public static Activity m31771c(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return m31771c(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    /* renamed from: d */
    public static void m31772d(Collection collection, Map map) {
        if (collection == null) {
            return;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            Fragment fragment = (Fragment) it.next();
            if (fragment != null && fragment.m9549S2() != null) {
                map.put(fragment.m9549S2(), fragment);
                m31772d(fragment.m9591i2().m9705F0(), map);
            }
        }
    }

    /* renamed from: k */
    public static boolean m31773k(Context context) {
        Activity activityM31771c = m31771c(context);
        return activityM31771c == null || !activityM31771c.isFinishing();
    }

    /* renamed from: e */
    public final Fragment m31774e(View view, FragmentActivity fragmentActivity) {
        this.f26010c.clear();
        m31772d(fragmentActivity.m9661l1().m9705F0(), this.f26010c);
        View viewFindViewById = fragmentActivity.findViewById(R.id.content);
        Fragment fragment = null;
        while (!view.equals(viewFindViewById) && (fragment = (Fragment) this.f26010c.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.f26010c.clear();
        return fragment;
    }

    /* renamed from: f */
    public ComponentCallbacks2C8308j m31775f(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        if (AbstractC21946l.m70074t() && !(context instanceof Application)) {
            if (context instanceof FragmentActivity) {
                return m31778i((FragmentActivity) context);
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return m31775f(contextWrapper.getBaseContext());
                }
            }
        }
        return m31779j(context);
    }

    /* renamed from: g */
    public ComponentCallbacks2C8308j m31776g(View view) {
        if (AbstractC21946l.m70073s()) {
            return m31775f(view.getContext().getApplicationContext());
        }
        AbstractC21945k.m70053d(view);
        AbstractC21945k.m70054e(view.getContext(), "Unable to obtain a request manager for a view without a Context");
        Activity activityM31771c = m31771c(view.getContext());
        if (activityM31771c == null) {
            return m31775f(view.getContext().getApplicationContext());
        }
        if (!(activityM31771c instanceof FragmentActivity)) {
            return m31775f(view.getContext().getApplicationContext());
        }
        FragmentActivity fragmentActivity = (FragmentActivity) activityM31771c;
        Fragment fragmentM31774e = m31774e(view, fragmentActivity);
        return fragmentM31774e != null ? m31777h(fragmentM31774e) : m31778i(fragmentActivity);
    }

    /* renamed from: h */
    public ComponentCallbacks2C8308j m31777h(Fragment fragment) {
        AbstractC21945k.m70054e(fragment.m9594j2(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        if (AbstractC21946l.m70073s()) {
            return m31775f(fragment.m9594j2().getApplicationContext());
        }
        if (fragment.m9576d2() != null) {
            this.f26011d.mo31763a(fragment.m9576d2());
        }
        FragmentManager fragmentManagerM9591i2 = fragment.m9591i2();
        Context contextM9594j2 = fragment.m9594j2();
        return this.f26012e.m31767b(contextM9594j2, ComponentCallbacks2C8299c.m31203c(contextM9594j2.getApplicationContext()), fragment.mo1133U1(), fragmentManagerM9591i2, fragment.m9586g3());
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        return false;
    }

    /* renamed from: i */
    public ComponentCallbacks2C8308j m31778i(FragmentActivity fragmentActivity) {
        if (AbstractC21946l.m70073s()) {
            return m31775f(fragmentActivity.getApplicationContext());
        }
        m31769a(fragmentActivity);
        this.f26011d.mo31763a(fragmentActivity);
        boolean zM31773k = m31773k(fragmentActivity);
        return this.f26012e.m31767b(fragmentActivity, ComponentCallbacks2C8299c.m31203c(fragmentActivity.getApplicationContext()), fragmentActivity.mo1133U1(), fragmentActivity.m9661l1(), zM31773k);
    }

    /* renamed from: j */
    public final ComponentCallbacks2C8308j m31779j(Context context) {
        if (this.f26008a == null) {
            synchronized (this) {
                try {
                    if (this.f26008a == null) {
                        this.f26008a = this.f26009b.mo31201a(ComponentCallbacks2C8299c.m31203c(context.getApplicationContext()), new C8424a(), new C8430g(), context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return this.f26008a;
    }
}
