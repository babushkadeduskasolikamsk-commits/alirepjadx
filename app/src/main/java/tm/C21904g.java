package tm;

import android.content.res.Resources;
import android.widget.CompoundButton;
import com.aliexpress.aer.notifications.settings.platform.presentation.model.SettingToggle;
import kotlin.jvm.internal.Intrinsics;
import p434nm.C19486d;
import sm.C21579c;

/* renamed from: tm.g */
/* loaded from: classes4.dex */
public final class C21904g extends AbstractC21901d {

    /* renamed from: u */
    public final C19486d f65229u;

    /* renamed from: v */
    public final C21579c.a f65230v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21904g(C19486d binding, C21579c.a toggleListener) {
        super(binding, null);
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(toggleListener, "toggleListener");
        this.f65229u = binding;
        this.f65230v = toggleListener;
    }

    /* renamed from: U */
    public static final void m69951U(SettingToggle settingToggle, C21904g c21904g, CompoundButton compoundButton, boolean z11) {
        settingToggle.setChecked(z11);
        c21904g.f65230v.mo27354b(settingToggle);
    }

    /* renamed from: W */
    public static final void m69952W(C19486d c19486d, C21904g c21904g, CompoundButton compoundButton, boolean z11) throws Resources.NotFoundException {
        c19486d.f57146b.setChecked(!z11);
        c21904g.f65230v.mo27353a();
    }

    /* renamed from: R */
    public final void m69953R(SettingToggle data, boolean z11) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(data, "data");
        C19486d c19486d = this.f65229u;
        c19486d.f57146b.setOnCheckedChangeListener(null);
        c19486d.f57148d.setText(data.getTitle());
        c19486d.f57147c.setText(data.getDescription());
        if (z11 || !Intrinsics.areEqual(data.getNotificationType(), "mobile")) {
            c19486d.f57146b.setChecked(data.getIsChecked());
            m69955T(data);
        } else {
            c19486d.f57146b.setChecked(false);
            m69956V();
        }
    }

    /* renamed from: S */
    public final void m69954S(SettingToggle data) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(data, "data");
        C19486d c19486d = this.f65229u;
        c19486d.f57146b.setOnCheckedChangeListener(null);
        c19486d.f57146b.setChecked(data.getIsChecked());
        m69955T(data);
    }

    /* renamed from: T */
    public final void m69955T(final SettingToggle settingToggle) {
        this.f65229u.f57146b.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: tm.f
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                C21904g.m69951U(settingToggle, this, compoundButton, z11);
            }
        });
    }

    /* renamed from: V */
    public final void m69956V() {
        final C19486d c19486d = this.f65229u;
        c19486d.f57146b.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: tm.e
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) throws Resources.NotFoundException {
                C21904g.m69952W(c19486d, this, compoundButton, z11);
            }
        });
    }
}
