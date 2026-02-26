package androidx.core.app;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.annotation.RestrictTo;
import androidx.collection.C1390g0;
import androidx.core.view.AbstractC1678g;
import androidx.view.C2182x;
import androidx.view.FragmentC2151h0;
import androidx.view.InterfaceC2178v;
import androidx.view.Lifecycle;

@RestrictTo
/* loaded from: classes.dex */
public class ComponentActivity extends Activity implements InterfaceC2178v, AbstractC1678g.a {

    /* renamed from: a */
    public C1390g0 f5937a = new C1390g0();

    /* renamed from: b */
    public C2182x f5938b = new C2182x(this);

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a1 */
    public static boolean m6576a1(String[] strArr) {
        if (strArr != null && strArr.length > 0) {
            String str = strArr[0];
            str.getClass();
            switch (str) {
                case "--translation":
                    if (Build.VERSION.SDK_INT >= 31) {
                        return true;
                    }
                    break;
                case "--dump-dumpable":
                case "--list-dumpables":
                    return Build.VERSION.SDK_INT >= 33;
                case "--contentcapture":
                    return Build.VERSION.SDK_INT >= 29;
                case "--autofill":
                    return Build.VERSION.SDK_INT >= 26;
            }
        }
        return false;
    }

    @Override // androidx.core.view.AbstractC1678g.a
    /* renamed from: G */
    public boolean mo1541G(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    /* renamed from: U1 */
    public Lifecycle mo1133U1() {
        return this.f5938b;
    }

    /* renamed from: Z0 */
    public final boolean m6577Z0(String[] strArr) {
        return !m6576a1(strArr);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        View decorView = getWindow().getDecorView();
        if (decorView == null || !AbstractC1678g.m7593d(decorView, keyEvent)) {
            return AbstractC1678g.m7594e(this, decorView, this, keyEvent);
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        View decorView = getWindow().getDecorView();
        if (decorView == null || !AbstractC1678g.m7593d(decorView, keyEvent)) {
            return super.dispatchKeyShortcutEvent(keyEvent);
        }
        return true;
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FragmentC2151h0.m10356e(this);
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        this.f5938b.m10433k(Lifecycle.State.CREATED);
        super.onSaveInstanceState(bundle);
    }
}
