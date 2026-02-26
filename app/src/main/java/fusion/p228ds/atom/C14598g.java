package fusion.p228ds.atom;

import android.R;
import android.content.Context;
import android.view.View;
import fusion.p228ds.parser.node.old.RadioButtonNode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* renamed from: fusion.ds.atom.g */
/* loaded from: classes4.dex */
public final class C14598g extends View {

    /* renamed from: b */
    public static final a f43130b = new a(null);

    /* renamed from: c */
    public static final int[] f43131c = {R.attr.state_checked};

    /* renamed from: a */
    public RadioButtonNode.IsChecked f43132a;

    /* renamed from: fusion.ds.atom.g$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: fusion.ds.atom.g$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f43133a;

        static {
            int[] iArr = new int[RadioButtonNode.IsChecked.values().length];
            try {
                iArr[RadioButtonNode.IsChecked.Yes.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RadioButtonNode.IsChecked.f43339No.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f43133a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14598g(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f43132a = RadioButtonNode.IsChecked.f43339No;
    }

    @Override // android.view.View
    public int[] onCreateDrawableState(int i11) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i11 + 1);
        if (b.f43133a[this.f43132a.ordinal()] == 1) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f43131c);
        }
        Intrinsics.checkNotNull(iArrOnCreateDrawableState);
        return iArrOnCreateDrawableState;
    }

    public final void setChecked(@NotNull RadioButtonNode.IsChecked value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f43132a = value;
        refreshDrawableState();
    }
}
