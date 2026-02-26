package com.aliexpress.module.shopcart.service;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p548r9.AbstractC20694c;

@Metadata(m57990d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m57991d2 = {"Lcom/aliexpress/module/shopcart/service/IShopcartNavigationService;", "Lr9/c;", "<init>", "()V", "Landroid/os/Bundle;", "args", "Landroidx/fragment/app/Fragment;", "getShopcartFragment", "(Landroid/os/Bundle;)Landroidx/fragment/app/Fragment;", "module-shopcart-service_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public abstract class IShopcartNavigationService extends AbstractC20694c {
    @NotNull
    public abstract Fragment getShopcartFragment(@NotNull Bundle args);
}
