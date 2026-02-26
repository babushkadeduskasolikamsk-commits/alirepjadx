package com.aliexpress.aer.core.mixer.experimental.view.functions.system;

import android.os.Build;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p365kj.AbstractC17779c;
import p598s2.AbstractC21373b;

/* renamed from: com.aliexpress.aer.core.mixer.experimental.view.functions.system.a */
/* loaded from: classes.dex */
public abstract class AbstractC5055a {

    /* renamed from: b */
    public static final a f17813b = new a(null);

    /* renamed from: a */
    public final Fragment f17814a;

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.functions.system.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public AbstractC5055a(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.f17814a = fragment;
    }

    /* renamed from: b */
    public abstract void mo20893b(int i11);

    /* renamed from: d */
    public abstract int mo20894d();

    /* renamed from: e */
    public final void m20895e(int i11) {
        FragmentActivity fragmentActivityM9576d2 = this.f17814a.m9576d2();
        if (fragmentActivityM9576d2 == null) {
            return;
        }
        boolean z11 = (fragmentActivityM9576d2.getResources().getConfiguration().uiMode & 48) != 32;
        if (Build.VERSION.SDK_INT < mo20894d() && z11 && (AbstractC21373b.m68579d(i11) >= 0.8d || i11 == 0)) {
            i11 = AbstractC21373b.m68582g(ContextCompat.m6900d(fragmentActivityM9576d2, AbstractC17779c.f52799k), i11);
        }
        mo20893b(i11);
    }
}
