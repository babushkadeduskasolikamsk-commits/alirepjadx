package fusion.p228ds.atom;

import android.R;
import android.content.Context;
import android.view.View;
import fusion.p228ds.parser.node.old.CheckboxNode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wd0.AbstractC22733a;

/* renamed from: fusion.ds.atom.c */
/* loaded from: classes4.dex */
public final class C14594c extends View {

    /* renamed from: b */
    public static final a f43120b = new a(null);

    /* renamed from: c */
    public static final int[] f43121c = {R.attr.state_checked};

    /* renamed from: d */
    public static final int[] f43122d = {AbstractC22733a.f67538a};

    /* renamed from: a */
    public CheckboxNode.IsChecked f43123a;

    /* renamed from: fusion.ds.atom.c$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: fusion.ds.atom.c$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f43124a;

        static {
            int[] iArr = new int[CheckboxNode.IsChecked.values().length];
            try {
                iArr[CheckboxNode.IsChecked.Yes.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CheckboxNode.IsChecked.Partly.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CheckboxNode.IsChecked.f43299No.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f43124a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14594c(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f43123a = CheckboxNode.IsChecked.f43299No;
    }

    @Override // android.view.View
    public int[] onCreateDrawableState(int i11) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i11 + 1);
        int i12 = b.f43124a[this.f43123a.ordinal()];
        if (i12 == 1) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f43121c);
        } else if (i12 == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f43122d);
        }
        Intrinsics.checkNotNull(iArrOnCreateDrawableState);
        return iArrOnCreateDrawableState;
    }

    public final void setChecked(@NotNull CheckboxNode.IsChecked value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f43123a = value;
        refreshDrawableState();
    }
}
