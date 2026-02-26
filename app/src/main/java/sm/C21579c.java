package sm;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.aliexpress.aer.notifications.settings.platform.presentation.model.DisableSettingsAlert;
import com.aliexpress.aer.notifications.settings.platform.presentation.model.Heading;
import com.aliexpress.aer.notifications.settings.platform.presentation.model.NotificationSettingsItem;
import com.aliexpress.aer.notifications.settings.platform.presentation.model.SettingToggle;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import p434nm.C19485c;
import p434nm.C19486d;
import p434nm.C19487e;
import tm.AbstractC21901d;
import tm.C21899b;
import tm.C21900c;
import tm.C21904g;

/* renamed from: sm.c */
/* loaded from: classes4.dex */
public final class C21579c extends RecyclerView.Adapter {

    /* renamed from: d */
    public final a f63917d;

    /* renamed from: e */
    public final List f63918e;

    /* renamed from: f */
    public boolean f63919f;

    /* renamed from: sm.c$a */
    public interface a {
        /* renamed from: a */
        void mo27353a();

        /* renamed from: b */
        void mo27354b(SettingToggle settingToggle);
    }

    public C21579c(a toggleListener, List items, boolean z11) {
        Intrinsics.checkNotNullParameter(toggleListener, "toggleListener");
        Intrinsics.checkNotNullParameter(items, "items");
        this.f63917d = toggleListener;
        this.f63918e = items;
        this.f63919f = z11;
    }

    /* renamed from: J */
    public final int m69210J() {
        int size = this.f63918e.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (this.f63918e.get(i11) instanceof DisableSettingsAlert) {
                return i11;
            }
        }
        return -1;
    }

    /* renamed from: K */
    public final int m69211K(int i11) {
        int size = this.f63918e.size();
        for (int i12 = 0; i12 < size; i12++) {
            if (this.f63918e.get(i12) instanceof SettingToggle) {
                Object obj = this.f63918e.get(i12);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.aliexpress.aer.notifications.settings.platform.presentation.model.SettingToggle");
                if (((SettingToggle) obj).getSubscriptionCode() == i11) {
                    return i12;
                }
            }
        }
        return -1;
    }

    /* renamed from: L */
    public final void m69212L(C21899b c21899b) {
        View itemView = c21899b.f9228a;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        itemView.setVisibility(8);
        c21899b.f9228a.setLayoutParams(new RecyclerView.C2571m(0, 0));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: M, reason: merged with bridge method [inline-methods] */
    public void mo11318x(AbstractC21901d holder, int i11) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C21899b) {
            C21899b c21899b = (C21899b) holder;
            Object obj = this.f63918e.get(i11);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.aliexpress.aer.notifications.settings.platform.presentation.model.DisableSettingsAlert");
            c21899b.m69947Q((DisableSettingsAlert) obj);
            if (this.f63919f) {
                m69219S(c21899b);
                return;
            } else {
                m69212L(c21899b);
                return;
            }
        }
        if (holder instanceof C21904g) {
            Object obj2 = this.f63918e.get(i11);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.aliexpress.aer.notifications.settings.platform.presentation.model.SettingToggle");
            ((C21904g) holder).m69953R((SettingToggle) obj2, !this.f63919f);
        } else {
            if (!(holder instanceof C21900c)) {
                throw new NoWhenBranchMatchedException();
            }
            Object obj3 = this.f63918e.get(i11);
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.aliexpress.aer.notifications.settings.platform.presentation.model.Heading");
            ((C21900c) holder).m69948P((Heading) obj3);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: N, reason: merged with bridge method [inline-methods] */
    public void mo11897y(AbstractC21901d holder, int i11, List payloads) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty() || !(holder instanceof C21904g)) {
            super.mo11897y(holder, i11, payloads);
            return;
        }
        Iterator it = payloads.iterator();
        while (it.hasNext()) {
            if (it.next() instanceof Integer) {
                Object obj = this.f63918e.get(i11);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.aliexpress.aer.notifications.settings.platform.presentation.model.SettingToggle");
                ((C21904g) holder).m69954S((SettingToggle) obj);
            } else {
                super.mo11897y(holder, i11, payloads);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: O, reason: merged with bridge method [inline-methods] */
    public AbstractC21901d mo11319z(ViewGroup parent, int i11) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i11 == 0) {
            C19485c c19485cM62441c = C19485c.m62441c(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(c19485cM62441c, "inflate(...)");
            return new C21899b(c19485cM62441c);
        }
        if (i11 == 1) {
            C19486d c19486dM62444c = C19486d.m62444c(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(c19486dM62444c, "inflate(...)");
            return new C21904g(c19486dM62444c, this.f63917d);
        }
        if (i11 != 2) {
            throw new IllegalStateException("This view type is not supported!");
        }
        C19487e c19487eM62447c = C19487e.m62447c(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(c19487eM62447c, "inflate(...)");
        return new C21900c(c19487eM62447c);
    }

    /* renamed from: P */
    public final void m69216P(int i11, boolean z11) {
        int iM69211K = m69211K(i11);
        if (iM69211K >= 0) {
            Object obj = this.f63918e.get(iM69211K);
            SettingToggle settingToggle = obj instanceof SettingToggle ? (SettingToggle) obj : null;
            if (settingToggle == null || settingToggle.getIsChecked() == z11) {
                return;
            }
            settingToggle.setChecked(z11);
            m11889o(iM69211K, Integer.valueOf(i11));
        }
    }

    /* renamed from: Q */
    public final void m69217Q() {
        int size = this.f63918e.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (this.f63918e.get(i11) instanceof SettingToggle) {
                Object obj = this.f63918e.get(i11);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.aliexpress.aer.notifications.settings.platform.presentation.model.SettingToggle");
                if (Intrinsics.areEqual(((SettingToggle) obj).getNotificationType(), "mobile")) {
                    m11889o(i11, Boolean.valueOf(!this.f63919f));
                }
            }
        }
    }

    /* renamed from: R */
    public final void m69218R(int i11) {
        int iM69211K = m69211K(i11);
        if (iM69211K >= 0) {
            Object obj = this.f63918e.get(iM69211K);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.aliexpress.aer.notifications.settings.platform.presentation.model.SettingToggle");
            ((SettingToggle) obj).setChecked(!r1.getIsChecked());
            m11889o(iM69211K, Integer.valueOf(i11));
        }
    }

    /* renamed from: S */
    public final void m69219S(C21899b c21899b) {
        View itemView = c21899b.f9228a;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        itemView.setVisibility(0);
        c21899b.f9228a.setLayoutParams(new RecyclerView.C2571m(-1, -2));
    }

    /* renamed from: T */
    public final void m69220T(boolean z11) {
        this.f63919f = z11;
        int iM69210J = m69210J();
        if (iM69210J >= 0) {
            m11889o(iM69210J, Boolean.valueOf(this.f63919f));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: g */
    public int mo11122g() {
        return this.f63918e.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: i */
    public int mo11317i(int i11) {
        NotificationSettingsItem notificationSettingsItem = (NotificationSettingsItem) this.f63918e.get(i11);
        if (notificationSettingsItem instanceof DisableSettingsAlert) {
            return 0;
        }
        if (notificationSettingsItem instanceof SettingToggle) {
            return 1;
        }
        if (notificationSettingsItem instanceof Heading) {
            return 2;
        }
        throw new IllegalStateException("This view type is not supported");
    }
}
