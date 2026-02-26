package ru.aliexpress.mobile.performance;

import android.view.View;
import android.view.Window;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ru.aliexpress.mobile.performance.u */
/* loaded from: classes6.dex */
public final class C21016u implements InterfaceC21017v {

    /* renamed from: a */
    public boolean f62343a;

    /* renamed from: b */
    public List f62344b = CollectionsKt.emptyList();

    @Override // ru.aliexpress.mobile.performance.InterfaceC21017v
    /* renamed from: a */
    public void mo67229a(boolean z11) {
    }

    @Override // ru.aliexpress.mobile.performance.InterfaceC21017v
    /* renamed from: b */
    public void mo67230b(List list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.f62344b = list;
    }

    @Override // ru.aliexpress.mobile.performance.InterfaceC21017v
    /* renamed from: c */
    public List mo67231c() {
        return this.f62344b;
    }

    @Override // ru.aliexpress.mobile.performance.InterfaceC21017v
    /* renamed from: d */
    public void mo67232d() {
    }

    @Override // ru.aliexpress.mobile.performance.InterfaceC21017v
    /* renamed from: e */
    public void mo67233e() {
    }

    @Override // ru.aliexpress.mobile.performance.InterfaceC21017v
    /* renamed from: f */
    public void mo67234f(View view, Window window) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(window, "window");
    }

    @Override // ru.aliexpress.mobile.performance.InterfaceC21017v
    /* renamed from: g */
    public void mo67235g(String group, int i11, boolean z11) {
        Intrinsics.checkNotNullParameter(group, "group");
    }

    @Override // ru.aliexpress.mobile.performance.InterfaceC21017v
    /* renamed from: h */
    public void mo67236h() {
    }

    @Override // ru.aliexpress.mobile.performance.InterfaceC21017v
    /* renamed from: i */
    public void mo67237i() {
    }

    @Override // ru.aliexpress.mobile.performance.InterfaceC21017v
    /* renamed from: j */
    public InterfaceC21004l mo67238j(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return C21015t.f62342a;
    }

    @Override // ru.aliexpress.mobile.performance.InterfaceC21017v
    public void setEnabled(boolean z11) {
        this.f62343a = z11;
    }
}
