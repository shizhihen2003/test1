package com.king.wechat.qrcode.scanning;

import com.king.camera.scan.BaseCameraScanActivity;
import com.king.view.viewfinderview.ViewfinderView;
import defpackage.a4;
import defpackage.fo2;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class WeChatCameraScanActivity extends BaseCameraScanActivity<List<String>> {
    public ViewfinderView d;

    @Override // com.king.camera.scan.BaseCameraScanActivity
    public a4 H() {
        return new fo2();
    }

    @Override // com.king.camera.scan.BaseCameraScanActivity
    public int L() {
        return R$layout.wechat_camera_scan;
    }

    @Override // com.king.camera.scan.BaseCameraScanActivity
    public void O() {
        int iW = W();
        if (iW != -1 && iW != 0) {
            this.d = (ViewfinderView) findViewById(iW);
        }
        super.O();
    }

    public int W() {
        return R$id.viewfinderView;
    }
}
