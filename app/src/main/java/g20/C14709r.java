package g20;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* renamed from: g20.r */
/* loaded from: classes5.dex */
public class C14709r extends AbstractC14706o {

    /* renamed from: g20.r$a */
    public class a extends ViewOutlineProvider {
        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (C14709r.this.f43578e.isEmpty()) {
                return;
            }
            outline.setPath(C14709r.this.f43578e);
        }
    }

    public C14709r(View view) {
        m51820l(view);
    }

    /* renamed from: l */
    private void m51820l(View view) {
        view.setOutlineProvider(new a());
    }

    @Override // g20.AbstractC14706o
    /* renamed from: b */
    public void mo51804b(View view) {
        view.setClipToOutline(!mo51812j());
        if (mo51812j()) {
            view.invalidate();
        } else {
            view.invalidateOutline();
        }
    }

    @Override // g20.AbstractC14706o
    /* renamed from: j */
    public boolean mo51812j() {
        return this.f43574a;
    }
}
