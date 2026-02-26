package com.aliexpress.aer.kernel.design.bar;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.fragment.app.AbstractC2059g0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.view.BackEventCompat;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.aliexpress.aer.kernel.design.bar.AerTopNavigationBar;
import com.aliexpress.module.share.service.ShareConstants;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p365kj.AbstractC17782f;
import p365kj.AbstractC17783g;
import p365kj.AbstractC17786j;
import p417mj.AbstractC19185b;

@Metadata(m57990d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001[B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\f\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u000b2\b\b\u0001\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\u000b2\u0010\u0010\u0013\u001a\f\u0012\u0004\u0012\u00020\u000b0\u0011j\u0002`\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u000b2\u0010\u0010\u0016\u001a\f\u0012\u0004\u0012\u00020\u000b0\u0011j\u0002`\u0012¢\u0006\u0004\b\u0017\u0010\u0015J\u0015\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u000b2\u0010\u0010\u0013\u001a\f\u0012\u0004\u0012\u00020\u000b0\u0011j\u0002`\u0012¢\u0006\u0004\b\u001c\u0010\u0015J\u001f\u0010\u001d\u001a\u00020\u000b2\u0010\u0010\u0016\u001a\f\u0012\u0004\u0012\u00020\u000b0\u0011j\u0002`\u0012¢\u0006\u0004\b\u001d\u0010\u0015J\u0015\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001e\u0010\u001bJ\u0011\u0010 \u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\"\u0010#J%\u0010$\u001a\u00020\u000b2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u000bH\u0002¢\u0006\u0004\b&\u0010#J\u000f\u0010'\u001a\u00020\u000bH\u0002¢\u0006\u0004\b'\u0010#J\u001f\u0010,\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\u0006H\u0002¢\u0006\u0004\b/\u0010\rJ\u0013\u00100\u001a\u00020(*\u00020\u0006H\u0002¢\u0006\u0004\b0\u00101R$\u00105\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u000b0\u0011j\u0002`\u0012028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R$\u00107\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u000b0\u0011j\u0002`\u0012028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00104R\u001b\u0010=\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u001b\u0010B\u001a\u00020>8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010:\u001a\u0004\b@\u0010AR\u001b\u0010E\u001a\u00020>8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010:\u001a\u0004\bD\u0010AR\u0014\u0010I\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR*\u0010P\u001a\u00020(2\u0006\u0010J\u001a\u00020(8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR*\u0010S\u001a\u00020(2\u0006\u0010J\u001a\u00020(8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010K\u001a\u0004\bQ\u0010M\"\u0004\bR\u0010OR.\u0010Z\u001a\u0004\u0018\u00010T2\b\u0010J\u001a\u0004\u0018\u00010T8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010Y¨\u0006\\"}, m57991d2 = {"Lcom/aliexpress/aer/kernel/design/bar/AerTopNavigationBar;", "Lcom/aliexpress/aer/kernel/design/bar/TopBarView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "image", "", "setLeftButtonImage", "(I)V", "Landroid/graphics/drawable/Drawable;", "(Landroid/graphics/drawable/Drawable;)V", "setRightButtonImage", "Lkotlin/Function0;", "Lcom/aliexpress/aer/kernel/design/bar/ButtonClickEvent;", "buttonClickEvent", "h", "(Lkotlin/jvm/functions/Function0;)V", "clickEvent", "s", "Landroid/view/View$OnClickListener;", "listener", "setRightButtonOnClickListener", "(Landroid/view/View$OnClickListener;)V", "g", "r", "setLeftButtonOnClickListener", "Landroidx/fragment/app/FragmentManager;", "getFragmentManager", "()Landroidx/fragment/app/FragmentManager;", "l", "()V", "k", "(Landroid/util/AttributeSet;I)V", "p", "q", "Lcom/aliexpress/aer/kernel/design/bar/AerTopNavigationBar$ButtonBehavior;", "behavior", "Landroid/view/View;", "button", "w", "(Lcom/aliexpress/aer/kernel/design/bar/AerTopNavigationBar$ButtonBehavior;Landroid/view/View;)V", "backStackEntryCount", "i", MtopJSBridge.MtopJSParam.f38572V, "(I)Lcom/aliexpress/aer/kernel/design/bar/AerTopNavigationBar$ButtonBehavior;", "", "a", "Ljava/util/List;", "leftButtonClickEvents", "b", "rightButtonClickEvents", "Landroid/widget/TextView;", "c", "Lkotlin/Lazy;", "getTitleView", "()Landroid/widget/TextView;", "titleView", "Lcom/alibaba/aliexpress/painter/widget/RemoteImageView;", "d", "getLeftNavigationBtn", "()Lcom/alibaba/aliexpress/painter/widget/RemoteImageView;", "leftNavigationBtn", "e", "getRightNavigationBtn", "rightNavigationBtn", "Landroidx/fragment/app/FragmentManager$n;", "f", "Landroidx/fragment/app/FragmentManager$n;", "fragmentBackStackChangeListener", "value", "Lcom/aliexpress/aer/kernel/design/bar/AerTopNavigationBar$ButtonBehavior;", "getLeftButtonBehavior", "()Lcom/aliexpress/aer/kernel/design/bar/AerTopNavigationBar$ButtonBehavior;", "setLeftButtonBehavior", "(Lcom/aliexpress/aer/kernel/design/bar/AerTopNavigationBar$ButtonBehavior;)V", "leftButtonBehavior", "getRightButtonBehavior", "setRightButtonBehavior", "rightButtonBehavior", "", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", ShareConstants.SHARE_TITLE, "ButtonBehavior", "core-design_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nAerTopNavigationBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AerTopNavigationBar.kt\ncom/aliexpress/aer/kernel/design/bar/AerTopNavigationBar\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,196:1\n1869#2,2:197\n1869#2,2:199\n262#3,2:201\n262#3,2:203\n262#3,2:205\n262#3,2:207\n*S KotlinDebug\n*F\n+ 1 AerTopNavigationBar.kt\ncom/aliexpress/aer/kernel/design/bar/AerTopNavigationBar\n*L\n108#1:197,2\n121#1:199,2\n131#1:201,2\n132#1:203,2\n138#1:205,2\n142#1:207,2\n*E\n"})
/* loaded from: classes4.dex */
public final class AerTopNavigationBar extends TopBarView {

    /* renamed from: a, reason: from kotlin metadata */
    public final List leftButtonClickEvents;

    /* renamed from: b, reason: from kotlin metadata */
    public final List rightButtonClickEvents;

    /* renamed from: c, reason: from kotlin metadata */
    public final Lazy titleView;

    /* renamed from: d, reason: from kotlin metadata */
    public final Lazy leftNavigationBtn;

    /* renamed from: e, reason: from kotlin metadata */
    public final Lazy rightNavigationBtn;

    /* renamed from: f, reason: from kotlin metadata */
    public final FragmentManager.InterfaceC2030n fragmentBackStackChangeListener;

    /* renamed from: g, reason: from kotlin metadata */
    public ButtonBehavior leftButtonBehavior;

    /* renamed from: h, reason: from kotlin metadata */
    public ButtonBehavior rightButtonBehavior;

    /* renamed from: i, reason: from kotlin metadata */
    public String title;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/kernel/design/bar/AerTopNavigationBar$ButtonBehavior;", "", "<init>", "(Ljava/lang/String;I)V", "ACCORDING_BACKSTACK", "ALWAYS_VISIBLE", "ALWAYS_HIDDEN", "core-design_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class ButtonBehavior {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ButtonBehavior[] $VALUES;
        public static final ButtonBehavior ACCORDING_BACKSTACK = new ButtonBehavior("ACCORDING_BACKSTACK", 0);
        public static final ButtonBehavior ALWAYS_VISIBLE = new ButtonBehavior("ALWAYS_VISIBLE", 1);
        public static final ButtonBehavior ALWAYS_HIDDEN = new ButtonBehavior("ALWAYS_HIDDEN", 2);

        private static final /* synthetic */ ButtonBehavior[] $values() {
            return new ButtonBehavior[]{ACCORDING_BACKSTACK, ALWAYS_VISIBLE, ALWAYS_HIDDEN};
        }

        static {
            ButtonBehavior[] buttonBehaviorArr$values = $values();
            $VALUES = buttonBehaviorArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(buttonBehaviorArr$values);
        }

        private ButtonBehavior(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<ButtonBehavior> getEntries() {
            return $ENTRIES;
        }

        public static ButtonBehavior valueOf(String str) {
            return (ButtonBehavior) Enum.valueOf(ButtonBehavior.class, str);
        }

        public static ButtonBehavior[] values() {
            return (ButtonBehavior[]) $VALUES.clone();
        }
    }

    /* renamed from: com.aliexpress.aer.kernel.design.bar.AerTopNavigationBar$a */
    public /* synthetic */ class C5578a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f19058a;

        static {
            int[] iArr = new int[ButtonBehavior.values().length];
            try {
                iArr[ButtonBehavior.ACCORDING_BACKSTACK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ButtonBehavior.ALWAYS_VISIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ButtonBehavior.ALWAYS_HIDDEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f19058a = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AerTopNavigationBar(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final FragmentManager getFragmentManager() {
        Activity activityM61493a = AbstractC19185b.m61493a(this);
        FragmentActivity fragmentActivity = activityM61493a instanceof FragmentActivity ? (FragmentActivity) activityM61493a : null;
        if (fragmentActivity != null) {
            return fragmentActivity.m9661l1();
        }
        return null;
    }

    private final RemoteImageView getLeftNavigationBtn() {
        Object value = this.leftNavigationBtn.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RemoteImageView) value;
    }

    private final RemoteImageView getRightNavigationBtn() {
        Object value = this.rightNavigationBtn.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RemoteImageView) value;
    }

    private final TextView getTitleView() {
        Object value = this.titleView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    /* renamed from: j */
    public static final void m22438j(AerTopNavigationBar aerTopNavigationBar) {
        FragmentManager fragmentManager = aerTopNavigationBar.getFragmentManager();
        aerTopNavigationBar.m22446i(fragmentManager != null ? fragmentManager.m9817z0() : 0);
    }

    /* renamed from: m */
    public static final void m22439m(AerTopNavigationBar aerTopNavigationBar, View view) {
        aerTopNavigationBar.m22449p();
    }

    /* renamed from: n */
    public static final void m22440n(AerTopNavigationBar aerTopNavigationBar, View view) {
        aerTopNavigationBar.m22450q();
    }

    /* renamed from: o */
    public static final RemoteImageView m22441o(AerTopNavigationBar aerTopNavigationBar) {
        return (RemoteImageView) aerTopNavigationBar.findViewById(AbstractC17782f.f52894b0);
    }

    /* renamed from: t */
    public static final RemoteImageView m22442t(AerTopNavigationBar aerTopNavigationBar) {
        return (RemoteImageView) aerTopNavigationBar.findViewById(AbstractC17782f.f52936w0);
    }

    /* renamed from: u */
    public static final TextView m22443u(AerTopNavigationBar aerTopNavigationBar) {
        return (TextView) aerTopNavigationBar.findViewById(AbstractC17782f.f52876M0);
    }

    /* renamed from: g */
    public final void m22444g(Function0 buttonClickEvent) {
        Intrinsics.checkNotNullParameter(buttonClickEvent, "buttonClickEvent");
        this.leftButtonClickEvents.add(buttonClickEvent);
    }

    @NotNull
    public final ButtonBehavior getLeftButtonBehavior() {
        return this.leftButtonBehavior;
    }

    @NotNull
    public final ButtonBehavior getRightButtonBehavior() {
        return this.rightButtonBehavior;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: h */
    public final void m22445h(Function0 buttonClickEvent) {
        Intrinsics.checkNotNullParameter(buttonClickEvent, "buttonClickEvent");
        this.rightButtonClickEvents.add(buttonClickEvent);
    }

    /* renamed from: i */
    public final void m22446i(int backStackEntryCount) {
        ButtonBehavior buttonBehavior = this.leftButtonBehavior;
        ButtonBehavior buttonBehavior2 = ButtonBehavior.ACCORDING_BACKSTACK;
        if (buttonBehavior == buttonBehavior2) {
            getLeftNavigationBtn().setVisibility(backStackEntryCount > 1 ? 0 : 8);
        }
        if (this.rightButtonBehavior == buttonBehavior2) {
            getRightNavigationBtn().setVisibility(backStackEntryCount <= 1 ? 0 : 8);
        }
    }

    /* renamed from: k */
    public final void m22447k(AttributeSet attrs, int defStyleAttr) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, AbstractC17786j.f53026G, defStyleAttr, 0);
        setTitle(typedArrayObtainStyledAttributes.getString(AbstractC17786j.f53031L));
        setLeftButtonBehavior(m22453v(typedArrayObtainStyledAttributes.getInt(AbstractC17786j.f53027H, 0)));
        setRightButtonBehavior(m22453v(typedArrayObtainStyledAttributes.getInt(AbstractC17786j.f53029J, 0)));
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(AbstractC17786j.f53028I);
        if (drawable != null) {
            setLeftButtonImage(drawable);
        }
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(AbstractC17786j.f53030K);
        if (drawable2 != null) {
            setRightButtonImage(drawable2);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: l */
    public final void m22448l() {
        m22454w(this.leftButtonBehavior, getLeftNavigationBtn());
        m22454w(this.rightButtonBehavior, getRightNavigationBtn());
        getLeftNavigationBtn().setOnClickListener(new View.OnClickListener() { // from class: lj.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AerTopNavigationBar.m22439m(this.f55267a, view);
            }
        });
        getRightNavigationBtn().setOnClickListener(new View.OnClickListener() { // from class: lj.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AerTopNavigationBar.m22440n(this.f55268a, view);
            }
        });
    }

    /* renamed from: p */
    public final void m22449p() {
        Iterator it = this.leftButtonClickEvents.iterator();
        while (it.hasNext()) {
            ((Function0) it.next()).invoke();
        }
        Activity activityM61493a = AbstractC19185b.m61493a(this);
        if (activityM61493a == null) {
            return;
        }
        FragmentActivity fragmentActivity = activityM61493a instanceof FragmentActivity ? (FragmentActivity) activityM61493a : null;
        FragmentManager fragmentManagerM9661l1 = fragmentActivity != null ? fragmentActivity.m9661l1() : null;
        if ((fragmentManagerM9661l1 != null ? fragmentManagerM9661l1.m9817z0() : 0) <= 1) {
            activityM61493a.finish();
        } else if (fragmentManagerM9661l1 != null) {
            fragmentManagerM9661l1.m9772i1();
        }
    }

    /* renamed from: q */
    public final void m22450q() {
        Iterator it = this.rightButtonClickEvents.iterator();
        while (it.hasNext()) {
            ((Function0) it.next()).invoke();
        }
        Activity activityM61493a = AbstractC19185b.m61493a(this);
        if (activityM61493a != null) {
            activityM61493a.finish();
        }
    }

    /* renamed from: r */
    public final void m22451r(Function0 clickEvent) {
        Intrinsics.checkNotNullParameter(clickEvent, "clickEvent");
        this.leftButtonClickEvents.remove(clickEvent);
    }

    /* renamed from: s */
    public final void m22452s(Function0 clickEvent) {
        Intrinsics.checkNotNullParameter(clickEvent, "clickEvent");
        this.rightButtonClickEvents.remove(clickEvent);
    }

    public final void setLeftButtonBehavior(@NotNull ButtonBehavior value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (this.leftButtonBehavior == value) {
            return;
        }
        this.leftButtonBehavior = value;
        m22454w(value, getLeftNavigationBtn());
    }

    public final void setLeftButtonImage(@DrawableRes int image) {
        getLeftNavigationBtn().setImageResource(image);
    }

    public final void setLeftButtonOnClickListener(@NotNull View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getLeftNavigationBtn().setOnClickListener(listener);
    }

    public final void setRightButtonBehavior(@NotNull ButtonBehavior value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (this.rightButtonBehavior == value) {
            return;
        }
        this.rightButtonBehavior = value;
        m22454w(value, getRightNavigationBtn());
    }

    public final void setRightButtonImage(@DrawableRes int image) {
        getRightNavigationBtn().setImageResource(image);
    }

    public final void setRightButtonOnClickListener(@NotNull View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getRightNavigationBtn().setOnClickListener(listener);
    }

    public final void setTitle(@Nullable String str) {
        this.title = str;
        getTitleView().setText(str);
    }

    /* renamed from: v */
    public final ButtonBehavior m22453v(int i11) {
        return ButtonBehavior.values()[i11];
    }

    /* renamed from: w */
    public final void m22454w(ButtonBehavior behavior, View button) {
        int i11 = C5578a.f19058a[behavior.ordinal()];
        if (i11 == 1) {
            FragmentManager fragmentManager = getFragmentManager();
            m22446i(fragmentManager != null ? fragmentManager.m9817z0() : 0);
        } else if (i11 == 2) {
            button.setVisibility(0);
        } else {
            if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            button.setVisibility(8);
        }
    }

    public /* synthetic */ AerTopNavigationBar(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    public final void setLeftButtonImage(@Nullable Drawable image) {
        getLeftNavigationBtn().setImageDrawable(image);
    }

    public final void setRightButtonImage(@Nullable Drawable image) {
        getRightNavigationBtn().setImageDrawable(image);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AerTopNavigationBar(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        this.leftButtonClickEvents = new ArrayList();
        this.rightButtonClickEvents = new ArrayList();
        this.titleView = LazyKt.lazy(new Function0() { // from class: lj.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerTopNavigationBar.m22443u(this.f55263a);
            }
        });
        this.leftNavigationBtn = LazyKt.lazy(new Function0() { // from class: lj.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerTopNavigationBar.m22441o(this.f55264a);
            }
        });
        this.rightNavigationBtn = LazyKt.lazy(new Function0() { // from class: lj.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerTopNavigationBar.m22442t(this.f55265a);
            }
        });
        FragmentManager.InterfaceC2030n interfaceC2030n = new FragmentManager.InterfaceC2030n() { // from class: lj.d
            @Override // androidx.fragment.app.FragmentManager.InterfaceC2030n
            /* renamed from: a */
            public /* synthetic */ void mo9845a(BackEventCompat backEventCompat) {
                AbstractC2059g0.m9934c(this, backEventCompat);
            }

            @Override // androidx.fragment.app.FragmentManager.InterfaceC2030n
            /* renamed from: b */
            public /* synthetic */ void mo9846b(Fragment fragment, boolean z11) {
                AbstractC2059g0.m9933b(this, fragment, z11);
            }

            @Override // androidx.fragment.app.FragmentManager.InterfaceC2030n
            /* renamed from: c */
            public /* synthetic */ void mo9847c(Fragment fragment, boolean z11) {
                AbstractC2059g0.m9935d(this, fragment, z11);
            }

            @Override // androidx.fragment.app.FragmentManager.InterfaceC2030n
            /* renamed from: d */
            public /* synthetic */ void mo9848d() {
                AbstractC2059g0.m9932a(this);
            }

            @Override // androidx.fragment.app.FragmentManager.InterfaceC2030n
            public final void onBackStackChanged() {
                AerTopNavigationBar.m22438j(this.f55266a);
            }
        };
        this.fragmentBackStackChangeListener = interfaceC2030n;
        ButtonBehavior buttonBehavior = ButtonBehavior.ACCORDING_BACKSTACK;
        this.leftButtonBehavior = buttonBehavior;
        this.rightButtonBehavior = buttonBehavior;
        this.title = "";
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        View.inflate(context, AbstractC17783g.f52956i, this);
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager != null) {
            fragmentManager.m9783n(interfaceC2030n);
        }
        m22448l();
        m22447k(attributeSet, i11);
    }
}
