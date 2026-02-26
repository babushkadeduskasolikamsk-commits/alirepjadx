package com.bumptech.glide.manager;

import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;
import com.bumptech.glide.load.resource.bitmap.C8419v;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import tv.AbstractC21946l;

/* renamed from: com.bumptech.glide.manager.h */
/* loaded from: classes4.dex */
public final class C8431h implements InterfaceC8432i {

    /* renamed from: a */
    public final Set f25995a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b */
    public volatile boolean f25996b;

    /* renamed from: com.bumptech.glide.manager.h$a */
    public class a implements ViewTreeObserver.OnDrawListener {

        /* renamed from: a */
        public final /* synthetic */ View f25997a;

        /* renamed from: com.bumptech.glide.manager.h$a$a, reason: collision with other inner class name */
        public class RunnableC23684a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ ViewTreeObserver.OnDrawListener f25999a;

            public RunnableC23684a(ViewTreeObserver.OnDrawListener onDrawListener) {
                this.f25999a = onDrawListener;
            }

            @Override // java.lang.Runnable
            public void run() {
                C8419v.m31738b().m31745h();
                C8431h.this.f25996b = true;
                C8431h.m31765b(a.this.f25997a, this.f25999a);
                C8431h.this.f25995a.clear();
            }
        }

        public a(View view) {
            this.f25997a = view;
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public void onDraw() {
            AbstractC21946l.m70077w(new RunnableC23684a(this));
        }
    }

    /* renamed from: b */
    public static void m31765b(View view, ViewTreeObserver.OnDrawListener onDrawListener) {
        view.getViewTreeObserver().removeOnDrawListener(onDrawListener);
    }

    @Override // com.bumptech.glide.manager.InterfaceC8432i
    /* renamed from: a */
    public void mo31763a(Activity activity) {
        if (!this.f25996b && this.f25995a.add(activity)) {
            View decorView = activity.getWindow().getDecorView();
            decorView.getViewTreeObserver().addOnDrawListener(new a(decorView));
        }
    }
}
