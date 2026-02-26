package com.aliexpress.aer.core.navigation.presenter.impl;

import android.os.Bundle;
import androidx.core.util.InterfaceC1607b;
import androidx.fragment.app.Fragment;
import com.aliexpress.aer.core.navigation.AbstractC5127b;
import com.aliexpress.aer.core.navigation.AbstractC5128c;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import rd0.C20766f;

@Metadata(m57990d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR#\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000e0\r8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0017\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m57991d2 = {"Lcom/aliexpress/aer/core/navigation/presenter/impl/d;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "o3", "(Landroid/os/Bundle;)V", "", "hidden", "y3", "(Z)V", "", "Landroidx/core/util/b;", "t0", "Ljava/util/Set;", "N4", "()Ljava/util/Set;", "hiddenChangedListeners", "", "M4", "()I", "containerId", "core-navigation_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nBackstackFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BackstackFragment.kt\ncom/aliexpress/aer/core/navigation/presenter/impl/BackstackFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,30:1\n1869#2,2:31\n*S KotlinDebug\n*F\n+ 1 BackstackFragment.kt\ncom/aliexpress/aer/core/navigation/presenter/impl/BackstackFragment\n*L\n27#1:31,2\n*E\n"})
/* renamed from: com.aliexpress.aer.core.navigation.presenter.impl.d */
/* loaded from: classes.dex */
public final class C5159d extends Fragment {

    /* renamed from: t0, reason: from kotlin metadata */
    public final Set hiddenChangedListeners;

    public C5159d() {
        super(AbstractC5128c.f17901a);
        this.hiddenChangedListeners = new LinkedHashSet();
    }

    /* renamed from: M4 */
    public final int m21079M4() {
        return AbstractC5127b.f17899a;
    }

    /* renamed from: N4, reason: from getter */
    public final Set getHiddenChangedListeners() {
        return this.hiddenChangedListeners;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle savedInstanceState) {
        super.mo791o3(savedInstanceState);
        C20766f.f61365a.m66501e(this);
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: y3 */
    public void mo9638y3(boolean hidden) {
        super.mo9638y3(hidden);
        Iterator it = this.hiddenChangedListeners.iterator();
        while (it.hasNext()) {
            ((InterfaceC1607b) it.next()).accept(Boolean.valueOf(hidden));
        }
    }
}
