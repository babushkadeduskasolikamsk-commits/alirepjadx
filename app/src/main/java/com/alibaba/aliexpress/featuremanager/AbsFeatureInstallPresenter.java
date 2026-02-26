package com.alibaba.aliexpress.featuremanager;

import android.app.Activity;
import android.content.Intent;
import android.widget.Toast;
import androidx.view.InterfaceC2176u;
import androidx.view.Lifecycle;
import androidx.view.OnLifecycleEvent;
import com.alibaba.aliexpress.featuremanager.FeatureManager;
import com.p125uc.webview.export.media.MessageID;
import com.taobao.agoo.control.data.BaseDO;
import com.taobao.process.interaction.utils.MonitorContants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import t20.AbstractC21682c;

@Metadata(m57990d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b&\u0018\u00002\u00020\u00012\u00020\u0002B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0015¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH\u0015¢\u0006\u0004\b\u0013\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0019\u0010\u0018J!\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\u001f\u0010 J!\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\bH\u0014¢\u0006\u0004\b#\u0010$J\u0019\u0010&\u001a\u00020\"2\b\b\u0001\u0010%\u001a\u00020\u0005H\u0004¢\u0006\u0004\b&\u0010'J1\u0010+\u001a\u00020\"2\b\b\u0001\u0010%\u001a\u00020\u00052\u0016\u0010*\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010)0(\"\u0004\u0018\u00010)H\u0004¢\u0006\u0004\b+\u0010,J\u0013\u0010-\u001a\u00020\"*\u00020\bH\u0004¢\u0006\u0004\b-\u0010.R\u001b\u00103\u001a\u00020/8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u00100\u001a\u0004\b1\u00102R\u0016\u00107\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R$\u0010;\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0015\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010=\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010<R\u001a\u0010\u0004\u001a\u00020\u00038\u0004X\u0084\u0004¢\u0006\f\n\u0004\b&\u0010>\u001a\u0004\b9\u0010?R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0004X\u0084\u0004¢\u0006\f\n\u0004\b+\u0010@\u001a\u0004\bA\u0010BR(\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00078\u0004X\u0084\u0004¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F¨\u0006G"}, m57991d2 = {"Lcom/alibaba/aliexpress/featuremanager/AbsFeatureInstallPresenter;", "Lcom/alibaba/aliexpress/featuremanager/b;", "Landroidx/lifecycle/u;", "Landroid/app/Activity;", "activity", "", "confirmRequestCode", "Lkotlin/Function1;", "Lcom/alibaba/aliexpress/featuremanager/c;", "", "postAction", "<init>", "(Landroid/app/Activity;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;)V", "Landroidx/lifecycle/Lifecycle;", MonitorContants.IpcTypeLifeCycle, "k", "(Landroidx/lifecycle/Lifecycle;)V", "onResume", "()V", MessageID.onPause, "request", "Lt20/c;", "state", "a", "(Lcom/alibaba/aliexpress/featuremanager/c;Lt20/c;)V", "j", BaseDO.JSON_ERRORCODE, "Landroid/content/Intent;", "data", "i", "(ILandroid/content/Intent;)V", "h", "(Lcom/alibaba/aliexpress/featuremanager/c;)V", "status", "", "m", "(ILcom/alibaba/aliexpress/featuremanager/c;)Ljava/lang/String;", "resId", "e", "(I)Ljava/lang/String;", "", "", "formatArgs", "f", "(I[Ljava/lang/Object;)Ljava/lang/String;", "l", "(Lcom/alibaba/aliexpress/featuremanager/c;)Ljava/lang/String;", "Lcom/alibaba/aliexpress/featuremanager/FeatureManager;", "Lkotlin/Lazy;", "d", "()Lcom/alibaba/aliexpress/featuremanager/FeatureManager;", "manager", "", "b", "Z", "paused", "Lkotlin/Pair;", "c", "Lkotlin/Pair;", "pendingState", "Lcom/alibaba/aliexpress/featuremanager/c;", "requestRequiringConfirmation", "Landroid/app/Activity;", "()Landroid/app/Activity;", "Ljava/lang/Integer;", "getConfirmRequestCode", "()Ljava/lang/Integer;", "g", "Lkotlin/jvm/functions/Function1;", "getPostAction", "()Lkotlin/jvm/functions/Function1;", "feature-manager_release"}, m57992k = 1, m57993mv = {1, 4, 0})
/* loaded from: classes3.dex */
public abstract class AbsFeatureInstallPresenter implements InterfaceC4047b, InterfaceC2176u {

    /* renamed from: a, reason: from kotlin metadata */
    public final Lazy manager;

    /* renamed from: b, reason: from kotlin metadata */
    public boolean paused;

    /* renamed from: c, reason: from kotlin metadata */
    public Pair pendingState;

    /* renamed from: d, reason: from kotlin metadata */
    public C4048c requestRequiringConfirmation;

    /* renamed from: e, reason: from kotlin metadata */
    public final Activity activity;

    /* renamed from: f, reason: from kotlin metadata */
    public final Integer confirmRequestCode;

    /* renamed from: g, reason: from kotlin metadata */
    public final Function1 postAction;

    public AbsFeatureInstallPresenter(Activity activity, Integer num, Function1 function1) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        this.activity = activity;
        this.confirmRequestCode = num;
        this.postAction = function1;
        this.manager = LazyKt.lazy(new Function0<FeatureManager>() { // from class: com.alibaba.aliexpress.featuremanager.AbsFeatureInstallPresenter$manager$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final FeatureManager invoke() {
                return FeatureManager.C4038a.m16901b(FeatureManager.f13703h, this.this$0.getActivity(), false, 2, null);
            }
        });
    }

    @Override // com.alibaba.aliexpress.featuremanager.InterfaceC4047b
    /* renamed from: a */
    public void mo16857a(C4048c request, AbstractC21682c state) {
        Intrinsics.checkParameterIsNotNull(request, "request");
        Intrinsics.checkParameterIsNotNull(state, "state");
        if (this.paused) {
            this.pendingState = new Pair(request, state);
        } else {
            mo16864j(request, state);
        }
    }

    /* renamed from: c, reason: from getter */
    public final Activity getActivity() {
        return this.activity;
    }

    /* renamed from: d */
    public final FeatureManager m16859d() {
        return (FeatureManager) this.manager.getValue();
    }

    /* renamed from: e */
    public final String m16860e(int resId) {
        String string = this.activity.getString(resId);
        Intrinsics.checkExpressionValueIsNotNull(string, "activity.getString(resId)");
        return string;
    }

    /* renamed from: f */
    public final String m16861f(int resId, Object... formatArgs) {
        Intrinsics.checkParameterIsNotNull(formatArgs, "formatArgs");
        String string = this.activity.getString(resId, Arrays.copyOf(formatArgs, formatArgs.length));
        Intrinsics.checkExpressionValueIsNotNull(string, "activity.getString(resId, *formatArgs)");
        return string;
    }

    /* renamed from: h */
    public void mo16862h(C4048c request) {
        Toast.makeText(this.activity, AbstractC4052g.f13771h, 1).show();
    }

    /* renamed from: i */
    public void m16863i(int resultCode, Intent data) {
        C4053h c4053hM16924g;
        C4053h c4053hM16924g2;
        if (resultCode == 0) {
            mo16862h(this.requestRequiringConfirmation);
            C4048c c4048c = this.requestRequiringConfirmation;
            if (c4048c != null && (c4053hM16924g2 = c4048c.m16924g()) != null) {
                c4053hM16924g2.m16955q(3);
            }
        } else {
            C4048c c4048c2 = this.requestRequiringConfirmation;
            if (c4048c2 != null && (c4053hM16924g = c4048c2.m16924g()) != null) {
                c4053hM16924g.m16955q(2);
            }
        }
        C4048c c4048c3 = this.requestRequiringConfirmation;
        if (c4048c3 != null) {
            c4048c3.m16928k(false);
        }
        this.requestRequiringConfirmation = null;
    }

    /* renamed from: j */
    public void mo16864j(C4048c request, AbstractC21682c state) {
        Intrinsics.checkParameterIsNotNull(request, "request");
        Intrinsics.checkParameterIsNotNull(state, "state");
        int iMo69484g = state.mo69484g();
        if (iMo69484g == 5) {
            Function1 function1 = this.postAction;
            if (function1 != null) {
                return;
            }
            return;
        }
        if (iMo69484g != 8) {
            return;
        }
        request.m16924g().m16955q(1);
        if (this.confirmRequestCode == null) {
            m16859d().m16896p().cancelInstall(state.mo69483f());
        } else {
            if (request.m16923f()) {
                return;
            }
            request.m16928k(true);
            this.requestRequiringConfirmation = request;
            m16859d().m16896p().mo69474c(state, this.activity, this.confirmRequestCode.intValue());
        }
    }

    /* renamed from: k */
    public final void m16865k(Lifecycle lifecycle) {
        Intrinsics.checkParameterIsNotNull(lifecycle, "lifecycle");
        lifecycle.mo10257a(this);
    }

    /* renamed from: l */
    public final String m16866l(C4048c splitNames) {
        List listM16921d;
        Intrinsics.checkParameterIsNotNull(splitNames, "$this$splitNames");
        if (splitNames.m16919b().isEmpty()) {
            listM16921d = splitNames.m16921d();
        } else {
            List listM16919b = splitNames.m16919b();
            listM16921d = new ArrayList();
            Iterator it = listM16919b.iterator();
            while (it.hasNext()) {
                m16859d().m16895o((String) it.next());
            }
        }
        return listM16921d.size() == 1 ? (String) listM16921d.get(0) : listM16921d.toString();
    }

    /* renamed from: m */
    public String m16867m(int status, C4048c request) {
        Intrinsics.checkParameterIsNotNull(request, "request");
        switch (status) {
            case 1:
                return m16861f(AbstractC4052g.f13770g, m16866l(request));
            case 2:
            case 3:
                return m16861f(AbstractC4052g.f13766c, m16866l(request));
            case 4:
                return m16861f(AbstractC4052g.f13769f, m16866l(request));
            case 5:
                return m16861f(AbstractC4052g.f13768e, m16866l(request));
            case 6:
                return m16861f(AbstractC4052g.f13767d, m16866l(request));
            case 7:
            case 9:
                return m16860e(AbstractC4052g.f13771h);
            case 8:
            default:
                return null;
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        this.paused = true;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        this.paused = false;
        Pair pair = this.pendingState;
        if (pair != null) {
            this.pendingState = null;
            mo16864j((C4048c) pair.getFirst(), (AbstractC21682c) pair.getSecond());
        }
    }
}
