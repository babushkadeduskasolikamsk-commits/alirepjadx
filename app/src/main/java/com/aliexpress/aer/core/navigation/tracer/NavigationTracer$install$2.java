package com.aliexpress.aer.core.navigation.tracer;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.app.InterfaceC1545s;
import androidx.core.util.InterfaceC1607b;
import com.aliexpress.aer.core.firebase.utils.AbstractC4882b;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import pd0.AbstractC20154c;
import pd0.InterfaceC20157f;
import pd0.InterfaceC20163l;
import ru.aliexpress.buyer.core.activity.CoreActivity;
import s30.C21415i;

/* loaded from: classes.dex */
public final class NavigationTracer$install$2 extends AbstractC20154c {

    @Metadata(m57990d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\u008a\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"com/aliexpress/aer/core/navigation/tracer/NavigationTracer$install$2.NotCoreActivityException", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Lcom/aliexpress/aer/core/navigation/tracer/NavigationTracer$install$2;Ljava/lang/String;)V", "core-navigation_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public final class NotCoreActivityException extends Exception {
        public NotCoreActivityException(String str) {
            super(str);
        }
    }

    /* renamed from: com.aliexpress.aer.core.navigation.tracer.NavigationTracer$install$2$a */
    public static final class C5181a implements InterfaceC20163l {

        /* renamed from: a */
        public final /* synthetic */ Activity f17998a;

        public C5181a(Activity activity) {
            this.f17998a = activity;
        }

        @Override // pd0.InterfaceC20163l
        /* renamed from: a */
        public void mo21091a(Intent intent) {
            InterfaceC20163l.a.m64615a(this, intent);
        }

        @Override // pd0.InterfaceC20163l
        /* renamed from: b */
        public void mo21092b(Intent intent) {
            Intrinsics.checkNotNullParameter(intent, "intent");
            NavigationTracer.m21110e(this.f17998a, intent);
            NavigationTracer.f17993a.m21128s(intent);
        }
    }

    /* renamed from: b */
    public static final void m21132b(Intent intent) {
        NavigationTracer navigationTracer = NavigationTracer.f17993a;
        Intrinsics.checkNotNull(intent);
        navigationTracer.m21128s(intent);
    }

    /* renamed from: c */
    public final void m21133c(Activity activity) {
        if (activity instanceof CoreActivity) {
            return;
        }
        activity.getClass();
        C21415i c21415iM68740b = C21415i.m68740b();
        Intrinsics.checkNotNullExpressionValue(c21415iM68740b, "getInstance(...)");
        AbstractC4882b.m20318f(c21415iM68740b, new NotCoreActivityException(activity.getClass().getName()), null, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // pd0.AbstractC20154c, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        m21133c(activity);
        NavigationTracer navigationTracer = NavigationTracer.f17993a;
        Intent intent = activity.getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        navigationTracer.m21128s(intent);
        InterfaceC1545s interfaceC1545s = activity instanceof InterfaceC1545s ? (InterfaceC1545s) activity : null;
        if (interfaceC1545s != null) {
            interfaceC1545s.mo1130M(new InterfaceC1607b() { // from class: com.aliexpress.aer.core.navigation.tracer.a
                @Override // androidx.core.util.InterfaceC1607b
                public final void accept(Object obj) {
                    NavigationTracer$install$2.m21132b((Intent) obj);
                }
            });
        }
        InterfaceC20157f interfaceC20157f = activity instanceof InterfaceC20157f ? (InterfaceC20157f) activity : null;
        if (interfaceC20157f != null) {
            interfaceC20157f.mo29106S(new C5181a(activity));
        }
    }

    @Override // pd0.AbstractC20154c, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.onActivityDestroyed(activity);
        NavigationTracer.f17995c.remove(activity);
    }

    @Override // pd0.AbstractC20154c, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.onActivityPostCreated(activity, bundle);
        if (activity.isFinishing() || NavigationTracer.f17995c.contains(activity)) {
            return;
        }
        NavigationTracer.m21115m(activity);
    }

    @Override // pd0.AbstractC20154c, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.onActivityStopped(activity);
        if (activity.isFinishing() && NavigationTracer.f17995c.contains(activity)) {
            CollectionsKt.removeAll((Collection) NavigationTracer.f17995c, (Iterable) NavigationTracer.f17995c);
        }
    }
}
