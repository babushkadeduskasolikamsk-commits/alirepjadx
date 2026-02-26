package com.fusion.engine.utils;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewGroupKt;
import androidx.recyclerview.widget.RecyclerView;
import com.fusion.engine.atom.lazylist.LazyListAdapter;
import com.fusion.engine.render.AbstractC8653a;
import com.fusion.nodes.attribute.C8818h;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes4.dex */
public abstract class TestIdsGenerationUtilsKt {
    /* renamed from: a */
    public static final List m32789a(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{"-"}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit$default) {
            if (TextUtils.isDigitsOnly((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (((String) obj2).length() > 0) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(Integer.valueOf(Integer.parseInt((String) it.next())));
        }
        return CollectionsKt.toMutableList((Collection) arrayList3);
    }

    /* renamed from: b */
    public static final void m32790b(ViewGroup viewGroup) {
        List listEmptyList;
        AbstractC8853p.f fVarMo33039q;
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        int i11 = 0;
        for (Object obj : SequencesKt.filter(ViewGroupKt.m7411a(viewGroup), new Function1<View, Boolean>() { // from class: com.fusion.engine.utils.TestIdsGenerationUtilsKt$updateTestIdentifiers$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull View it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(AbstractC8653a.m32787a(it) != null);
            }
        })) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            View view = (View) obj;
            String strM32819a = AbstractC8671o.m32819a(viewGroup);
            if (strM32819a == null || (listEmptyList = m32789a(strM32819a)) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            String str = (listEmptyList.isEmpty() ? "" : CollectionsKt.joinToString$default(listEmptyList, "-", null, null, 0, null, null, 62, null) + "-") + i11 + "-" + AbstractC8653a.m32788b(view).m33358f();
            AbstractC8853p abstractC8853pM32787a = AbstractC8653a.m32787a(view);
            InterfaceC8816f interfaceC8816fM33396i = (abstractC8853pM32787a == null || (fVarMo33039q = abstractC8853pM32787a.mo33039q()) == null) ? null : fVarMo33039q.m33396i();
            C8818h c8818h = C8818h.f27344a;
            Intrinsics.checkNotNull(c8818h, "null cannot be cast to non-null type com.fusion.nodes.attribute.FusionAttribute<*>");
            if (Intrinsics.areEqual(interfaceC8816fM33396i, c8818h)) {
                AbstractC8671o.m32820b(view, str);
            }
            if (view instanceof ViewGroup) {
                m32790b((ViewGroup) view);
            }
            i11 = i12;
        }
    }

    /* renamed from: c */
    public static final void m32791c(ViewGroup viewGroup, List positionInParents) {
        List mutableList;
        AbstractC8853p.f fVarMo33039q;
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(positionInParents, "positionInParents");
        int i11 = 0;
        for (Object obj : SequencesKt.filter(ViewGroupKt.m7411a(viewGroup), new Function1<View, Boolean>() { // from class: com.fusion.engine.utils.TestIdsGenerationUtilsKt$updateTestIdentifiers$3
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull View it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(AbstractC8653a.m32787a(it) != null);
            }
        })) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            View view = (View) obj;
            if (viewGroup instanceof RecyclerView) {
                mutableList = CollectionsKt.toMutableList((Collection) positionInParents);
                mutableList.add(Integer.valueOf(((RecyclerView) viewGroup).m11840l0(view)));
            } else if (viewGroup instanceof LazyListAdapter.CellWrapperLayout) {
                mutableList = positionInParents;
            } else {
                List mutableList2 = CollectionsKt.toMutableList((Collection) positionInParents);
                mutableList2.add(Integer.valueOf(i11));
                mutableList = mutableList2;
            }
            InterfaceC8816f interfaceC8816fM33396i = null;
            String strJoinToString$default = CollectionsKt.joinToString$default(mutableList, "-", null, null, 0, null, null, 62, null);
            String strM33358f = AbstractC8653a.m32788b(view).m33358f();
            String str = strM33358f != null ? strJoinToString$default + "-" + strM33358f : null;
            AbstractC8853p abstractC8853pM32787a = AbstractC8653a.m32787a(view);
            if (abstractC8853pM32787a != null && (fVarMo33039q = abstractC8853pM32787a.mo33039q()) != null) {
                interfaceC8816fM33396i = fVarMo33039q.m33396i();
            }
            C8818h c8818h = C8818h.f27344a;
            Intrinsics.checkNotNull(c8818h, "null cannot be cast to non-null type com.fusion.nodes.attribute.FusionAttribute<*>");
            if (Intrinsics.areEqual(interfaceC8816fM33396i, c8818h)) {
                AbstractC8671o.m32820b(view, str);
            }
            if (view instanceof ViewGroup) {
                m32791c((ViewGroup) view, mutableList);
            }
            i11 = i12;
        }
    }
}
