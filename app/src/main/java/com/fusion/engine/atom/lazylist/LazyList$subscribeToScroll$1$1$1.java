package com.fusion.engine.atom.lazylist;

import android.view.View;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.json.JsonElement;
import kw.AbstractC18807q;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\n¢\u0006\u0002\b\b"}, m57991d2 = {"<anonymous>", "", "TView", "Landroid/view/View;", "TNode", "Lcom/fusion/nodes/standard/LazyListNode;", "it", "Lkotlinx/serialization/json/JsonElement;", "invoke"}, m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class LazyList$subscribeToScroll$1$1$1 extends Lambda implements Function1<JsonElement, Unit> {
    final /* synthetic */ View $view;
    final /* synthetic */ LazyList this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyList$subscribeToScroll$1$1$1(LazyList lazyList, View view) {
        super(1);
        this.this$0 = lazyList;
        this.$view = view;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(JsonElement jsonElement) {
        invoke2(jsonElement);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull JsonElement it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Long lM60512g = AbstractC18807q.m60512g(it);
        if (lM60512g != null) {
            this.this$0.m32629V(this.$view).m11758B1((int) lM60512g.longValue());
        }
    }
}
