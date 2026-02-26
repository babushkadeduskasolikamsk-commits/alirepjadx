package com.aliexpress.aer.login.p077ui.tools.p079ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.aliexpress.aer.login.p077ui.tools.p079ui.widget.RequestCodeAgainGroup;
import com.aliexpress.aer.login.p077ui.tools.p079ui.widget.RequestCodeAgainView;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000.AbstractC3123b;
import p649uj.AbstractC22255g;

@Metadata(m57990d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0001\u001bB1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\u00020\r2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR*\u0010&\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R0\u0010.\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\r\u0018\u00010'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R6\u00101\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0004\u0012\u00020\r\u0018\u00010'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010)\u001a\u0004\b/\u0010+\"\u0004\b0\u0010-¨\u00062"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/widget/RequestCodeAgainGroup;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "isVisible", "", "setAdditionallyRequestCodeViewVisibility", "(Z)V", "", "Lcom/aliexpress/aer/login/ui/tools/ui/widget/RequestCodeAgainGroup$a;", "configs", "setConfigs", "(Ljava/util/List;)V", "d", "()V", "config", "Lcom/aliexpress/aer/login/ui/tools/ui/widget/RequestCodeAgainView;", "e", "(Lcom/aliexpress/aer/login/ui/tools/ui/widget/RequestCodeAgainGroup$a;)Lcom/aliexpress/aer/login/ui/tools/ui/widget/RequestCodeAgainView;", "a", "Lcom/aliexpress/aer/login/ui/tools/ui/widget/RequestCodeAgainView;", "topRequestCodeAgainView", "Lcom/aliexpress/aer/login/ui/tools/ui/widget/RequestCodeAgainView$a;", "value", "b", "Lcom/aliexpress/aer/login/ui/tools/ui/widget/RequestCodeAgainView$a;", "getState", "()Lcom/aliexpress/aer/login/ui/tools/ui/widget/RequestCodeAgainView$a;", "setState", "(Lcom/aliexpress/aer/login/ui/tools/ui/widget/RequestCodeAgainView$a;)V", "state", "Lkotlin/Function1;", "c", "Lkotlin/jvm/functions/Function1;", "getOnChannelClickListener", "()Lkotlin/jvm/functions/Function1;", "setOnChannelClickListener", "(Lkotlin/jvm/functions/Function1;)V", "onChannelClickListener", "getOnChannelsShown", "setOnChannelsShown", "onChannelsShown", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nRequestCodeAgainGroup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RequestCodeAgainGroup.kt\ncom/aliexpress/aer/login/ui/tools/ui/widget/RequestCodeAgainGroup\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,85:1\n1878#2,3:86\n*S KotlinDebug\n*F\n+ 1 RequestCodeAgainGroup.kt\ncom/aliexpress/aer/login/ui/tools/ui/widget/RequestCodeAgainGroup\n*L\n39#1:86,3\n*E\n"})
/* loaded from: classes4.dex */
public final class RequestCodeAgainGroup extends LinearLayout {

    /* renamed from: a, reason: from kotlin metadata */
    public RequestCodeAgainView topRequestCodeAgainView;

    /* renamed from: b, reason: from kotlin metadata */
    public RequestCodeAgainView.AbstractC7018a state;

    /* renamed from: c, reason: from kotlin metadata */
    public Function1 onChannelClickListener;

    /* renamed from: d, reason: from kotlin metadata */
    public Function1 onChannelsShown;

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.widget.RequestCodeAgainGroup$a */
    public static final class C7013a {

        /* renamed from: a */
        public final VerificationChannel f22089a;

        /* renamed from: b */
        public final String f22090b;

        public C7013a(VerificationChannel channel, String buttonText) {
            Intrinsics.checkNotNullParameter(channel, "channel");
            Intrinsics.checkNotNullParameter(buttonText, "buttonText");
            this.f22089a = channel;
            this.f22090b = buttonText;
        }

        /* renamed from: a */
        public final String m26743a() {
            return this.f22090b;
        }

        /* renamed from: b */
        public final VerificationChannel m26744b() {
            return this.f22089a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C7013a)) {
                return false;
            }
            C7013a c7013a = (C7013a) obj;
            return this.f22089a == c7013a.f22089a && Intrinsics.areEqual(this.f22090b, c7013a.f22090b);
        }

        public int hashCode() {
            return (this.f22089a.hashCode() * 31) + this.f22090b.hashCode();
        }

        public String toString() {
            return "RequestCodeChannelConfig(channel=" + this.f22089a + ", buttonText=" + this.f22090b + ")";
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RequestCodeAgainGroup(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* renamed from: f */
    public static final Unit m26738f(RequestCodeAgainGroup requestCodeAgainGroup, C7013a c7013a) {
        Function1 function1 = requestCodeAgainGroup.onChannelClickListener;
        if (function1 != null) {
            function1.invoke(c7013a);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: g */
    public static final Unit m26739g(boolean z11, View view, int i11) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (i11 != 0) {
            if (z11) {
                AbstractC22255g.m70904d(view);
            } else {
                AbstractC22255g.m70901a(view);
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: h */
    public static final Unit m26740h(RequestCodeAgainGroup requestCodeAgainGroup, List list) {
        Function1 function1 = requestCodeAgainGroup.onChannelsShown;
        if (function1 != null) {
            function1.invoke(list);
        }
        requestCodeAgainGroup.setState(RequestCodeAgainView.AbstractC7018a.a.f22113a);
        return Unit.INSTANCE;
    }

    private final void setAdditionallyRequestCodeViewVisibility(final boolean isVisible) {
        AbstractC3123b.m14556a(this, new Function2() { // from class: hl.d
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return RequestCodeAgainGroup.m26739g(isVisible, (View) obj, ((Integer) obj2).intValue());
            }
        });
    }

    /* renamed from: d */
    public final void m26741d() {
        RequestCodeAgainView requestCodeAgainView = this.topRequestCodeAgainView;
        if (requestCodeAgainView != null) {
            requestCodeAgainView.setState(this.state);
        }
        setAdditionallyRequestCodeViewVisibility(Intrinsics.areEqual(this.state, RequestCodeAgainView.AbstractC7018a.a.f22113a));
    }

    /* renamed from: e */
    public final RequestCodeAgainView m26742e(final C7013a config) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        RequestCodeAgainView requestCodeAgainView = new RequestCodeAgainView(context, null, 0, 0, 14, null);
        requestCodeAgainView.setRequestCodeAgainString(config.m26743a());
        requestCodeAgainView.setState(RequestCodeAgainView.AbstractC7018a.a.f22113a);
        requestCodeAgainView.setOnRequestAgainClickListener(new Function0() { // from class: hl.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RequestCodeAgainGroup.m26738f(this.f44861a, config);
            }
        });
        return requestCodeAgainView;
    }

    @Nullable
    public final Function1<C7013a, Unit> getOnChannelClickListener() {
        return this.onChannelClickListener;
    }

    @Nullable
    public final Function1<List<C7013a>, Unit> getOnChannelsShown() {
        return this.onChannelsShown;
    }

    @NotNull
    public final RequestCodeAgainView.AbstractC7018a getState() {
        return this.state;
    }

    public final void setConfigs(@Nullable final List<C7013a> configs) {
        removeAllViews();
        this.topRequestCodeAgainView = null;
        if (configs == null) {
            return;
        }
        int i11 = 0;
        for (Object obj : configs) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            RequestCodeAgainView requestCodeAgainViewM26742e = m26742e((C7013a) obj);
            if (i11 == 0) {
                this.topRequestCodeAgainView = requestCodeAgainViewM26742e;
                if (requestCodeAgainViewM26742e != null) {
                    requestCodeAgainViewM26742e.setRequestAgainTimerFinished(new Function0() { // from class: hl.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RequestCodeAgainGroup.m26740h(this.f44858a, configs);
                        }
                    });
                }
            }
            addView(requestCodeAgainViewM26742e);
            i11 = i12;
        }
        m26741d();
    }

    public final void setOnChannelClickListener(@Nullable Function1<? super C7013a, Unit> function1) {
        this.onChannelClickListener = function1;
    }

    public final void setOnChannelsShown(@Nullable Function1<? super List<C7013a>, Unit> function1) {
        this.onChannelsShown = function1;
    }

    public final void setState(@NotNull RequestCodeAgainView.AbstractC7018a value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.state = value;
        m26741d();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RequestCodeAgainGroup(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ RequestCodeAgainGroup(Context context, AttributeSet attributeSet, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i13 & 2) != 0 ? null : attributeSet, (i13 & 4) != 0 ? 0 : i11, (i13 & 8) != 0 ? 0 : i12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RequestCodeAgainGroup(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(1);
        this.state = RequestCodeAgainView.AbstractC7018a.a.f22113a;
    }
}
