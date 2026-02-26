package fusion.p228ds.atom.paging;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import fusion.p228ds.atom.paging.indicator.PagerIndicator;
import fusion.p228ds.parser.node.old.PagingRowNode;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes3.dex */
public final class PagingRowView extends LinearLayout {

    /* renamed from: a */
    public final Lazy f43164a;

    /* renamed from: b */
    public C14612a f43165b;

    /* renamed from: c */
    public PagingRowNode.PagingIndicatorAttributes.Position f43166c;

    /* renamed from: d */
    public PagerIndicator f43167d;

    /* renamed from: e */
    public final C14614c f43168e;

    /* renamed from: fusion.ds.atom.paging.PagingRowView$a */
    public /* synthetic */ class C14611a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f43169a;

        static {
            int[] iArr = new int[PagingRowNode.PagingIndicatorAttributes.Position.values().length];
            try {
                iArr[PagingRowNode.PagingIndicatorAttributes.Position.BOTTOM_INSIDE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PagingRowNode.PagingIndicatorAttributes.Position.TOP_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PagingRowNode.PagingIndicatorAttributes.Position.TOP_OUTSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PagingRowNode.PagingIndicatorAttributes.Position.BOTTOM_OUTSIDE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f43169a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PagingRowView(final Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f43164a = LazyKt.lazy(new Function0<FrameLayout>() { // from class: fusion.ds.atom.paging.PagingRowView$container$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final FrameLayout invoke() {
                FrameLayout frameLayout = new FrameLayout(context);
                this.setGravity(17);
                return frameLayout;
            }
        });
        this.f43166c = PagingRowNode.PagingIndicatorAttributes.Position.BOTTOM_OUTSIDE;
        this.f43168e = new C14614c(context, null, 2, null);
        setOrientation(1);
        setGravity(1);
        setClipChildren(false);
    }

    private final FrameLayout getContainer() {
        return (FrameLayout) this.f43164a.getValue();
    }

    /* renamed from: a */
    public final void m51354a(PagerIndicator indicator, PagingRowNode.PagingIndicatorAttributes.Position position) {
        Intrinsics.checkNotNullParameter(indicator, "indicator");
        indicator.mo51395c();
        removeAllViews();
        if (position == null) {
            position = PagingRowNode.PagingIndicatorAttributes.Position.BOTTOM_OUTSIDE;
        }
        this.f43166c = position;
        this.f43167d = indicator;
        int i11 = C14611a.f43169a[position.ordinal()];
        if (i11 == 1 || i11 == 2) {
            m51355b(indicator);
        } else if (i11 == 3 || i11 == 4) {
            m51356c(indicator);
        }
        indicator.m51407a(this.f43168e);
    }

    /* renamed from: b */
    public final void m51355b(PagerIndicator pagerIndicator) {
        int i11;
        int i12 = C14611a.f43169a[this.f43166c.ordinal()];
        if (i12 == 1) {
            i11 = 81;
        } else {
            if (i12 != 2) {
                throw new IllegalStateException("indicatorPosition should be TOP_INSIDE or BOTTOM_INSIDE");
            }
            i11 = 49;
        }
        pagerIndicator.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, i11));
        FrameLayout container = getContainer();
        C14614c c14614c = this.f43168e;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.f43168e.getLayoutParams());
        layoutParams.gravity = 17;
        Unit unit = Unit.INSTANCE;
        container.addView(c14614c, layoutParams);
        getContainer().addView(pagerIndicator);
        addView(getContainer(), new LinearLayout.LayoutParams(this.f43168e.getLayoutParams()));
    }

    /* renamed from: c */
    public final void m51356c(PagerIndicator pagerIndicator) {
        FrameLayout container = getContainer();
        View view = this.f43168e;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.f43168e.getLayoutParams());
        layoutParams.gravity = 17;
        Unit unit = Unit.INSTANCE;
        container.addView(view, layoutParams);
        int i11 = C14611a.f43169a[this.f43166c.ordinal()];
        if (i11 == 3) {
            addView(pagerIndicator);
            FrameLayout container2 = getContainer();
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, 0);
            layoutParams2.weight = 1.0f;
            addView(container2, layoutParams2);
            return;
        }
        if (i11 != 4) {
            throw new IllegalStateException("indicatorPosition should be TOP_OUTSIDE or BOTTOM_OUTSIDE");
        }
        FrameLayout container3 = getContainer();
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams3.weight = 1.0f;
        addView(container3, layoutParams3);
        addView(pagerIndicator);
    }

    @Nullable
    public final RecyclerView.Adapter getAdapter() {
        return this.f43168e.getAdapter();
    }

    @Nullable
    public final PagerIndicator getIndicator() {
        return this.f43167d;
    }

    @Nullable
    public final C14612a getListener$ds_fusion_release() {
        return this.f43165b;
    }

    @NotNull
    public final C14614c getRecyclerView() {
        return this.f43168e;
    }

    public final void setAdapter(@Nullable RecyclerView.Adapter adapter) {
        this.f43168e.setAdapter(adapter);
        PagerIndicator pagerIndicator = this.f43167d;
        if (pagerIndicator != null) {
            pagerIndicator.m51407a(this.f43168e);
        }
    }

    public final void setListener$ds_fusion_release(@Nullable C14612a c14612a) {
        this.f43165b = c14612a;
    }
}
