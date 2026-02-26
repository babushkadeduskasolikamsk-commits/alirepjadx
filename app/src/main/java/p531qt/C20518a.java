package p531qt;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import at.AbstractC3086a;
import at.AbstractC3087b;
import com.aliexpress.module.share.service.unit.IShareUnit;
import com.aliexpress.module.share.service.unit.UnitInfo;
import java.util.ArrayList;
import java.util.List;

/* renamed from: qt.a */
/* loaded from: classes4.dex */
public class C20518a extends RecyclerView.Adapter {

    /* renamed from: d */
    public List f60303d = new ArrayList();

    /* renamed from: e */
    public b f60304e;

    /* renamed from: qt.a$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f60305a;

        /* renamed from: b */
        public final /* synthetic */ IShareUnit f60306b;

        public a(int i11, IShareUnit iShareUnit) {
            this.f60305a = i11;
            this.f60306b = iShareUnit;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C20518a.this.f60304e != null) {
                C20518a.this.f60304e.mo64930a(this.f60305a, this.f60306b);
            }
        }
    }

    /* renamed from: qt.a$b */
    public interface b {
        /* renamed from: a */
        void mo64930a(int i11, IShareUnit iShareUnit);

        /* renamed from: b */
        void mo64931b(UnitInfo unitInfo);
    }

    /* renamed from: qt.a$c */
    public static class c extends RecyclerView.AbstractC2584z {

        /* renamed from: u */
        public ImageView f60308u;

        /* renamed from: v */
        public TextView f60309v;

        public c(View view) {
            super(view);
            this.f60308u = (ImageView) view.findViewById(AbstractC3086a.f11241e);
            this.f60309v = (TextView) view.findViewById(AbstractC3086a.f11251o);
        }
    }

    public C20518a(List list, b bVar) {
        if (list != null && !list.isEmpty()) {
            this.f60303d.addAll(list);
        }
        this.f60304e = bVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: K, reason: merged with bridge method [inline-methods] */
    public void mo11318x(c cVar, int i11) {
        IShareUnit iShareUnit = (IShareUnit) this.f60303d.get(i11);
        if (iShareUnit != null && iShareUnit.getUnitInfo() != null) {
            UnitInfo unitInfo = iShareUnit.getUnitInfo();
            cVar.f60309v.setText(unitInfo.getDisplayName());
            cVar.f60308u.setImageDrawable(unitInfo.getIconDrawable());
            cVar.f9228a.setTag(unitInfo.getPkgId());
            b bVar = this.f60304e;
            if (bVar != null) {
                bVar.mo64931b(unitInfo);
            }
        }
        cVar.f9228a.setOnClickListener(new a(i11, iShareUnit));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: L, reason: merged with bridge method [inline-methods] */
    public c mo11319z(ViewGroup viewGroup, int i11) {
        return new c(LayoutInflater.from(viewGroup.getContext()).inflate(AbstractC3087b.f11261g, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: g */
    public int mo11122g() {
        return this.f60303d.size();
    }
}
