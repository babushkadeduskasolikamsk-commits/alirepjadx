package com.aliexpress.framework.module.adapter;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.framework.module.adapter.InterfaceC7944a;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.AbstractC8194m;
import java.util.ArrayList;
import java.util.HashMap;
import p546r7.AbstractC20679a;
import p563rq.AbstractC20859d;
import p563rq.AbstractC20860e;
import p563rq.AbstractC20861f;

/* loaded from: classes4.dex */
public class OverflowAdapter extends BaseAdapter implements InterfaceC7944a {

    /* renamed from: a */
    public LayoutInflater f24496a;

    /* renamed from: b */
    public Activity f24497b;

    /* renamed from: c */
    public InterfaceC7944a.a f24498c;

    /* renamed from: d */
    public View.OnClickListener f24499d;

    /* renamed from: e */
    public String f24500e;

    /* renamed from: f */
    public ArrayList f24501f = new ArrayList();

    public enum OverflowItemType {
        ItemHome,
        ItemMyAccount,
        ItemCart,
        ItemWishList,
        ItemMessage,
        ItemSettings
    }

    public enum OverflowType {
        All,
        WithOutCard
    }

    /* renamed from: com.aliexpress.framework.module.adapter.OverflowAdapter$a */
    public class ViewOnClickListenerC7941a implements View.OnClickListener {
        public ViewOnClickListenerC7941a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C7943c c7943c = (C7943c) view.getTag();
            if (c7943c == null) {
                return;
            }
            C7942b c7942b = (C7942b) OverflowAdapter.this.f24501f.get(c7943c.f24510c);
            Nav navM30756J = Nav.m30740h(OverflowAdapter.this.f24497b).m30756J(67108864);
            OverflowItemType overflowItemType = c7942b.f24503a;
            if (overflowItemType == OverflowItemType.ItemWishList) {
                new Bundle().putInt("WISHLIST_ID", 0);
            } else if (overflowItemType == OverflowItemType.ItemMessage) {
                OverflowAdapter.this.f24497b.overridePendingTransition(0, 0);
            }
            navM30756J.m30750D(c7942b.f24505c);
            String str = c7942b.f24506d;
            if (str != null) {
                OverflowAdapter.this.m29943f(str);
            }
            if (OverflowAdapter.this.f24498c != null) {
                OverflowAdapter.this.f24498c.mo29944a();
            }
        }
    }

    /* renamed from: com.aliexpress.framework.module.adapter.OverflowAdapter$b */
    public class C7942b {

        /* renamed from: a */
        public OverflowItemType f24503a;

        /* renamed from: b */
        public int f24504b;

        /* renamed from: c */
        public String f24505c;

        /* renamed from: d */
        public String f24506d;

        public C7942b(OverflowItemType overflowItemType, int i11, String str, String str2) {
            this.f24503a = overflowItemType;
            this.f24504b = i11;
            this.f24505c = str;
            this.f24506d = str2;
        }
    }

    /* renamed from: com.aliexpress.framework.module.adapter.OverflowAdapter$c */
    public class C7943c {

        /* renamed from: a */
        public TextView f24508a;

        /* renamed from: b */
        public OverflowItemType f24509b;

        /* renamed from: c */
        public int f24510c;

        public C7943c() {
        }
    }

    public OverflowAdapter(Activity activity, OverflowType overflowType, String str) {
        this.f24497b = activity;
        this.f24500e = str;
        this.f24496a = LayoutInflater.from(activity);
        this.f24501f.add(new C7942b(OverflowItemType.ItemHome, AbstractC20861f.f61773k, "https://m.aliexpress.com/home.htm", "HomeInOverflow"));
        this.f24501f.add(new C7942b(OverflowItemType.ItemMyAccount, AbstractC20861f.f61775m, "https://aliexpress.ru/account.html", "MyAliExpressInOverflow"));
        this.f24501f.add(new C7942b(OverflowItemType.ItemCart, AbstractC20861f.f61772j, "https://m.aliexpress.com/shopcart/detail.htm", "ShopCartInOverflow"));
        this.f24501f.add(new C7942b(OverflowItemType.ItemWishList, AbstractC20861f.f61760C, "https://aliexpress.ru/wishlist/wish_list_product_list.htm", "WishListInOverflow"));
        this.f24501f.add(new C7942b(OverflowItemType.ItemMessage, AbstractC20861f.f61774l, "https://msg.aliexpress.com/buyerMsgList.htm", "MessagesInOverflow"));
        this.f24501f.add(new C7942b(OverflowItemType.ItemSettings, AbstractC20861f.f61759B, "https://m.aliexpress.com/app/my_account_settings.html", "SettingsInOverflow"));
        if (overflowType == OverflowType.WithOutCard) {
            this.f24501f.remove(2);
        }
        this.f24499d = new ViewOnClickListenerC7941a();
    }

    @Override // com.aliexpress.framework.module.adapter.InterfaceC7944a
    /* renamed from: a */
    public void mo29942a(InterfaceC7944a.a aVar) {
        this.f24498c = aVar;
    }

    /* renamed from: f */
    public final void m29943f(String str) {
        try {
            HashMap map = new HashMap();
            map.put("deviceId", AbstractC20679a.m66169c(this.f24497b));
            if (AbstractC8194m.m30886g(this.f24500e)) {
                this.f24500e = "Overflow";
            }
            TrackUtil.onUserClick(this.f24500e, str, map);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f24501f.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i11) {
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i11) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i11, View view, ViewGroup viewGroup) {
        C7943c c7943c = new C7943c();
        View viewInflate = this.f24496a.inflate(AbstractC20860e.f61756b, (ViewGroup) null);
        viewInflate.setOnClickListener(this.f24499d);
        c7943c.f24508a = (TextView) viewInflate.findViewById(AbstractC20859d.f61749e);
        viewInflate.setTag(c7943c);
        C7942b c7942b = (C7942b) this.f24501f.get(i11);
        if (c7942b != null) {
            c7943c.f24508a.setText(c7942b.f24504b);
            c7943c.f24509b = c7942b.f24503a;
            c7943c.f24510c = i11;
        }
        return viewInflate;
    }
}
