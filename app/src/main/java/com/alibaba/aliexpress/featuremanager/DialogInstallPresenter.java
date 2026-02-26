package com.alibaba.aliexpress.featuremanager;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import t20.AbstractC21682c;

@Metadata(m57990d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0016\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010#\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, m57991d2 = {"Lcom/alibaba/aliexpress/featuremanager/DialogInstallPresenter;", "Lcom/alibaba/aliexpress/featuremanager/AbsFeatureInstallPresenter;", "Lcom/alibaba/aliexpress/featuremanager/c;", "request", "Lt20/c;", "state", "", "j", "(Lcom/alibaba/aliexpress/featuremanager/c;Lt20/c;)V", "", "sessionId", "Landroid/app/ProgressDialog;", "r", "(I)Landroid/app/ProgressDialog;", "u", "(Lt20/c;Lcom/alibaba/aliexpress/featuremanager/c;)V", "p", "()V", "Landroid/app/AlertDialog;", "q", "(Lcom/alibaba/aliexpress/featuremanager/c;)Landroid/app/AlertDialog;", "", "message", "t", "(Lcom/alibaba/aliexpress/featuremanager/c;Ljava/lang/String;)V", "", "s", "()Z", "h", "Landroid/app/ProgressDialog;", "progressDialog", "i", "Ljava/lang/Integer;", "cancelSessionId", "Landroid/app/AlertDialog;", "alertDialog", "k", "Lcom/alibaba/aliexpress/featuremanager/c;", "failedRequest", "feature-manager_release"}, m57992k = 1, m57993mv = {1, 4, 0})
/* loaded from: classes3.dex */
public class DialogInstallPresenter extends AbsFeatureInstallPresenter {

    /* renamed from: h, reason: from kotlin metadata */
    public ProgressDialog progressDialog;

    /* renamed from: i, reason: from kotlin metadata */
    public Integer cancelSessionId;

    /* renamed from: j, reason: from kotlin metadata */
    public AlertDialog alertDialog;

    /* renamed from: k, reason: from kotlin metadata */
    public C4048c failedRequest;

    /* renamed from: com.alibaba.aliexpress.featuremanager.DialogInstallPresenter$a */
    public static final class DialogInterfaceOnClickListenerC4031a implements DialogInterface.OnClickListener {

        /* renamed from: b */
        public final /* synthetic */ C4048c f13687b;

        public DialogInterfaceOnClickListenerC4031a(C4048c c4048c) {
            this.f13687b = c4048c;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i11) {
            DialogInstallPresenter.this.m16859d().m16892l(this.f13687b);
            dialogInterface.dismiss();
        }
    }

    /* renamed from: com.alibaba.aliexpress.featuremanager.DialogInstallPresenter$b */
    public static final class DialogInterfaceOnClickListenerC4032b implements DialogInterface.OnClickListener {

        /* renamed from: b */
        public final /* synthetic */ C4048c f13689b;

        public DialogInterfaceOnClickListenerC4032b(C4048c c4048c) {
            this.f13689b = c4048c;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i11) {
            DialogInstallPresenter.this.m16859d().m16892l(this.f13689b);
            dialogInterface.dismiss();
        }
    }

    /* renamed from: com.alibaba.aliexpress.featuremanager.DialogInstallPresenter$c */
    public static final class DialogInterfaceOnClickListenerC4033c implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public static final DialogInterfaceOnClickListenerC4033c f13690a = new DialogInterfaceOnClickListenerC4033c();

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
        }
    }

    /* renamed from: com.alibaba.aliexpress.featuremanager.DialogInstallPresenter$d */
    public static final class DialogInterfaceOnDismissListenerC4034d implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC4034d() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            DialogInstallPresenter.this.alertDialog = null;
        }
    }

    /* renamed from: com.alibaba.aliexpress.featuremanager.DialogInstallPresenter$e */
    public static final class DialogInterfaceOnClickListenerC4035e implements DialogInterface.OnClickListener {

        /* renamed from: b */
        public final /* synthetic */ int f13693b;

        public DialogInterfaceOnClickListenerC4035e(int i11) {
            this.f13693b = i11;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i11) {
            DialogInstallPresenter.this.m16859d().m16896p().cancelInstall(this.f13693b);
            DialogInstallPresenter.this.m16870p();
        }
    }

    @Override // com.alibaba.aliexpress.featuremanager.AbsFeatureInstallPresenter
    /* renamed from: j */
    public void mo16864j(C4048c request, AbstractC21682c state) {
        Intrinsics.checkParameterIsNotNull(request, "request");
        Intrinsics.checkParameterIsNotNull(state, "state");
        super.mo16864j(request, state);
        switch (state.mo69484g()) {
            case 1:
            case 2:
            case 3:
            case 4:
                m16875u(state, request);
                break;
            case 5:
                m16870p();
                break;
            case 6:
                m16874t(request, AbstractC4055j.m16967c(state.mo69484g()) + StringUtils.PROCESS_POSTFIX_DELIMITER + AbstractC4055j.m16965a(state.mo69479b()));
                break;
            case 7:
                m16870p();
                break;
        }
    }

    /* renamed from: p */
    public final void m16870p() {
        ProgressDialog progressDialog = this.progressDialog;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.progressDialog = null;
        }
    }

    /* renamed from: q */
    public final AlertDialog m16871q(C4048c request) {
        AlertDialog dialog = this.alertDialog;
        if (dialog == null) {
            dialog = new AlertDialog.Builder(getActivity()).setNeutralButton(AbstractC4052g.f13773j, new DialogInterfaceOnClickListenerC4032b(request)).setPositiveButton(AbstractC4052g.f13772i, DialogInterfaceOnClickListenerC4033c.f13690a).setOnDismissListener(new DialogInterfaceOnDismissListenerC4034d()).create();
            this.alertDialog = dialog;
        }
        if (!Intrinsics.areEqual(this.failedRequest, request)) {
            this.failedRequest = request;
            dialog.setButton(-3, m16860e(AbstractC4052g.f13773j), new DialogInterfaceOnClickListenerC4031a(request));
        }
        Intrinsics.checkExpressionValueIsNotNull(dialog, "dialog");
        return dialog;
    }

    /* renamed from: r */
    public final ProgressDialog m16872r(int sessionId) {
        ProgressDialog progressDialog = this.progressDialog;
        if (progressDialog == null) {
            progressDialog = new ProgressDialog(getActivity());
            progressDialog.setIndeterminate(false);
            progressDialog.setCancelable(false);
            progressDialog.setProgressStyle(1);
            this.progressDialog = progressDialog;
        }
        Integer num = this.cancelSessionId;
        if (num == null || num.intValue() != sessionId) {
            this.cancelSessionId = Integer.valueOf(sessionId);
            progressDialog.setButton(-2, m16860e(AbstractC4052g.f13764a), new DialogInterfaceOnClickListenerC4035e(sessionId));
        }
        return progressDialog;
    }

    /* renamed from: s */
    public final boolean m16873s() {
        return (getActivity().isDestroyed() || getActivity().isFinishing()) ? false : true;
    }

    /* renamed from: t */
    public final void m16874t(C4048c request, String message) {
        m16870p();
        AlertDialog alertDialogM16871q = m16871q(request);
        alertDialogM16871q.setMessage(message);
        if (alertDialogM16871q.isShowing() || !m16873s()) {
            return;
        }
        alertDialogM16871q.show();
    }

    /* renamed from: u */
    public final void m16875u(AbstractC21682c state, C4048c request) {
        int iMo69485h = (int) state.mo69485h();
        int iMo69478a = iMo69485h != 0 ? (int) ((state.mo69478a() / iMo69485h) * 100) : 0;
        ProgressDialog progressDialogM16872r = m16872r(state.mo69483f());
        progressDialogM16872r.setMessage(m16867m(state.mo69484g(), request));
        progressDialogM16872r.setMax(100);
        progressDialogM16872r.setProgress(iMo69478a);
        if (progressDialogM16872r.isShowing() || !m16873s()) {
            return;
        }
        progressDialogM16872r.show();
    }
}
