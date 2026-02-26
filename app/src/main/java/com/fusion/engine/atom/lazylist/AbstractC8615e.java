package com.fusion.engine.atom.lazylist;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.View;
import androidx.core.view.ViewGroupKt;
import androidx.recyclerview.widget.RecyclerView;
import com.fusion.AbstractC8786j;
import com.fusion.engine.atom.lazylist.LazyListAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* renamed from: com.fusion.engine.atom.lazylist.e */
/* loaded from: classes.dex */
public abstract class AbstractC8615e extends RecyclerView implements InterfaceC8616f {

    /* renamed from: Y0 */
    public String f26738Y0;

    /* renamed from: Z0 */
    public String f26739Z0;

    /* renamed from: a1 */
    public C8620j f26740a1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC8615e(Context context, boolean z11) {
        super(new ContextThemeWrapper(context, z11 ? AbstractC8786j.f27187b : AbstractC8786j.f27186a));
        Intrinsics.checkNotNullParameter(context, "context");
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
    }

    /* renamed from: J1 */
    public final void m32678J1() {
    }

    @Nullable
    public final C8620j getListener$fusion_engine_release() {
        return this.f26740a1;
    }

    @Nullable
    public final String getScrollEventKey() {
        return this.f26739Z0;
    }

    @Nullable
    public final String getScrollSubscriptionKey() {
        return this.f26738Y0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        for (View view : ViewGroupKt.m7411a(this)) {
            if (view instanceof LazyListAdapter.CellWrapperLayout) {
                ((LazyListAdapter.CellWrapperLayout) view).m32663g(false);
            }
        }
        m32678J1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public void removeDetachedView(View view, boolean z11) {
        if (view instanceof LazyListAdapter.CellWrapperLayout) {
            ((LazyListAdapter.CellWrapperLayout) view).m32663g(false);
        }
        super.removeDetachedView(view, z11);
    }

    public final void setListener$fusion_engine_release(@Nullable C8620j c8620j) {
        this.f26740a1 = c8620j;
    }

    public final void setScrollEventKey(@Nullable String str) {
        this.f26739Z0 = str;
    }

    public final void setScrollSubscriptionKey(@Nullable String str) {
        this.f26738Y0 = str;
    }
}
