package com.aliexpress.aer.home.fusion.tabs;

import android.content.Context;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.Keep;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewGroupKt;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.adapter.InterfaceC2851a;
import b40.AbstractC3287a;
import com.aliexpress.aer.home.fusion.tabs.HomeTabs;
import com.fusion.engine.FusionView;
import com.fusion.engine.atom.lazylist.C8614d;
import com.fusion.engine.atom.lazylist.LazyListAdapter;
import com.fusion.engine.render.ViewRendering;
import com.fusion.nodes.standard.C8844g;
import com.fusion.nodes.standard.C8846i;
import com.taobao.accs.common.Constants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlinx.parcelize.Parcelize;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kw.AbstractC18807q;
import l90.C18899c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p310iw.C16874b;
import q40.C20364a;
import uy.C22302f;
import va0.AbstractC22443a;
import va0.AbstractC22454i;

/* loaded from: classes.dex */
public final class HomeTabs extends ViewRendering {

    /* renamed from: d */
    public static final HomeTabs f18948d = new HomeTabs();

    public static final class Adapter extends LazyListAdapter implements InterfaceC2851a {

        /* renamed from: l */
        public final RecyclerView f18949l;

        /* renamed from: m */
        public Map f18950m;

        @Parcelize
        @Keep
        @Metadata(m57990d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0083\b\u0018\u00002\u00020\u0001B!\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00050\u0003HÆ\u0003J%\u0010\u000b\u001a\u00020\u00002\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00050\u0003HÆ\u0001J\u0006\u0010\f\u001a\u00020\u0004J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0004R#\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0019"}, m57991d2 = {"Lcom/aliexpress/aer/home/fusion/tabs/HomeTabs$Adapter$PagerChildSavedState;", "Landroid/os/Parcelable;", "childStates", "", "", "Landroid/util/SparseArray;", "<init>", "(Ljava/util/Map;)V", "getChildStates", "()Ljava/util/Map;", "component1", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", Constants.KEY_FLAGS, "module-aer-home-fusion_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        /* loaded from: classes4.dex */
        public static final /* data */ class PagerChildSavedState implements Parcelable {

            @NotNull
            public static final Parcelable.Creator<PagerChildSavedState> CREATOR = new C5534a();

            @NotNull
            private final Map<Integer, SparseArray<Parcelable>> childStates;

            /* renamed from: com.aliexpress.aer.home.fusion.tabs.HomeTabs$Adapter$PagerChildSavedState$a */
            public static final class C5534a implements Parcelable.Creator {
                @Override // android.os.Parcelable.Creator
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final PagerChildSavedState createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    int i11 = parcel.readInt();
                    LinkedHashMap linkedHashMap = new LinkedHashMap(i11);
                    for (int i12 = 0; i12 != i11; i12++) {
                        Integer numValueOf = Integer.valueOf(parcel.readInt());
                        int i13 = parcel.readInt();
                        SparseArray sparseArray = new SparseArray(i13);
                        while (i13 != 0) {
                            sparseArray.put(parcel.readInt(), parcel.readParcelable(PagerChildSavedState.class.getClassLoader()));
                            i13--;
                        }
                        linkedHashMap.put(numValueOf, sparseArray);
                    }
                    return new PagerChildSavedState(linkedHashMap);
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public final PagerChildSavedState[] newArray(int i11) {
                    return new PagerChildSavedState[i11];
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public PagerChildSavedState(@NotNull Map<Integer, ? extends SparseArray<Parcelable>> childStates) {
                Intrinsics.checkNotNullParameter(childStates, "childStates");
                this.childStates = childStates;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ PagerChildSavedState copy$default(PagerChildSavedState pagerChildSavedState, Map map, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    map = pagerChildSavedState.childStates;
                }
                return pagerChildSavedState.copy(map);
            }

            @NotNull
            public final Map<Integer, SparseArray<Parcelable>> component1() {
                return this.childStates;
            }

            @NotNull
            public final PagerChildSavedState copy(@NotNull Map<Integer, ? extends SparseArray<Parcelable>> childStates) {
                Intrinsics.checkNotNullParameter(childStates, "childStates");
                return new PagerChildSavedState(childStates);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PagerChildSavedState) && Intrinsics.areEqual(this.childStates, ((PagerChildSavedState) other).childStates);
            }

            @NotNull
            public final Map<Integer, SparseArray<Parcelable>> getChildStates() {
                return this.childStates;
            }

            public int hashCode() {
                return this.childStates.hashCode();
            }

            @NotNull
            public String toString() {
                return "PagerChildSavedState(childStates=" + this.childStates + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(@NotNull Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                Map<Integer, SparseArray<Parcelable>> map = this.childStates;
                dest.writeInt(map.size());
                for (Map.Entry<Integer, SparseArray<Parcelable>> entry : map.entrySet()) {
                    dest.writeInt(entry.getKey().intValue());
                    SparseArray<Parcelable> value = entry.getValue();
                    int size = value.size();
                    dest.writeInt(size);
                    for (int i11 = 0; i11 != size; i11++) {
                        dest.writeInt(value.keyAt(i11));
                        dest.writeParcelable(value.valueAt(i11), flags);
                    }
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Adapter(RecyclerView view, FusionView fusionView, View lazyListView, C18899c lazyListNode) {
            super(view, fusionView, lazyListNode.m33360h(), lazyListView, lazyListNode);
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(fusionView, "fusionView");
            Intrinsics.checkNotNullParameter(lazyListView, "lazyListView");
            Intrinsics.checkNotNullParameter(lazyListNode, "lazyListNode");
            this.f18949l = view;
            this.f18950m = new LinkedHashMap();
        }

        /* renamed from: Y */
        public static final Pair m22320Y(int i11, View child) {
            Intrinsics.checkNotNullParameter(child, "child");
            Integer numValueOf = Integer.valueOf(i11);
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            child.saveHierarchyState(sparseArray);
            return TuplesKt.m57998to(numValueOf, sparseArray);
        }

        @Override // com.fusion.engine.atom.lazylist.LazyListAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: T */
        public void mo11669C(LazyListAdapter.C8609b holder) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            super.mo11669C(holder);
            SparseArray<Parcelable> sparseArray = (SparseArray) this.f18950m.remove(Integer.valueOf(holder.m12110j()));
            if (sparseArray != null) {
                try {
                    holder.f9228a.restoreHierarchyState(sparseArray);
                    Unit unit = Unit.INSTANCE;
                } catch (Exception e11) {
                    String str = "Could not restore state, position: " + holder.m12110j() + ", item type: " + holder.f9228a.getClass().getName() + ", attached to parent: " + (holder.f9228a.getParent() != null);
                    AbstractC3287a.m14929a(C20364a.f59966a).m68743e(new Throwable(str, e11));
                    Log.e("HomeTabs", str, e11);
                }
            }
        }

        @Override // androidx.viewpager2.adapter.InterfaceC2851a
        /* renamed from: a */
        public Parcelable mo13480a() {
            return Build.VERSION.SDK_INT < 24 ? new Bundle() : new PagerChildSavedState(MapsKt.toMap(SequencesKt.mapIndexed(ViewGroupKt.m7411a(this.f18949l), new Function2() { // from class: com.aliexpress.aer.home.fusion.tabs.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HomeTabs.Adapter.m22320Y(((Integer) obj).intValue(), (View) obj2);
                }
            })));
        }

        @Override // androidx.viewpager2.adapter.InterfaceC2851a
        /* renamed from: b */
        public void mo13481b(Parcelable savedState) {
            Intrinsics.checkNotNullParameter(savedState, "savedState");
            if (savedState instanceof PagerChildSavedState) {
                this.f18950m = MapsKt.toMutableMap(((PagerChildSavedState) savedState).getChildStates());
            }
        }
    }

    /* renamed from: com.aliexpress.aer.home.fusion.tabs.HomeTabs$a */
    public static final class ViewOnAttachStateChangeListenerC5535a implements View.OnAttachStateChangeListener {

        /* renamed from: a */
        public final /* synthetic */ View f18951a;

        /* renamed from: b */
        public final /* synthetic */ C5542g f18952b;

        /* renamed from: c */
        public final /* synthetic */ C18899c f18953c;

        public ViewOnAttachStateChangeListenerC5535a(View view, C5542g c5542g, C18899c c18899c) {
            this.f18951a = view;
            this.f18952b = c5542g;
            this.f18953c = c18899c;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f18951a.removeOnAttachStateChangeListener(this);
            C16874b atomStateController = this.f18952b.getAtomStateController();
            if (atomStateController != null) {
                this.f18953c.m33354a(atomStateController);
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* renamed from: S */
    public static final Unit m22312S(C18899c c18899c, int i11, float f11) {
        C22302f c22302fM60755R = c18899c.m60755R();
        if (c22302fM60755R != null) {
            Map mapCreateMapBuilder = MapsKt.createMapBuilder();
            mapCreateMapBuilder.put("itemPosition", Integer.valueOf(i11));
            mapCreateMapBuilder.put("offset", Float.valueOf(f11));
            c22302fM60755R.m71180c(MapsKt.build(mapCreateMapBuilder));
        }
        return Unit.INSTANCE;
    }

    /* renamed from: W */
    public static final StateListDrawable m22313W() {
        return C5543h.f18971a.m22332a();
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public void mo22294A(C5542g view, final C18899c node) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        super.mo22294A(view, node);
        view.setOnPageScrolled(new Function2() { // from class: com.aliexpress.aer.home.fusion.tabs.b
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return HomeTabs.m22312S(node, ((Integer) obj).intValue(), ((Float) obj2).floatValue());
            }
        });
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: T, reason: merged with bridge method [inline-methods] */
    public C5542g mo22295B(FusionView fusionView, C18899c node) {
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        Intrinsics.checkNotNullParameter(node, "node");
        Context context = fusionView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C5542g c5542g = new C5542g(context);
        c5542g.setClipChildren(true);
        c5542g.setClipToOutline(true);
        c5542g.setAtomStateController(new C16874b(new C8614d(new WeakReference(c5542g.getRecyclerView())), 0));
        c5542g.setHomeTabsNode(node);
        c5542g.m22331e();
        return c5542g;
    }

    /* renamed from: U */
    public final List m22316U(C18899c c18899c) {
        List listM33309f;
        C8844g c8844g = (C8844g) CollectionsKt.firstOrNull(((C8846i) c18899c.mo33216H().getValue()).m33329k());
        if (c8844g == null || (listM33309f = c8844g.m33309f()) == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM33309f) {
            String strM60513h = AbstractC18807q.m60513h(obj);
            if (strM60513h != null) {
                JsonElement jsonElement = (JsonElement) AbstractC22454i.m71709l(AbstractC22443a.f66721d.m71661h(strM60513h)).get("props");
                JsonObject jsonObjectM71709l = jsonElement != null ? AbstractC22454i.m71709l(jsonElement) : null;
                objM60513h = jsonObjectM71709l != null ? (JsonElement) jsonObjectM71709l.get("tabName") : null;
                if (objM60513h == null || (objM60513h = AbstractC18807q.m60513h(objM60513h)) == null) {
                    objM60513h = AbstractC18807q.m60513h(obj);
                }
            }
            if (objM60513h != null) {
                arrayList.add(objM60513h);
            }
        }
        return arrayList;
    }

    /* renamed from: V */
    public final void m22317V(C5542g c5542g, FusionView fusionView, C18899c c18899c) {
        RecyclerView recyclerView = c5542g.getRecyclerView();
        if (recyclerView == null) {
            return;
        }
        if (c5542g.getAtomStateController() == null) {
            c5542g.setAtomStateController(new C16874b(new C8614d(new WeakReference(recyclerView)), 0));
        }
        RecyclerView.Adapter adapter = c5542g.getAdapter();
        Adapter adapter2 = adapter instanceof Adapter ? (Adapter) adapter : null;
        if (adapter2 == null) {
            adapter2 = new Adapter(recyclerView, fusionView, c5542g, c18899c);
        }
        if (adapter2 != c5542g.getAdapter()) {
            c5542g.setAdapter(adapter2);
        }
        if (c18899c.mo33216H().mo33159c()) {
            adapter2.m32655W((C8846i) c18899c.mo33216H().getValue());
        }
        if (c18899c.mo33216H().mo33159c()) {
            List<String> listM22316U = m22316U(c18899c);
            c5542g.setTabBackground(new Function0() { // from class: com.aliexpress.aer.home.fusion.tabs.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HomeTabs.m22313W();
                }
            });
            c5542g.setTabs(listM22316U);
        }
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: X, reason: merged with bridge method [inline-methods] */
    public void mo32580V(C5542g view, C18899c node, FusionView fusionView) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        super.mo32580V(view, node, fusionView);
        if (ViewCompat.m7254c0(view)) {
            C16874b atomStateController = view.getAtomStateController();
            if (atomStateController != null) {
                node.m33354a(atomStateController);
            }
        } else {
            view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC5535a(view, view, node));
        }
        m22317V(view, fusionView, node);
    }
}
