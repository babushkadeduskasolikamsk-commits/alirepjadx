package com.aliexpress.aer.login.p077ui.tools.p079ui.widget;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.aliexpress.aer.kernel.design.buttons.AerLinkButton;
import com.aliexpress.aer.login.p077ui.tools.p079ui.widget.RequestCodeAgainView;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p005a1.AbstractC0051k;
import p678vk.C22531m;
import tk.AbstractC21888e;
import tk.AbstractC21890g;

@Metadata(m57990d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u00020-B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0018\u001a\u00020\f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001e\u001a\u00020\f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001aH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\fH\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\fH\u0002¢\u0006\u0004\b%\u0010$J\u0017\u0010(\u001a\u00020\f2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\fH\u0002¢\u0006\u0004\b*\u0010$J\u0017\u0010+\u001a\u00020\f2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b+\u0010)R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00102\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00104\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b3\u00101R.\u0010\u001d\u001a\u0004\u0018\u0001052\b\u00106\u001a\u0004\u0018\u0001058\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R*\u0010A\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010\u0019R*\u0010E\u001a\u00020\u000f2\u0006\u00106\u001a\u00020\u000f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b+\u00101\u001a\u0004\bB\u0010C\"\u0004\bD\u0010\u0012R*\u0010H\u001a\u00020\u000f2\u0006\u00106\u001a\u00020\u000f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b%\u00101\u001a\u0004\bF\u0010C\"\u0004\bG\u0010\u0012R\u0018\u0010K\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010JR\u0016\u0010M\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010LR\u0016\u0010'\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010NR\u001e\u0010O\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010=¨\u0006P"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/widget/RequestCodeAgainView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "count", "", "setTimerText", "(I)V", "", "text", "setAgainButtonText", "(Ljava/lang/String;)V", "", "e", "()Z", "Lkotlin/Function0;", "listener", "setOnRequestAgainClickListener", "(Lkotlin/jvm/functions/Function0;)V", "Landroid/os/Parcelable;", "onSaveInstanceState", "()Landroid/os/Parcelable;", "state", "onRestoreInstanceState", "(Landroid/os/Parcelable;)V", "Lcom/aliexpress/aer/login/ui/tools/ui/widget/RequestCodeAgainView$a$c;", "i", "(Lcom/aliexpress/aer/login/ui/tools/ui/widget/RequestCodeAgainView$a$c;)V", "h", "()V", "g", "", "countDownTimerEndTimeMillis", "j", "(J)V", "k", "f", "Lvk/m;", "a", "Lvk/m;", "binding", "b", "Ljava/lang/String;", "countDownTimerEndTimeMillisExtraKey", "c", "superStateExtraKey", "Lcom/aliexpress/aer/login/ui/tools/ui/widget/RequestCodeAgainView$a;", "value", "d", "Lcom/aliexpress/aer/login/ui/tools/ui/widget/RequestCodeAgainView$a;", "getState", "()Lcom/aliexpress/aer/login/ui/tools/ui/widget/RequestCodeAgainView$a;", "setState", "(Lcom/aliexpress/aer/login/ui/tools/ui/widget/RequestCodeAgainView$a;)V", "Lkotlin/jvm/functions/Function0;", "getRequestAgainTimerFinished", "()Lkotlin/jvm/functions/Function0;", "setRequestAgainTimerFinished", "requestAgainTimerFinished", "getTimerTextString", "()Ljava/lang/String;", "setTimerTextString", "timerTextString", "getRequestCodeAgainString", "setRequestCodeAgainString", "requestCodeAgainString", "Ljava/util/Timer;", "Ljava/util/Timer;", "countDownTimer", "I", "countDownTimerValueSeconds", "J", "onRequestAgainClickListener", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class RequestCodeAgainView extends LinearLayout {

    /* renamed from: a, reason: from kotlin metadata */
    public final C22531m binding;

    /* renamed from: b, reason: from kotlin metadata */
    public final String countDownTimerEndTimeMillisExtraKey;

    /* renamed from: c, reason: from kotlin metadata */
    public final String superStateExtraKey;

    /* renamed from: d, reason: from kotlin metadata */
    public AbstractC7018a state;

    /* renamed from: e, reason: from kotlin metadata */
    public Function0 requestAgainTimerFinished;

    /* renamed from: f, reason: from kotlin metadata */
    public String timerTextString;

    /* renamed from: g, reason: from kotlin metadata */
    public String requestCodeAgainString;

    /* renamed from: h, reason: from kotlin metadata */
    public Timer countDownTimer;

    /* renamed from: i, reason: from kotlin metadata */
    public int countDownTimerValueSeconds;

    /* renamed from: j, reason: from kotlin metadata */
    public long countDownTimerEndTimeMillis;

    /* renamed from: k, reason: from kotlin metadata */
    public Function0 onRequestAgainClickListener;

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.widget.RequestCodeAgainView$a */
    public static abstract class AbstractC7018a {

        /* renamed from: com.aliexpress.aer.login.ui.tools.ui.widget.RequestCodeAgainView$a$a */
        public static final class a extends AbstractC7018a {

            /* renamed from: a */
            public static final a f22113a = new a();

            public a() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof a);
            }

            public int hashCode() {
                return -1707549505;
            }

            public String toString() {
                return "Active";
            }
        }

        /* renamed from: com.aliexpress.aer.login.ui.tools.ui.widget.RequestCodeAgainView$a$b */
        public static final class b extends AbstractC7018a {

            /* renamed from: a */
            public static final b f22114a = new b();

            public b() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof b);
            }

            public int hashCode() {
                return 377329062;
            }

            public String toString() {
                return "Progress";
            }
        }

        /* renamed from: com.aliexpress.aer.login.ui.tools.ui.widget.RequestCodeAgainView$a$c */
        public static final class c extends AbstractC7018a {

            /* renamed from: a */
            public final long f22115a;

            public c(long j11) {
                super(null);
                this.f22115a = j11;
            }

            /* renamed from: a */
            public final long m26766a() {
                return this.f22115a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof c) && this.f22115a == ((c) obj).f22115a;
            }

            public int hashCode() {
                return AbstractC0051k.m126a(this.f22115a);
            }

            public String toString() {
                return "Timer(endTimeMillis=" + this.f22115a + ")";
            }
        }

        public /* synthetic */ AbstractC7018a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AbstractC7018a() {
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.widget.RequestCodeAgainView$b */
    public static final class C7019b extends TimerTask {

        /* renamed from: a */
        public final Timer f22116a;

        /* renamed from: b */
        public final WeakReference f22117b;

        public C7019b(RequestCodeAgainView view, Timer countDownTimer) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(countDownTimer, "countDownTimer");
            this.f22116a = countDownTimer;
            this.f22117b = new WeakReference(view);
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            RequestCodeAgainView requestCodeAgainView = (RequestCodeAgainView) this.f22117b.get();
            if (requestCodeAgainView == null) {
                this.f22116a.cancel();
            } else {
                requestCodeAgainView.m26759e();
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RequestCodeAgainView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* renamed from: c */
    public static final void m26757c(RequestCodeAgainView requestCodeAgainView, View view) {
        Function0 function0 = requestCodeAgainView.onRequestAgainClickListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* renamed from: d */
    public static final void m26758d(RequestCodeAgainView requestCodeAgainView) {
        int i11 = requestCodeAgainView.countDownTimerValueSeconds - 1;
        requestCodeAgainView.countDownTimerValueSeconds = i11;
        if (i11 > 0) {
            requestCodeAgainView.setTimerText(i11);
            return;
        }
        requestCodeAgainView.setState(AbstractC7018a.a.f22113a);
        Function0 function0 = requestCodeAgainView.requestAgainTimerFinished;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final void setTimerText(int count) {
        AerLinkButton aerLinkButton = this.binding.f67002d;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(this.timerTextString, Arrays.copyOf(new Object[]{String.valueOf(count)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        aerLinkButton.setText(str);
    }

    /* renamed from: e */
    public final boolean m26759e() {
        return post(new Runnable() { // from class: hl.h
            @Override // java.lang.Runnable
            public final void run() {
                RequestCodeAgainView.m26758d(this.f44866a);
            }
        });
    }

    /* renamed from: f */
    public final void m26760f(long countDownTimerEndTimeMillis) {
        setState(new AbstractC7018a.c(countDownTimerEndTimeMillis));
    }

    /* renamed from: g */
    public final void m26761g() {
        this.binding.f67002d.setVisibility(8);
        this.binding.f67001c.setVisibility(0);
        this.binding.f67000b.setVisibility(8);
        this.binding.f67001c.setEnabled(true);
        this.binding.f67001c.setClickable(true);
        this.binding.f67001c.setFocusable(true);
        m26765k();
    }

    @Nullable
    public final Function0<Unit> getRequestAgainTimerFinished() {
        return this.requestAgainTimerFinished;
    }

    @NotNull
    public final String getRequestCodeAgainString() {
        return this.requestCodeAgainString;
    }

    @Nullable
    public final AbstractC7018a getState() {
        return this.state;
    }

    @NotNull
    public final String getTimerTextString() {
        return this.timerTextString;
    }

    /* renamed from: h */
    public final void m26762h() {
        this.binding.f67002d.setVisibility(8);
        this.binding.f67001c.setVisibility(8);
        this.binding.f67000b.setVisibility(0);
        this.binding.f67001c.setEnabled(false);
        this.binding.f67001c.setClickable(false);
        this.binding.f67001c.setFocusable(false);
        m26765k();
    }

    /* renamed from: i */
    public final void m26763i(AbstractC7018a.c state) {
        this.binding.f67002d.setVisibility(0);
        this.binding.f67001c.setVisibility(8);
        this.binding.f67000b.setVisibility(8);
        m26764j(state.m26766a());
    }

    /* renamed from: j */
    public final void m26764j(long countDownTimerEndTimeMillis) {
        m26765k();
        if (countDownTimerEndTimeMillis <= System.currentTimeMillis()) {
            setState(AbstractC7018a.a.f22113a);
            return;
        }
        this.countDownTimerEndTimeMillis = countDownTimerEndTimeMillis;
        int iCurrentTimeMillis = (int) ((countDownTimerEndTimeMillis - System.currentTimeMillis()) / 1000);
        this.countDownTimerValueSeconds = iCurrentTimeMillis;
        setTimerText(iCurrentTimeMillis);
        Timer timer = new Timer("CountDownTimer", true);
        timer.schedule(new C7019b(this, timer), 2000L, 1000L);
        this.countDownTimer = timer;
    }

    /* renamed from: k */
    public final void m26765k() {
        Timer timer = this.countDownTimer;
        if (timer != null) {
            timer.cancel();
        }
        this.countDownTimer = null;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable state) {
        if (!(state instanceof Bundle)) {
            super.onRestoreInstanceState(state);
            return;
        }
        Bundle bundle = (Bundle) state;
        super.onRestoreInstanceState(bundle.getParcelable(this.superStateExtraKey));
        m26760f(bundle.getLong(this.countDownTimerEndTimeMillisExtraKey));
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable(this.superStateExtraKey, super.onSaveInstanceState());
        bundle.putLong(this.countDownTimerEndTimeMillisExtraKey, this.countDownTimerEndTimeMillis);
        return bundle;
    }

    public final void setAgainButtonText(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.binding.f67001c.setText(text);
    }

    public final void setOnRequestAgainClickListener(@NotNull Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onRequestAgainClickListener = listener;
    }

    public final void setRequestAgainTimerFinished(@Nullable Function0<Unit> function0) {
        this.requestAgainTimerFinished = function0;
    }

    public final void setRequestCodeAgainString(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.requestCodeAgainString = value;
        this.binding.f67001c.setText(value);
    }

    public final void setState(@Nullable AbstractC7018a abstractC7018a) {
        if (Intrinsics.areEqual(abstractC7018a, this.state)) {
            return;
        }
        this.state = abstractC7018a;
        if (abstractC7018a instanceof AbstractC7018a.c) {
            m26763i((AbstractC7018a.c) abstractC7018a);
            return;
        }
        if (Intrinsics.areEqual(abstractC7018a, AbstractC7018a.b.f22114a)) {
            m26762h();
        } else if (Intrinsics.areEqual(abstractC7018a, AbstractC7018a.a.f22113a)) {
            m26761g();
        } else if (abstractC7018a != null) {
            throw new NoWhenBranchMatchedException();
        }
    }

    public final void setTimerTextString(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.timerTextString = value;
        setTimerText(this.countDownTimerValueSeconds);
    }

    public /* synthetic */ RequestCodeAgainView(Context context, AttributeSet attributeSet, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i13 & 2) != 0 ? null : attributeSet, (i13 & 4) != 0 ? 0 : i11, (i13 & 8) != 0 ? 0 : i12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RequestCodeAgainView(Context context, AttributeSet attributeSet, int i11, int i12) throws Resources.NotFoundException {
        super(context, attributeSet, i11, i12);
        Intrinsics.checkNotNullParameter(context, "context");
        this.countDownTimerEndTimeMillisExtraKey = "countDownTimerEndTimeMillisExtraKey";
        this.superStateExtraKey = "superStateExtraKey";
        String string = getResources().getString(AbstractC21890g.f65174Y);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.timerTextString = string;
        String string2 = getResources().getString(AbstractC21890g.f65167R);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.requestCodeAgainString = string2;
        setOrientation(0);
        setGravity(16);
        LayoutInflater.from(context).inflate(AbstractC21888e.f65144o, (ViewGroup) this, true);
        C22531m c22531mM71862a = C22531m.m71862a(this);
        Intrinsics.checkNotNullExpressionValue(c22531mM71862a, "bind(...)");
        this.binding = c22531mM71862a;
        setState(AbstractC7018a.a.f22113a);
        c22531mM71862a.f67001c.setOnClickListener(new View.OnClickListener() { // from class: hl.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RequestCodeAgainView.m26757c(this.f44867a, view);
            }
        });
    }
}
