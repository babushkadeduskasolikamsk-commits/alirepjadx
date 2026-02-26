package com.aliexpress.aer.login.p077ui.tools.p079ui.widget;

import android.R;
import android.content.Context;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import com.aliexpress.aer.kernel.design.progress.CircularProgressView;
import com.aliexpress.aer.login.p077ui.tools.p079ui.widget.RequestCodeAgainGroupFresh;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p005a1.AbstractC0051k;
import p273hl.AbstractC15170g;
import p678vk.C22530l;
import tk.AbstractC21888e;
import tk.AbstractC21890g;

@Metadata(m57990d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 =2\u00020\u0001:\u00042+6\"B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0012\u001a\u00020\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b \u0010\u0017R$\u0010(\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R*\u0010-\u001a\u00020)2\u0006\u0010*\u001a\u00020)8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R$\u0010;\u001a\u00020\u00182\u0006\u0010*\u001a\u00020\u00188\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u001a\u00109\"\u0004\b:\u0010\u001bR\u0018\u0010<\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u00109¨\u0006>"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/widget/RequestCodeAgainGroupFresh;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "count", "", "setTimerText", "(I)V", "", "Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "channels", "setRequestCodeChannels", "(Ljava/util/List;)V", "", "valueInMilliSeconds", "i", "(J)V", "Lcom/aliexpress/aer/login/ui/tools/ui/widget/RequestCodeAgainGroupFresh$c;", "state", "e", "(Lcom/aliexpress/aer/login/ui/tools/ui/widget/RequestCodeAgainGroupFresh$c;)V", "channel", "Lcom/aliexpress/aer/kernel/design/buttons/AerButton;", "f", "(Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;)Lcom/aliexpress/aer/kernel/design/buttons/AerButton;", "h", "Lcom/aliexpress/aer/login/ui/tools/ui/widget/RequestCodeAgainGroupFresh$b;", "a", "Lcom/aliexpress/aer/login/ui/tools/ui/widget/RequestCodeAgainGroupFresh$b;", "getOnChannelClickListener", "()Lcom/aliexpress/aer/login/ui/tools/ui/widget/RequestCodeAgainGroupFresh$b;", "setOnChannelClickListener", "(Lcom/aliexpress/aer/login/ui/tools/ui/widget/RequestCodeAgainGroupFresh$b;)V", "onChannelClickListener", "", "value", "b", "Z", "isProgress", "()Z", "setProgress", "(Z)V", "Lvk/l;", "c", "Lvk/l;", "binding", "Landroid/os/CountDownTimer;", "d", "Landroid/os/CountDownTimer;", "countDownTimer", "Lcom/aliexpress/aer/login/ui/tools/ui/widget/RequestCodeAgainGroupFresh$c;", "setCurrentState", "currentState", "previousState", "g", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nRequestCodeAgainGroupFresh.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RequestCodeAgainGroupFresh.kt\ncom/aliexpress/aer/login/ui/tools/ui/widget/RequestCodeAgainGroupFresh\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,145:1\n1869#2,2:146\n262#3,2:148\n262#3,2:150\n262#3,2:152\n*S KotlinDebug\n*F\n+ 1 RequestCodeAgainGroupFresh.kt\ncom/aliexpress/aer/login/ui/tools/ui/widget/RequestCodeAgainGroupFresh\n*L\n60#1:146,2\n70#1:148,2\n71#1:150,2\n72#1:152,2\n*E\n"})
/* loaded from: classes4.dex */
public final class RequestCodeAgainGroupFresh extends FrameLayout {

    /* renamed from: a, reason: from kotlin metadata */
    public InterfaceC7015b onChannelClickListener;

    /* renamed from: b, reason: from kotlin metadata */
    public boolean isProgress;

    /* renamed from: c, reason: from kotlin metadata */
    public final C22530l binding;

    /* renamed from: d, reason: from kotlin metadata */
    public CountDownTimer countDownTimer;

    /* renamed from: e, reason: from kotlin metadata */
    public InterfaceC7016c currentState;

    /* renamed from: f, reason: from kotlin metadata */
    public InterfaceC7016c previousState;

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.widget.RequestCodeAgainGroupFresh$b */
    public interface InterfaceC7015b {
        /* renamed from: a */
        void mo24918a(VerificationChannel verificationChannel);
    }

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.widget.RequestCodeAgainGroupFresh$c */
    public interface InterfaceC7016c {

        /* renamed from: com.aliexpress.aer.login.ui.tools.ui.widget.RequestCodeAgainGroupFresh$c$a */
        public static final class a implements InterfaceC7016c {

            /* renamed from: a */
            public static final a f22098a = new a();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof a);
            }

            public int hashCode() {
                return -829788452;
            }

            public String toString() {
                return "Progress";
            }
        }

        /* renamed from: com.aliexpress.aer.login.ui.tools.ui.widget.RequestCodeAgainGroupFresh$c$b */
        public static final class b implements InterfaceC7016c {

            /* renamed from: a */
            public static final b f22099a = new b();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof b);
            }

            public int hashCode() {
                return 1811815589;
            }

            public String toString() {
                return "ShowConfigs";
            }
        }

        /* renamed from: com.aliexpress.aer.login.ui.tools.ui.widget.RequestCodeAgainGroupFresh$c$c */
        public static final class c implements InterfaceC7016c {

            /* renamed from: a */
            public final long f22100a;

            public c(long j11) {
                this.f22100a = j11;
            }

            /* renamed from: a */
            public final long m26754a() {
                return this.f22100a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof c) && this.f22100a == ((c) obj).f22100a;
            }

            public int hashCode() {
                return AbstractC0051k.m126a(this.f22100a);
            }

            public String toString() {
                return "Timer(milliSeconds=" + this.f22100a + ")";
            }
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.widget.RequestCodeAgainGroupFresh$d */
    public final class CountDownTimerC7017d extends CountDownTimer {
        public CountDownTimerC7017d(long j11) {
            super(j11, 1000L);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            RequestCodeAgainGroupFresh.this.countDownTimer = null;
            RequestCodeAgainGroupFresh.this.setCurrentState(InterfaceC7016c.b.f22099a);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j11) {
            RequestCodeAgainGroupFresh.this.setTimerText(((int) (j11 / 1000)) + 1);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RequestCodeAgainGroupFresh(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* renamed from: g */
    public static final void m26749g(RequestCodeAgainGroupFresh requestCodeAgainGroupFresh, VerificationChannel verificationChannel, View view) {
        InterfaceC7015b interfaceC7015b = requestCodeAgainGroupFresh.onChannelClickListener;
        if (interfaceC7015b != null) {
            interfaceC7015b.mo24918a(verificationChannel);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCurrentState(InterfaceC7016c interfaceC7016c) {
        if (Intrinsics.areEqual(interfaceC7016c, this.currentState)) {
            return;
        }
        this.previousState = this.currentState;
        m26750e(interfaceC7016c);
        this.currentState = interfaceC7016c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTimerText(int count) {
        TextView textView = this.binding.f66998d;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = getContext().getString(AbstractC21890g.f65187l);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(count)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(str);
    }

    /* renamed from: e */
    public final void m26750e(InterfaceC7016c state) {
        CircularProgressView progressBar = this.binding.f66997c;
        Intrinsics.checkNotNullExpressionValue(progressBar, "progressBar");
        progressBar.setVisibility(state instanceof InterfaceC7016c.a ? 0 : 8);
        TextView timerText = this.binding.f66998d;
        Intrinsics.checkNotNullExpressionValue(timerText, "timerText");
        boolean z11 = state instanceof InterfaceC7016c.c;
        timerText.setVisibility(z11 ? 0 : 8);
        LinearLayout buttonContainer = this.binding.f66996b;
        Intrinsics.checkNotNullExpressionValue(buttonContainer, "buttonContainer");
        buttonContainer.setVisibility(state instanceof InterfaceC7016c.b ? 0 : 8);
        if (z11) {
            m26752h(((InterfaceC7016c.c) state).m26754a());
        }
    }

    /* renamed from: f */
    public final AerButton m26751f(final VerificationChannel channel) {
        View viewInflate = LayoutInflater.from(getContext()).inflate(AbstractC21888e.f65142m, (ViewGroup) this.binding.f66996b, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type com.aliexpress.aer.kernel.design.buttons.AerButton");
        AerButton aerButton = (AerButton) viewInflate;
        aerButton.setText(AbstractC15170g.m52968a(channel));
        aerButton.setBackgroundColor(ContextCompat.m6900d(aerButton.getContext(), R.color.transparent));
        aerButton.setOnClickListener(new View.OnClickListener() { // from class: hl.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RequestCodeAgainGroupFresh.m26749g(this.f44863a, channel, view);
            }
        });
        return aerButton;
    }

    @Nullable
    public final InterfaceC7015b getOnChannelClickListener() {
        return this.onChannelClickListener;
    }

    /* renamed from: h */
    public final void m26752h(long valueInMilliSeconds) {
        if (this.countDownTimer != null) {
            return;
        }
        this.countDownTimer = new CountDownTimerC7017d(valueInMilliSeconds).start();
    }

    /* renamed from: i */
    public final void m26753i(long valueInMilliSeconds) {
        setCurrentState(new InterfaceC7016c.c(valueInMilliSeconds));
    }

    public final void setOnChannelClickListener(@Nullable InterfaceC7015b interfaceC7015b) {
        this.onChannelClickListener = interfaceC7015b;
    }

    public final void setProgress(boolean z11) {
        InterfaceC7016c interfaceC7016c;
        if (z11 == this.isProgress) {
            return;
        }
        this.isProgress = z11;
        if (z11 || (interfaceC7016c = this.previousState) == null) {
            interfaceC7016c = InterfaceC7016c.a.f22098a;
        }
        setCurrentState(interfaceC7016c);
    }

    public final void setRequestCodeChannels(@NotNull List<? extends VerificationChannel> channels) {
        Intrinsics.checkNotNullParameter(channels, "channels");
        this.binding.f66996b.removeAllViews();
        Iterator<T> it = channels.iterator();
        while (it.hasNext()) {
            this.binding.f66996b.addView(m26751f((VerificationChannel) it.next()));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RequestCodeAgainGroupFresh(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ RequestCodeAgainGroupFresh(Context context, AttributeSet attributeSet, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i13 & 2) != 0 ? null : attributeSet, (i13 & 4) != 0 ? 0 : i11, (i13 & 8) != 0 ? 0 : i12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RequestCodeAgainGroupFresh(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        Intrinsics.checkNotNullParameter(context, "context");
        C22530l c22530lM71861b = C22530l.m71861b(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(c22530lM71861b, "inflate(...)");
        this.binding = c22530lM71861b;
        InterfaceC7016c.a aVar = InterfaceC7016c.a.f22098a;
        this.currentState = aVar;
        m26750e(aVar);
    }
}
