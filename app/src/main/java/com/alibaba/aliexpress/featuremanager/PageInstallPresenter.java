package com.alibaba.aliexpress.featuremanager;

import android.app.Activity;
import android.view.Choreographer;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.view.InterfaceC2178v;
import androidx.view.Lifecycle;
import com.p125uc.webview.export.extension.UCCore;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import t20.AbstractC21682c;

@Metadata(m57990d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0016\u0018\u00002\u00020\u0001:\u00015B5\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J5\u0010\u001a\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\f\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010 R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010(\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010'R\u0014\u0010*\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010$R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00040+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00101\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00104\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103¨\u00066"}, m57991d2 = {"Lcom/alibaba/aliexpress/featuremanager/PageInstallPresenter;", "Lcom/alibaba/aliexpress/featuremanager/AbsFeatureInstallPresenter;", "Landroid/app/Activity;", "activity", "", "confirmRequestCode", "Lkotlin/Function1;", "Lcom/alibaba/aliexpress/featuremanager/c;", "", "postAction", "<init>", "(Landroid/app/Activity;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;)V", "request", "Lt20/c;", "state", "j", "(Lcom/alibaba/aliexpress/featuremanager/c;Lt20/c;)V", "h", "(Lcom/alibaba/aliexpress/featuremanager/c;)V", "q", "(Lt20/c;)I", UCCore.EVENT_PROGRESS, "", "text", "", "retry", "r", "(Lcom/alibaba/aliexpress/featuremanager/c;Ljava/lang/Integer;Ljava/lang/String;Z)V", "Landroid/view/View$OnClickListener;", "p", "(Lcom/alibaba/aliexpress/featuremanager/c;)Landroid/view/View$OnClickListener;", "Landroid/widget/ProgressBar;", "Landroid/widget/ProgressBar;", "progressBar", "Landroid/widget/TextView;", "i", "Landroid/widget/TextView;", "textView", "Landroid/widget/Button;", "Landroid/widget/Button;", "button", "k", "progressText", "Lcom/alibaba/aliexpress/featuremanager/PageInstallPresenter$b;", "l", "Lcom/alibaba/aliexpress/featuremanager/PageInstallPresenter$b;", "progressUpdater", "m", "Landroid/view/View$OnClickListener;", "retryListener", "n", "Lcom/alibaba/aliexpress/featuremanager/c;", "retryRequest", "b", "feature-manager_release"}, m57992k = 1, m57993mv = {1, 4, 0})
/* loaded from: classes3.dex */
public class PageInstallPresenter extends AbsFeatureInstallPresenter {

    /* renamed from: h, reason: from kotlin metadata */
    public final ProgressBar progressBar;

    /* renamed from: i, reason: from kotlin metadata */
    public final TextView textView;

    /* renamed from: j, reason: from kotlin metadata */
    public final Button button;

    /* renamed from: k, reason: from kotlin metadata */
    public final TextView progressText;

    /* renamed from: l, reason: from kotlin metadata */
    public final AbstractChoreographerFrameCallbackC4044b progressUpdater;

    /* renamed from: m, reason: from kotlin metadata */
    public View.OnClickListener retryListener;

    /* renamed from: n, reason: from kotlin metadata */
    public C4048c retryRequest;

    /* renamed from: com.alibaba.aliexpress.featuremanager.PageInstallPresenter$a */
    public static final class C4043a extends AbstractChoreographerFrameCallbackC4044b {

        /* renamed from: j */
        public final /* synthetic */ PageInstallPresenter f13730j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4043a(Object obj, PageInstallPresenter pageInstallPresenter) {
            super(obj, 0L, 2, null);
            this.f13730j = pageInstallPresenter;
        }

        @Override // com.alibaba.aliexpress.featuremanager.PageInstallPresenter.AbstractChoreographerFrameCallbackC4044b
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public Integer mo16910c(double d11) {
            double dIntValue = (((Integer) m16915b()) != null ? r0.intValue() : 0) * (1 - d11);
            Integer num = (Integer) m16914a();
            if (num == null) {
                num = (Integer) m16915b();
            }
            return Integer.valueOf((int) (dIntValue + ((num != null ? num.intValue() : 0) * d11) + 0.5f));
        }

        @Override // com.alibaba.aliexpress.featuremanager.PageInstallPresenter.AbstractChoreographerFrameCallbackC4044b
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo16911d(Integer num, Integer num2) {
            TextView textView = this.f13730j.progressText;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(num2 != null ? num2.intValue() : 0);
            sb2.append('%');
            textView.setText(sb2.toString());
        }
    }

    /* renamed from: com.alibaba.aliexpress.featuremanager.PageInstallPresenter$c */
    public static final class ViewOnClickListenerC4045c implements View.OnClickListener {

        /* renamed from: b */
        public final /* synthetic */ C4048c f13741b;

        public ViewOnClickListenerC4045c(C4048c c4048c) {
            this.f13741b = c4048c;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PageInstallPresenter.this.m16859d().m16892l(this.f13741b);
            PageInstallPresenter pageInstallPresenter = PageInstallPresenter.this;
            PageInstallPresenter pageInstallPresenter2 = PageInstallPresenter.this;
            pageInstallPresenter.m16909r(null, 0, pageInstallPresenter2.m16861f(AbstractC4052g.f13770g, pageInstallPresenter2.m16866l(this.f13741b)), false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageInstallPresenter(Activity activity, Integer num, Function1 function1) {
        Lifecycle it;
        super(activity, num, function1);
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        InterfaceC2178v interfaceC2178v = (InterfaceC2178v) (!(activity instanceof InterfaceC2178v) ? null : activity);
        if (interfaceC2178v != null && (it = interfaceC2178v.mo1133U1()) != null) {
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            m16865k(it);
        }
        View viewFindViewById = activity.findViewById(AbstractC4050e.f13759b);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById, "findViewById(R.id.progress_bar)");
        this.progressBar = (ProgressBar) viewFindViewById;
        View viewFindViewById2 = activity.findViewById(AbstractC4050e.f13761d);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById2, "findViewById(R.id.text)");
        this.textView = (TextView) viewFindViewById2;
        View viewFindViewById3 = activity.findViewById(AbstractC4050e.f13758a);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById3, "findViewById(R.id.button)");
        this.button = (Button) viewFindViewById3;
        View viewFindViewById4 = activity.findViewById(AbstractC4050e.f13760c);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById4, "findViewById(R.id.progress_text)");
        this.progressText = (TextView) viewFindViewById4;
        this.progressUpdater = new C4043a(100, this);
    }

    @Override // com.alibaba.aliexpress.featuremanager.AbsFeatureInstallPresenter
    /* renamed from: h */
    public void mo16862h(C4048c request) {
        m16909r(request, null, m16860e(AbstractC4052g.f13771h), true);
    }

    @Override // com.alibaba.aliexpress.featuremanager.AbsFeatureInstallPresenter
    /* renamed from: j */
    public void mo16864j(C4048c request, AbstractC21682c state) {
        Intrinsics.checkParameterIsNotNull(request, "request");
        Intrinsics.checkParameterIsNotNull(state, "state");
        super.mo16864j(request, state);
        int iMo69484g = state.mo69484g();
        if (iMo69484g == 1 || iMo69484g == 2 || iMo69484g == 3 || iMo69484g == 4) {
            m16909r(request, Integer.valueOf(m16908q(state)), m16867m(iMo69484g, request), false);
            return;
        }
        if (iMo69484g == 5) {
            m16909r(request, 100, m16867m(iMo69484g, request), false);
        } else if (iMo69484g == 6) {
            m16909r(request, null, m16867m(iMo69484g, request), true);
        } else if (iMo69484g == 7) {
            m16909r(request, null, m16867m(iMo69484g, request), true);
        }
    }

    /* renamed from: p */
    public final View.OnClickListener m16907p(C4048c request) {
        if (request == null) {
            return null;
        }
        View.OnClickListener onClickListener = this.retryListener;
        if (onClickListener != null && Intrinsics.areEqual(this.retryRequest, request)) {
            return onClickListener;
        }
        ViewOnClickListenerC4045c viewOnClickListenerC4045c = new ViewOnClickListenerC4045c(request);
        this.retryListener = viewOnClickListenerC4045c;
        this.retryRequest = request;
        return viewOnClickListenerC4045c;
    }

    /* renamed from: q */
    public final int m16908q(AbstractC21682c state) {
        return (int) ((state.mo69478a() / state.mo69485h()) * 90);
    }

    /* renamed from: r */
    public final void m16909r(C4048c request, Integer progress, String text, boolean retry) {
        if (progress == null) {
            this.progressBar.setVisibility(8);
            this.progressText.setVisibility(8);
        } else {
            this.progressBar.setVisibility(0);
            this.progressText.setVisibility(0);
            this.progressUpdater.m16916e(progress);
        }
        if (text == null) {
            this.textView.setVisibility(8);
        } else {
            this.textView.setVisibility(0);
            this.textView.setText(text);
        }
        if (!retry) {
            this.button.setVisibility(8);
        } else {
            this.button.setVisibility(0);
            this.button.setOnClickListener(m16907p(request));
        }
    }

    /* renamed from: com.alibaba.aliexpress.featuremanager.PageInstallPresenter$b */
    public static abstract class AbstractChoreographerFrameCallbackC4044b implements Choreographer.FrameCallback {

        /* renamed from: a */
        public final Choreographer f13731a;

        /* renamed from: b */
        public long f13732b;

        /* renamed from: c */
        public long f13733c;

        /* renamed from: d */
        public boolean f13734d;

        /* renamed from: e */
        public Object f13735e;

        /* renamed from: f */
        public Object f13736f;

        /* renamed from: g */
        public Object f13737g;

        /* renamed from: h */
        public final Object f13738h;

        /* renamed from: i */
        public final long f13739i;

        public AbstractChoreographerFrameCallbackC4044b(Object obj, long j11) {
            this.f13738h = obj;
            this.f13739i = j11;
            this.f13731a = Choreographer.getInstance();
            this.f13732b = -1L;
            this.f13733c = -1L;
        }

        /* renamed from: a */
        public final Object m16914a() {
            return this.f13736f;
        }

        /* renamed from: b */
        public final Object m16915b() {
            return this.f13735e;
        }

        /* renamed from: c */
        public abstract Object mo16910c(double d11);

        /* renamed from: d */
        public abstract void mo16911d(Object obj, Object obj2);

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j11) {
            if (this.f13732b < 0) {
                this.f13732b = j11;
            }
            double dMax = Math.max(0.0d, Math.min(((j11 - this.f13732b) * 1.0d) / this.f13739i, 1.0d));
            m16917f(mo16910c(dMax));
            if (dMax < 1) {
                this.f13731a.postFrameCallback(this);
            } else {
                this.f13734d = false;
            }
            this.f13733c = j11;
        }

        /* renamed from: e */
        public final void m16916e(Object obj) {
            if (Intrinsics.areEqual(this.f13738h, obj)) {
                Object obj2 = this.f13738h;
                this.f13737g = obj2;
                m16917f(obj2);
                this.f13731a.removeFrameCallback(this);
                this.f13734d = false;
                return;
            }
            this.f13735e = this.f13737g;
            this.f13736f = obj;
            this.f13732b = this.f13733c;
            if (this.f13734d) {
                return;
            }
            this.f13734d = true;
            this.f13731a.postFrameCallback(this);
        }

        /* renamed from: f */
        public void m16917f(Object obj) {
            Object obj2 = this.f13737g;
            this.f13737g = obj;
            mo16911d(obj2, obj);
        }

        public /* synthetic */ AbstractChoreographerFrameCallbackC4044b(Object obj, long j11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, (i11 & 2) != 0 ? 1000000000L : j11);
        }
    }
}
