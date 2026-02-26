package fusion.p228ds.parser.node.old;

import com.aliexpress.module.share.service.ShareConstants;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import uy.C22302f;

/* renamed from: fusion.ds.parser.node.old.d */
/* loaded from: classes4.dex */
public final class C14635d extends AbstractC8853p {

    /* renamed from: g */
    public final AbstractC8853p.f f43390g;

    /* renamed from: h */
    public final AbstractC8853p.a f43391h;

    /* renamed from: i */
    public final AbstractC8853p.e f43392i;

    /* renamed from: j */
    public final InterfaceC8816f f43393j;

    /* renamed from: k */
    public final InterfaceC8816f f43394k;

    /* renamed from: l */
    public final InterfaceC8816f f43395l;

    /* renamed from: m */
    public final InterfaceC8816f f43396m;

    /* renamed from: n */
    public final InterfaceC8816f f43397n;

    /* renamed from: o */
    public final InterfaceC8816f f43398o;

    /* renamed from: p */
    public final C22302f f43399p;

    /* renamed from: q */
    public final String f43400q;

    /* renamed from: fusion.ds.parser.node.old.d$a */
    public static final class a {

        /* renamed from: b */
        public static final C23719a f43401b = new C23719a(null);

        /* renamed from: a */
        public final String f43402a;

        /* renamed from: fusion.ds.parser.node.old.d$a$a, reason: collision with other inner class name */
        public static final class C23719a {
            public /* synthetic */ C23719a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final List m51541a(Object obj) {
                ArrayList arrayList = new ArrayList();
                List list = obj instanceof List ? (List) obj : null;
                if (list == null) {
                    return null;
                }
                for (Object obj2 : list) {
                    Map map = obj2 instanceof Map ? (Map) obj2 : null;
                    if (map != null) {
                        arrayList.add(new a(AbstractC18807q.m60513h(map.get(ShareConstants.SHARE_TITLE))));
                    }
                }
                return arrayList;
            }

            public C23719a() {
            }
        }

        public a(String str) {
            this.f43402a = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.areEqual(this.f43402a, ((a) obj).f43402a);
        }

        public int hashCode() {
            String str = this.f43402a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "Item(title=" + this.f43402a + ")";
        }
    }

    public C14635d(AbstractC8853p.f viewAttributes, AbstractC8853p.a layoutAttributes, AbstractC8853p.e tapAttributes, InterfaceC8816f selectedTextConfig, InterfaceC8816f textConfig, InterfaceC8816f selectionBorderColor, InterfaceC8816f borderColor, InterfaceC8816f items, InterfaceC8816f selectedTabIndex, C22302f c22302f) {
        Intrinsics.checkNotNullParameter(viewAttributes, "viewAttributes");
        Intrinsics.checkNotNullParameter(layoutAttributes, "layoutAttributes");
        Intrinsics.checkNotNullParameter(tapAttributes, "tapAttributes");
        Intrinsics.checkNotNullParameter(selectedTextConfig, "selectedTextConfig");
        Intrinsics.checkNotNullParameter(textConfig, "textConfig");
        Intrinsics.checkNotNullParameter(selectionBorderColor, "selectionBorderColor");
        Intrinsics.checkNotNullParameter(borderColor, "borderColor");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(selectedTabIndex, "selectedTabIndex");
        this.f43390g = viewAttributes;
        this.f43391h = layoutAttributes;
        this.f43392i = tapAttributes;
        this.f43393j = selectedTextConfig;
        this.f43394k = textConfig;
        this.f43395l = selectionBorderColor;
        this.f43396m = borderColor;
        this.f43397n = items;
        this.f43398o = selectedTabIndex;
        this.f43399p = c22302f;
        this.f43400q = "TabRow";
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: d */
    public String mo33036d() {
        return this.f43400q;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14635d)) {
            return false;
        }
        C14635d c14635d = (C14635d) obj;
        return Intrinsics.areEqual(this.f43390g, c14635d.f43390g) && Intrinsics.areEqual(this.f43391h, c14635d.f43391h) && Intrinsics.areEqual(this.f43392i, c14635d.f43392i) && Intrinsics.areEqual(this.f43393j, c14635d.f43393j) && Intrinsics.areEqual(this.f43394k, c14635d.f43394k) && Intrinsics.areEqual(this.f43395l, c14635d.f43395l) && Intrinsics.areEqual(this.f43396m, c14635d.f43396m) && Intrinsics.areEqual(this.f43397n, c14635d.f43397n) && Intrinsics.areEqual(this.f43398o, c14635d.f43398o) && Intrinsics.areEqual(this.f43399p, c14635d.f43399p);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((this.f43390g.hashCode() * 31) + this.f43391h.hashCode()) * 31) + this.f43392i.hashCode()) * 31) + this.f43393j.hashCode()) * 31) + this.f43394k.hashCode()) * 31) + this.f43395l.hashCode()) * 31) + this.f43396m.hashCode()) * 31) + this.f43397n.hashCode()) * 31) + this.f43398o.hashCode()) * 31;
        C22302f c22302f = this.f43399p;
        return iHashCode + (c22302f == null ? 0 : c22302f.hashCode());
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: j */
    public AbstractC8853p.a mo33037j() {
        return this.f43391h;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: n */
    public AbstractC8853p.e mo33038n() {
        return this.f43392i;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: q */
    public AbstractC8853p.f mo33039q() {
        return this.f43390g;
    }

    public String toString() {
        return "TabRowNode(viewAttributes=" + this.f43390g + ", layoutAttributes=" + this.f43391h + ", tapAttributes=" + this.f43392i + ", selectedTextConfig=" + this.f43393j + ", textConfig=" + this.f43394k + ", selectionBorderColor=" + this.f43395l + ", borderColor=" + this.f43396m + ", items=" + this.f43397n + ", selectedTabIndex=" + this.f43398o + ", onSelectedTabChange=" + this.f43399p + ")";
    }
}
