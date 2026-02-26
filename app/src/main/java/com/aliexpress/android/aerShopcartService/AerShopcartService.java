package com.aliexpress.android.aerShopcartService;

import androidx.view.LiveData;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.InterfaceC18448n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p473ou.InterfaceC19972b;
import p548r9.AbstractC20694c;

@Metadata(m57990d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H'¢\u0006\u0004\b\u0007\u0010\u000bJ\u0010\u0010\u0007\u001a\u00020\u0006H¦@¢\u0006\u0004\b\u0007\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H&¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0006H&¢\u0006\u0004\b\u0015\u0010\u0003R\"\u0010\u001a\u001a\u00020\r8&@&X§\u000e¢\u0006\u0012\u0012\u0004\b\u0019\u0010\u0003\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0010R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\r0\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m57991d2 = {"Lcom/aliexpress/android/aerShopcartService/AerShopcartService;", "Lr9/c;", "<init>", "()V", "Lou/b;", "callback", "", "updateShopcartCount", "(Lou/b;)V", "Lkotlinx/coroutines/n0;", "coroutineScope", "(Lkotlinx/coroutines/n0;Lou/b;)V", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "newValue", "setLocalShopcartCount", "(I)V", "", "addToCartNeedLogin", "()Z", "notifyShopcartChanged", "notifyShopcartCountChanged", "getShopCartCache", "()I", "setShopCartCache", "getShopCartCache$annotations", "shopCartCache", "Landroidx/lifecycle/LiveData;", "getShopcartCount", "()Landroidx/lifecycle/LiveData;", "shopcartCount", "module-aer-shopcart-service_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public abstract class AerShopcartService extends AbstractC20694c {
    @Deprecated(message = "use shopcartCount liveData")
    public static /* synthetic */ void getShopCartCache$annotations() {
    }

    public abstract boolean addToCartNeedLogin();

    public abstract int getShopCartCache();

    @NotNull
    public abstract LiveData getShopcartCount();

    public abstract void notifyShopcartChanged();

    public abstract void notifyShopcartCountChanged();

    public abstract void setLocalShopcartCount(int newValue);

    public abstract void setShopCartCache(int i11);

    @Nullable
    public abstract Object updateShopcartCount(@NotNull Continuation<? super Unit> continuation);

    @Deprecated(message = "Use suspend version")
    public abstract void updateShopcartCount(@NotNull InterfaceC18448n0 coroutineScope, @Nullable InterfaceC19972b callback);

    @Deprecated(message = "Use suspend version")
    public abstract void updateShopcartCount(@Nullable InterfaceC19972b callback);
}
