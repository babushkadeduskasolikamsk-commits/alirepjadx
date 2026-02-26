package com.aliexpress.aer.login.p077ui.tools.p079ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.utils.RuleStata;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p221fl.C14510d;
import p365kj.AbstractC17784h;

@Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0010¨\u0006\u0015"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/widget/ValidationRulesGroupFreshView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "Lfl/d;", "rules", "", "setRules", "(Ljava/util/List;)V", "a", "()Ljava/util/List;", "c", "b", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nValidationRulesGroupFreshView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ValidationRulesGroupFreshView.kt\ncom/aliexpress/aer/login/ui/tools/ui/widget/ValidationRulesGroupFreshView\n+ 2 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,63:1\n62#2,4:64\n1869#3,2:68\n*S KotlinDebug\n*F\n+ 1 ValidationRulesGroupFreshView.kt\ncom/aliexpress/aer/login/ui/tools/ui/widget/ValidationRulesGroupFreshView\n*L\n41#1:64,4\n52#1:68,2\n*E\n"})
/* loaded from: classes4.dex */
public final class ValidationRulesGroupFreshView extends LinearLayout {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ValidationRulesGroupFreshView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* renamed from: a */
    public final List m26829a() {
        return CollectionsKt.listOf((Object[]) new C14510d[]{new C14510d(AbstractC17784h.f52999z, RuleStata.VALID), new C14510d(AbstractC17784h.f52999z, RuleStata.DEFAULT), new C14510d(AbstractC17784h.f52999z, RuleStata.ERROR)});
    }

    /* renamed from: b */
    public final void m26830b(List rules) {
        removeAllViews();
        Iterator it = rules.iterator();
        while (it.hasNext()) {
            C14510d c14510d = (C14510d) it.next();
            try {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                ValidationRuleFreshView validationRuleFreshView = new ValidationRuleFreshView(context, null, 0, 0, 14, null);
                addView(validationRuleFreshView);
                validationRuleFreshView.setRule(c14510d);
            } catch (Throwable th2) {
                Log.e("CreatePass", "recreateRules", th2);
            }
        }
    }

    /* renamed from: c */
    public final void m26831c(List rules) {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt instanceof ValidationRuleFreshView) {
                ((ValidationRuleFreshView) childAt).setRule((C14510d) rules.get(i11));
            } else {
                m26830b(rules);
            }
        }
    }

    public final void setRules(@NotNull List<C14510d> rules) {
        Intrinsics.checkNotNullParameter(rules, "rules");
        if (rules.size() == getChildCount()) {
            m26831c(rules);
        } else {
            m26830b(rules);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ValidationRulesGroupFreshView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ValidationRulesGroupFreshView(Context context, AttributeSet attributeSet, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i13 & 2) != 0 ? null : attributeSet, (i13 & 4) != 0 ? 0 : i11, (i13 & 8) != 0 ? 0 : i12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ValidationRulesGroupFreshView(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(1);
        if (isInEditMode()) {
            setRules(m26829a());
        }
    }
}
