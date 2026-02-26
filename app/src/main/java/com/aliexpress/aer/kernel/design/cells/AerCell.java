package com.aliexpress.aer.kernel.design.cells;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.StringRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.TextViewCompat;
import com.aliexpress.aer.kernel.design.cells.AerCell;
import com.aliexpress.module.share.service.ShareConstants;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p365kj.AbstractC17782f;
import p365kj.AbstractC17783g;
import p365kj.AbstractC17785i;
import p365kj.AbstractC17786j;
import p675vf.AbstractC22494b;
import p675vf.InterfaceC22495c;

@Metadata(m57990d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\n \u000b*\u0004\u0018\u00010\n0\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\b\b\u0001\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0016\u001a\u00020\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J9\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR#\u0010%\u001a\n \u000b*\u0004\u0018\u00010 0 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R#\u0010(\u001a\n \u000b*\u0004\u0018\u00010 0 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\"\u001a\u0004\b'\u0010$R#\u0010-\u001a\n \u000b*\u0004\u0018\u00010)0)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\"\u001a\u0004\b+\u0010,¨\u0006."}, m57991d2 = {"Lcom/aliexpress/aer/kernel/design/cells/AerCell;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/view/View;", "kotlin.jvm.PlatformType", "H", "()Landroid/view/View;", "resource", "", "setTitle", "(I)V", "", "text", "setSubtitle", "(Ljava/lang/String;)V", "G", "(Landroid/util/AttributeSet;I)V", ShareConstants.SHARE_TITLE, "subtitle", "Landroid/graphics/drawable/Drawable;", "image", "titleTextAppearance", "subtitleTextAppearance", "I", "(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;II)V", "Landroid/widget/TextView;", "x", "Lkotlin/Lazy;", "getCellTitle", "()Landroid/widget/TextView;", "cellTitle", "y", "getCellSubtitle", "cellSubtitle", "Landroid/widget/ImageView;", "z", "getImageArrow", "()Landroid/widget/ImageView;", "imageArrow", "core-design_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class AerCell extends ConstraintLayout {

    /* renamed from: x, reason: from kotlin metadata */
    public final Lazy cellTitle;

    /* renamed from: y, reason: from kotlin metadata */
    public final Lazy cellSubtitle;

    /* renamed from: z, reason: from kotlin metadata */
    public final Lazy imageArrow;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AerCell(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* renamed from: D */
    public static final TextView m22467D(AerCell aerCell) {
        return (TextView) aerCell.findViewById(AbstractC17782f.f52921p);
    }

    /* renamed from: E */
    public static final TextView m22468E(AerCell aerCell) {
        return (TextView) aerCell.findViewById(AbstractC17782f.f52923q);
    }

    /* renamed from: F */
    public static final ImageView m22469F(AerCell aerCell) {
        return (ImageView) aerCell.findViewById(AbstractC17782f.f52884T);
    }

    /* renamed from: H */
    private final View m22470H() {
        return LayoutInflater.from(getContext()).inflate(AbstractC17783g.f52949b, (ViewGroup) this, true);
    }

    private final TextView getCellSubtitle() {
        return (TextView) this.cellSubtitle.getValue();
    }

    private final TextView getCellTitle() {
        return (TextView) this.cellTitle.getValue();
    }

    private final ImageView getImageArrow() {
        return (ImageView) this.imageArrow.getValue();
    }

    /* renamed from: G */
    public final void m22471G(AttributeSet attrs, int defStyleAttr) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int[] AerCell = AbstractC17786j.f53058g;
        Intrinsics.checkNotNullExpressionValue(AerCell, "AerCell");
        InterfaceC22495c interfaceC22495cM71792b = AbstractC22494b.m71792b(context, attrs, AerCell, defStyleAttr, 0);
        String string = interfaceC22495cM71792b.getString(AbstractC17786j.f53062i);
        String str = string == null ? "" : string;
        String string2 = interfaceC22495cM71792b.getString(AbstractC17786j.f53060h);
        m22472I(str, string2 == null ? "" : string2, interfaceC22495cM71792b.mo71784Q(AbstractC17786j.f53064j), interfaceC22495cM71792b.mo71787m1(AbstractC17786j.f53068l, AbstractC17785i.f53002c), interfaceC22495cM71792b.mo71787m1(AbstractC17786j.f53066k, AbstractC17785i.f53003d));
        interfaceC22495cM71792b.mo71786l();
    }

    /* renamed from: I */
    public final void m22472I(String title, String subtitle, Drawable image, int titleTextAppearance, int subtitleTextAppearance) {
        getCellTitle().setText(title);
        TextViewCompat.m7799q(getCellTitle(), titleTextAppearance);
        getCellSubtitle().setText(subtitle);
        TextViewCompat.m7799q(getCellSubtitle(), subtitleTextAppearance);
        getCellSubtitle().setVisibility(subtitle.length() > 0 ? 0 : 8);
        getImageArrow().setImageDrawable(image);
    }

    public final void setSubtitle(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        getCellSubtitle().setVisibility(text.length() > 0 ? 0 : 8);
        getCellSubtitle().setText(text);
    }

    public final void setTitle(@StringRes int resource) {
        getCellTitle().setText(resource);
    }

    public /* synthetic */ AerCell(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AerCell(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        this.cellTitle = LazyKt.lazy(new Function0() { // from class: oj.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerCell.m22468E(this.f57664a);
            }
        });
        this.cellSubtitle = LazyKt.lazy(new Function0() { // from class: oj.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerCell.m22467D(this.f57665a);
            }
        });
        this.imageArrow = LazyKt.lazy(new Function0() { // from class: oj.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerCell.m22469F(this.f57666a);
            }
        });
        m22470H();
        m22471G(attributeSet, i11);
    }
}
