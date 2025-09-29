package org.opencv.android;

import android.content.Context;
import android.content.res.TypedArray;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import defpackage.ik;
import org.opencv.R$styleable;

/* loaded from: classes3.dex */
public class CameraGLSurfaceView extends GLSurfaceView {
    public org.opencv.android.a a;

    public interface a {
    }

    public CameraGLSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.CameraBridgeViewBase);
        int i = typedArrayObtainStyledAttributes.getInt(R$styleable.CameraBridgeViewBase_camera_id, -1);
        typedArrayObtainStyledAttributes.recycle();
        this.a = new ik(this);
        setCameraIndex(i);
        setEGLContextClientVersion(2);
        setRenderer(this.a);
        setRenderMode(0);
    }

    public a getCameraTextureListener() {
        return null;
    }

    @Override // android.opengl.GLSurfaceView
    public void onPause() {
        this.a.o();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        this.a.p();
    }

    public void setCameraIndex(int i) {
        this.a.r(i);
    }

    public void setCameraTextureListener(a aVar) {
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        super.surfaceChanged(surfaceHolder, i, i2, i3);
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        super.surfaceCreated(surfaceHolder);
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.a.C = false;
        super.surfaceDestroyed(surfaceHolder);
    }
}
