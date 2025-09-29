package com.yalantis.ucrop;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.k;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.react.uimanager.ViewProps;
import com.yalantis.ucrop.a;
import com.yalantis.ucrop.c;
import com.yalantis.ucrop.model.AspectRatio;
import defpackage.de0;
import defpackage.h20;
import defpackage.me;
import defpackage.mk0;
import defpackage.mr0;
import defpackage.ne;
import defpackage.oh2;
import defpackage.p7;
import defpackage.ph2;
import defpackage.yw;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class UCropMultipleActivity extends AppCompatActivity implements b {
    public String a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public boolean i;
    public com.yalantis.ucrop.a m;
    public int n;
    public ArrayList p;
    public ArrayList q;
    public String s;
    public c t;
    public boolean u;
    public boolean v;
    public ArrayList w;
    public final List j = new ArrayList();
    public final LinkedHashMap r = new LinkedHashMap();
    public final HashSet x = new HashSet();

    public class a implements c.b {
        public a() {
        }

        @Override // com.yalantis.ucrop.c.b
        public void a(int i, View view) {
            if (UCropMultipleActivity.this.v) {
                return;
            }
            if (UCropMultipleActivity.this.x.contains(UCropMultipleActivity.this.O((String) UCropMultipleActivity.this.p.get(i)))) {
                Toast.makeText(UCropMultipleActivity.this.getApplicationContext(), UCropMultipleActivity.this.getString(R$string.ucrop_not_crop), 0).show();
                return;
            }
            if (UCropMultipleActivity.this.t.c() == i) {
                return;
            }
            UCropMultipleActivity.this.t.notifyItemChanged(UCropMultipleActivity.this.t.c());
            UCropMultipleActivity.this.t.f(i);
            UCropMultipleActivity.this.t.notifyItemChanged(i);
            UCropMultipleActivity.this.Z((com.yalantis.ucrop.a) UCropMultipleActivity.this.j.get(i), i);
        }
    }

    static {
        androidx.appcompat.app.c.I(true);
    }

    private void R() {
        Intent intent = getIntent();
        boolean booleanExtra = intent.getBooleanExtra("com.yalantis.ucrop.isDarkStatusBarBlack", false);
        int intExtra = intent.getIntExtra("com.yalantis.ucrop.StatusBarColor", yw.b(this, R$color.ucrop_color_statusbar));
        this.d = intExtra;
        mr0.a(this, intExtra, intExtra, booleanExtra);
    }

    private void W(int i) {
        Window window = getWindow();
        if (window != null) {
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(i);
        }
    }

    private void X() {
        W(this.d);
        Toolbar toolbar = (Toolbar) findViewById(R$id.toolbar);
        toolbar.setBackgroundColor(this.c);
        toolbar.setTitleTextColor(this.g);
        TextView textView = (TextView) toolbar.findViewById(R$id.toolbar_title);
        textView.setTextColor(this.g);
        textView.setText(this.a);
        textView.setTextSize(this.b);
        Drawable drawableMutate = p7.b(this, this.e).mutate();
        drawableMutate.setColorFilter(me.a(this.g, ne.SRC_ATOP));
        toolbar.setNavigationIcon(drawableMutate);
        setSupportActionBar(toolbar);
        androidx.appcompat.app.a supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.s(false);
        }
    }

    private void Y(Intent intent) throws Resources.NotFoundException {
        this.w = getIntent().getParcelableArrayListExtra("com.yalantis.ucrop.MultipleAspectRatio");
        this.u = intent.getBooleanExtra("com.yalantis.ucrop.ForbidCropGifWebp", false);
        this.s = intent.getStringExtra("com.yalantis.ucrop.CropOutputFileName");
        this.d = intent.getIntExtra("com.yalantis.ucrop.StatusBarColor", yw.b(this, R$color.ucrop_color_statusbar));
        this.c = intent.getIntExtra("com.yalantis.ucrop.ToolbarColor", yw.b(this, R$color.ucrop_color_toolbar));
        this.g = intent.getIntExtra("com.yalantis.ucrop.UcropToolbarWidgetColor", yw.b(this, R$color.ucrop_color_toolbar_widget));
        this.e = intent.getIntExtra("com.yalantis.ucrop.UcropToolbarCancelDrawable", R$drawable.ucrop_ic_cross);
        this.f = intent.getIntExtra("com.yalantis.ucrop.UcropToolbarCropDrawable", R$drawable.ucrop_ic_done);
        this.a = intent.getStringExtra("com.yalantis.ucrop.UcropToolbarTitleText");
        this.b = intent.getIntExtra("com.yalantis.ucrop.UcropToolbarTitleTextSize", 18);
        String string = this.a;
        if (string == null) {
            string = getResources().getString(R$string.ucrop_label_edit_photo);
        }
        this.a = string;
        X();
    }

    public final int N() {
        ArrayList<String> stringArrayList;
        Bundle extras = getIntent().getExtras();
        if (extras == null || (stringArrayList = extras.getStringArrayList("com.yalantis.ucrop.SkipCropMimeType")) == null || stringArrayList.size() <= 0) {
            return 0;
        }
        this.x.addAll(stringArrayList);
        int i = -1;
        for (int i2 = 0; i2 < this.p.size(); i2++) {
            i++;
            if (!this.x.contains(O((String) this.p.get(i2)))) {
                break;
            }
        }
        if (i == -1 || i > this.j.size()) {
            return 0;
        }
        return i;
    }

    public final String O(String str) {
        return de0.j(str) ? de0.f(this, Uri.parse(str)) : de0.f(this, Uri.fromFile(new File(str)));
    }

    public final String P() {
        String stringExtra = getIntent().getStringExtra("com.yalantis.ucrop.CropOutputDir");
        File file = (stringExtra == null || "".equals(stringExtra)) ? new File(getExternalFilesDir(Environment.DIRECTORY_PICTURES).getAbsolutePath(), "Sandbox") : new File(stringExtra);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath() + File.separator;
    }

    public final void Q(Intent intent) {
        Throwable thA = oh2.a(intent);
        if (thA != null) {
            Toast.makeText(this, thA.getMessage(), 1).show();
        } else {
            Toast.makeText(this, "Unexpected error", 0).show();
        }
    }

    public final void S(Intent intent) {
        String string;
        int i = 0;
        this.v = intent.getBooleanExtra("com.yalantis.ucrop.ForbidSkipCrop", false);
        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("com.yalantis.ucrop.CropTotalDataSource");
        if (stringArrayListExtra == null || stringArrayListExtra.size() <= 0) {
            throw new IllegalArgumentException("Missing required parameters, count cannot be less than 1");
        }
        this.p = new ArrayList();
        this.q = new ArrayList();
        while (i < stringArrayListExtra.size()) {
            String str = stringArrayListExtra.get(i);
            this.r.put(str, new JSONObject());
            String strG = de0.j(str) ? de0.g(this, Uri.parse(str)) : str;
            String strO = O(str);
            if (de0.s(strG) || de0.q(strO) || de0.o(strO)) {
                this.q.add(str);
            } else {
                this.p.add(str);
                Bundle extras = intent.getExtras();
                if (extras != null) {
                    Uri uriFromFile = (de0.j(str) || de0.p(str)) ? Uri.parse(str) : Uri.fromFile(new File(str));
                    String strI = de0.i(this, this.u, uriFromFile);
                    if (TextUtils.isEmpty(this.s)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(de0.c("CROP_" + (i + 1)));
                        sb.append(strI);
                        string = sb.toString();
                    } else {
                        string = (i + 1) + de0.b() + "_" + this.s;
                    }
                    Uri uriFromFile2 = Uri.fromFile(new File(P(), string));
                    extras.putParcelable("com.yalantis.ucrop.InputUri", uriFromFile);
                    extras.putParcelable("com.yalantis.ucrop.OutputUri", uriFromFile2);
                    ArrayList arrayList = this.w;
                    AspectRatio aspectRatio = (arrayList == null || arrayList.size() <= i) ? null : (AspectRatio) this.w.get(i);
                    extras.putFloat("com.yalantis.ucrop.AspectRatioX", aspectRatio != null ? aspectRatio.c() : -1.0f);
                    extras.putFloat("com.yalantis.ucrop.AspectRatioY", aspectRatio != null ? aspectRatio.d() : -1.0f);
                    this.j.add(com.yalantis.ucrop.a.B(extras));
                }
            }
            i++;
        }
        if (this.p.size() == 0) {
            throw new IllegalArgumentException("No clipping data sources are available");
        }
        V();
        Z((com.yalantis.ucrop.a) this.j.get(N()), N());
        this.t.f(N());
    }

    public final void T(Intent intent) throws JSONException {
        try {
            String stringExtra = intent.getStringExtra("com.yalantis.ucrop.CropInputOriginal");
            JSONObject jSONObject = (JSONObject) this.r.get(stringExtra);
            Uri uriB = oh2.b(intent);
            jSONObject.put("outPutPath", uriB != null ? uriB.getPath() : "");
            jSONObject.put("imageWidth", oh2.g(intent));
            jSONObject.put("imageHeight", oh2.d(intent));
            jSONObject.put("offsetX", oh2.e(intent));
            jSONObject.put("offsetY", oh2.f(intent));
            jSONObject.put(ViewProps.ASPECT_RATIO, oh2.c(intent));
            this.r.put(stringExtra, jSONObject);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void U() {
        JSONArray jSONArray = new JSONArray();
        Iterator it = this.r.entrySet().iterator();
        while (it.hasNext()) {
            jSONArray.put((JSONObject) ((Map.Entry) it.next()).getValue());
        }
        Intent intent = new Intent();
        intent.putExtra("output", jSONArray.toString());
        setResult(-1, intent);
        finish();
    }

    public final void V() {
        RecyclerView recyclerView = (RecyclerView) findViewById(R$id.recycler_gallery);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(0);
        recyclerView.setLayoutManager(linearLayoutManager);
        if (recyclerView.getItemDecorationCount() == 0) {
            recyclerView.addItemDecoration(new mk0(Integer.MAX_VALUE, h20.a(this, 6.0f), true));
        }
        recyclerView.setLayoutAnimation(AnimationUtils.loadLayoutAnimation(this, R$anim.ucrop_layout_animation_fall_down));
        recyclerView.setBackgroundResource(getIntent().getIntExtra("com.yalantis.ucrop.GalleryBarBackground", R$drawable.ucrop_gallery_bg));
        c cVar = new c(this.p);
        this.t = cVar;
        cVar.setOnItemClickListener(new a());
        recyclerView.setAdapter(this.t);
    }

    public final void Z(com.yalantis.ucrop.a aVar, int i) {
        k kVarO = getSupportFragmentManager().o();
        if (aVar.isAdded()) {
            kVarO.m(this.m).t(aVar);
            aVar.x();
        } else {
            com.yalantis.ucrop.a aVar2 = this.m;
            if (aVar2 != null) {
                kVarO.m(aVar2);
            }
            kVarO.b(R$id.fragment_container, aVar, com.yalantis.ucrop.a.E + "-" + i);
        }
        this.n = i;
        this.m = aVar;
        kVarO.h();
    }

    @Override // com.yalantis.ucrop.b
    public void c(a.i iVar) throws JSONException {
        int i = iVar.a;
        if (i != -1) {
            if (i != 96) {
                return;
            }
            Q(iVar.b);
            return;
        }
        int size = this.n + this.q.size();
        int size2 = (this.q.size() + this.p.size()) - 1;
        T(iVar.b);
        if (size == size2) {
            U();
            return;
        }
        int i2 = this.n + 1;
        String strO = O((String) this.p.get(i2));
        while (this.x.contains(strO)) {
            if (i2 == size2) {
                U();
                return;
            } else {
                i2++;
                strO = O((String) this.p.get(i2));
            }
        }
        Z((com.yalantis.ucrop.a) this.j.get(i2), i2);
        c cVar = this.t;
        cVar.notifyItemChanged(cVar.c());
        this.t.f(i2);
        c cVar2 = this.t;
        cVar2.notifyItemChanged(cVar2.c());
    }

    @Override // com.yalantis.ucrop.b
    public void f(boolean z) {
        this.i = z;
        supportInvalidateOptionsMenu();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        R();
        setContentView(R$layout.ucrop_activity_multiple);
        Y(getIntent());
        S(getIntent());
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R$menu.ucrop_menu_activity, menu);
        MenuItem menuItemFindItem = menu.findItem(R$id.menu_loader);
        Drawable icon = menuItemFindItem.getIcon();
        if (icon != null) {
            try {
                icon.mutate();
                icon.setColorFilter(me.a(this.g, ne.SRC_ATOP));
                menuItemFindItem.setIcon(icon);
            } catch (IllegalStateException e) {
                e.printStackTrace();
            }
            ((Animatable) menuItemFindItem.getIcon()).start();
        }
        MenuItem menuItemFindItem2 = menu.findItem(R$id.menu_crop);
        Drawable drawableD = yw.d(this, this.f);
        if (drawableD == null) {
            return true;
        }
        drawableD.mutate();
        drawableD.setColorFilter(me.a(this.g, ne.SRC_ATOP));
        menuItemFindItem2.setIcon(drawableD);
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        ph2.a();
        super.onDestroy();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R$id.menu_crop) {
            com.yalantis.ucrop.a aVar = this.m;
            if (aVar != null && aVar.isAdded()) {
                this.m.w();
            }
        } else if (menuItem.getItemId() == 16908332) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        menu.findItem(R$id.menu_crop).setVisible(!this.i);
        menu.findItem(R$id.menu_loader).setVisible(this.i);
        return super.onPrepareOptionsMenu(menu);
    }
}
