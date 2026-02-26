package fusion.p228ds.atom.laimonFresh;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.AttrRes;
import fusion.p228ds.parser.node.laimonFresh.LFCheckboxNode;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wd0.AbstractC22733a;

@Metadata(m57990d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 \u00162\u00020\u0001:\u0001\u0010B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\f\u0010\rR*\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m57991d2 = {"Lfusion/ds/atom/laimonFresh/CheckView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "extraSpace", "", "onCreateDrawableState", "(I)[I", "Lfusion/ds/parser/node/laimonFresh/LFCheckboxNode$IsChecked;", "value", "a", "Lfusion/ds/parser/node/laimonFresh/LFCheckboxNode$IsChecked;", "isChecked", "()Lfusion/ds/parser/node/laimonFresh/LFCheckboxNode$IsChecked;", "setChecked", "(Lfusion/ds/parser/node/laimonFresh/LFCheckboxNode$IsChecked;)V", "b", "ds-fusion_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class CheckView extends View {

    /* renamed from: c */
    public static final int[] f43146c = {R.attr.state_checked};

    /* renamed from: d */
    public static final int[] f43147d = {AbstractC22733a.f67538a};

    /* renamed from: a, reason: from kotlin metadata */
    public LFCheckboxNode.IsChecked isChecked;

    /* renamed from: fusion.ds.atom.laimonFresh.CheckView$b */
    public /* synthetic */ class C14602b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f43149a;

        static {
            int[] iArr = new int[LFCheckboxNode.IsChecked.values().length];
            try {
                iArr[LFCheckboxNode.IsChecked.Yes.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LFCheckboxNode.IsChecked.Partly.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LFCheckboxNode.IsChecked.f43256No.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f43149a = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CheckView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    public int[] onCreateDrawableState(int extraSpace) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(extraSpace + 1);
        int i11 = C14602b.f43149a[this.isChecked.ordinal()];
        if (i11 == 1) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f43146c);
        } else if (i11 == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f43147d);
        }
        Intrinsics.checkNotNull(iArrOnCreateDrawableState);
        return iArrOnCreateDrawableState;
    }

    public final void setChecked(@NotNull LFCheckboxNode.IsChecked value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.isChecked = value;
        refreshDrawableState();
    }

    public /* synthetic */ CheckView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CheckView(@NotNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i11) {
        super(context, attributeSet, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        this.isChecked = LFCheckboxNode.IsChecked.f43256No;
    }
}
