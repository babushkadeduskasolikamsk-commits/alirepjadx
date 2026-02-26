package p783yj;

import android.text.Editable;
import android.text.TextWatcher;
import com.aliexpress.aer.kernel.design.searchbar.AerSearchBar;

/* renamed from: yj.f */
/* loaded from: classes4.dex */
public final class C23233f implements TextWatcher {

    /* renamed from: a */
    public final /* synthetic */ AerSearchBar f69211a;

    public C23233f(AerSearchBar aerSearchBar) {
        this.f69211a = aerSearchBar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        this.f69211a.m22636K();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }
}
