package com.aliexpress.aer.login.p077ui.tools.p079ui.widget;

import android.content.Context;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.utils.RuleStata;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p221fl.C14510d;
import p365kj.AbstractC17778b;
import p649uj.AbstractC22249a;
import p649uj.AbstractC22255g;
import tk.AbstractC21887d;
import tk.AbstractC21888e;

@Metadata(m57990d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/widget/ValidationRuleView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lfl/d;", "rule", "", "setRule", "(Lfl/d;)V", "Landroid/widget/TextView;", "a", "Landroid/widget/TextView;", "text", "Landroid/widget/ImageView;", "b", "Landroid/widget/ImageView;", "image", "c", "Lfl/d;", "currentRule", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class ValidationRuleView extends FrameLayout {

    /* renamed from: a, reason: from kotlin metadata */
    public final TextView text;

    /* renamed from: b, reason: from kotlin metadata */
    public final ImageView image;

    /* renamed from: c, reason: from kotlin metadata */
    public C14510d currentRule;

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.widget.ValidationRuleView$a */
    public /* synthetic */ class C7032a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f22163a;

        static {
            int[] iArr = new int[RuleStata.values().length];
            try {
                iArr[RuleStata.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RuleStata.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RuleStata.VALID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f22163a = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ValidationRuleView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setRule(@NotNull C14510d rule) {
        int i11;
        Intrinsics.checkNotNullParameter(rule, "rule");
        if (Intrinsics.areEqual(this.currentRule, rule)) {
            return;
        }
        this.currentRule = rule;
        this.text.setText(rule.m51063a());
        int i12 = C7032a.f22163a[rule.m51064b().ordinal()];
        if (i12 == 1) {
            AbstractC22255g.m70901a(this.image);
            i11 = AbstractC17778b.f52785g;
        } else if (i12 == 2) {
            AbstractC22255g.m70901a(this.image);
            i11 = AbstractC17778b.f52784f;
        } else {
            if (i12 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            AbstractC22255g.m70904d(this.image);
            i11 = AbstractC17778b.f52786h;
        }
        int i13 = i11;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iM70890b = AbstractC22249a.m70890b(context, i13, null, false, 6, null);
        this.text.setTextColor(iM70890b);
        this.image.setColorFilter(iM70890b, PorterDuff.Mode.SRC_IN);
    }

    public /* synthetic */ ValidationRuleView(Context context, AttributeSet attributeSet, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i13 & 2) != 0 ? null : attributeSet, (i13 & 4) != 0 ? 0 : i11, (i13 & 8) != 0 ? 0 : i12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ValidationRuleView(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(AbstractC21888e.f65148s, (ViewGroup) this, true);
        View viewFindViewById = findViewById(AbstractC21887d.f65096X);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.text = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(AbstractC21887d.f65123t);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.image = (ImageView) viewFindViewById2;
    }
}
