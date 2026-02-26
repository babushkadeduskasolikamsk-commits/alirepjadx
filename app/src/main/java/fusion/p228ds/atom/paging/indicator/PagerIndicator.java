package fusion.p228ds.atom.paging.indicator;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import fusion.p228ds.atom.paging.C14616e;
import fusion.p228ds.atom.paging.InterfaceC14613b;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\b&\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006H&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\rJ\u001f\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010\u001d\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u00192\u0006\u0010\u001a\u001a\u00028\u00002\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001f\u0010 R\"\u0010%\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010\rR\u001c\u0010'\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010&R\u001c\u0010*\u001a\u00020\u00068&@&X¦\u000e¢\u0006\f\u001a\u0004\b(\u0010#\"\u0004\b)\u0010\rR\u001c\u0010-\u001a\u00020\u00068&@&X¦\u000e¢\u0006\f\u001a\u0004\b+\u0010#\"\u0004\b,\u0010\r¨\u0006."}, m57991d2 = {"Lfusion/ds/atom/paging/indicator/PagerIndicator;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "count", "", "setCount", "(I)V", "position", "setPagePosition", "page", "", "offset", "d", "(IF)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "a", "(Landroidx/recyclerview/widget/RecyclerView;)V", "T", "pager", "Lfusion/ds/atom/paging/b;", "attacher", "b", "(Ljava/lang/Object;Lfusion/ds/atom/paging/b;)V", "c", "()V", "I", "getItemCount", "()I", "setItemCount", "itemCount", "Lfusion/ds/atom/paging/b;", "currentAttacher", "getSecondaryColor", "setSecondaryColor", "secondaryColor", "getPrimaryColor", "setPrimaryColor", "primaryColor", "ds-fusion_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes3.dex */
public abstract class PagerIndicator extends View {

    /* renamed from: a, reason: from kotlin metadata */
    public int itemCount;

    /* renamed from: b, reason: from kotlin metadata */
    public InterfaceC14613b currentAttacher;

    public /* synthetic */ PagerIndicator(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* renamed from: a */
    public final void m51407a(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        mo51394b(recyclerView, new C14616e());
    }

    /* renamed from: b */
    public void mo51394b(Object pager, InterfaceC14613b attacher) {
        Intrinsics.checkNotNullParameter(attacher, "attacher");
        mo51395c();
        attacher.mo51358a(this, pager);
        this.currentAttacher = attacher;
    }

    /* renamed from: c */
    public void mo51395c() {
        InterfaceC14613b interfaceC14613b = this.currentAttacher;
        if (interfaceC14613b != null) {
            this.itemCount = -1;
            interfaceC14613b.mo51359b();
            this.currentAttacher = null;
        }
    }

    /* renamed from: d */
    public abstract void mo51396d(int page, float offset);

    public final int getItemCount() {
        return this.itemCount;
    }

    public abstract int getPrimaryColor();

    public abstract int getSecondaryColor();

    public abstract void setCount(int count);

    public final void setItemCount(int i11) {
        this.itemCount = i11;
    }

    public void setPagePosition(int position) {
        if (position != 0) {
            if (position < 0 || position >= this.itemCount) {
                throw new IndexOutOfBoundsException("Position must be [0, adapter.getItemCount()]");
            }
        }
    }

    public abstract void setPrimaryColor(int i11);

    public abstract void setSecondaryColor(int i11);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PagerIndicator(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
