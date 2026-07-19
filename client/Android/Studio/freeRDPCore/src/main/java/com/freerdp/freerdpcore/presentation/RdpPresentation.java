package com.freerdp.freerdpcore.presentation;

import android.app.Presentation;
import android.content.Context;
import android.os.Bundle;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

public class RdpPresentation extends Presentation {

    private final View sessionView;

    public RdpPresentation(Context outerContext, Display display, View sessionView) {
        super(outerContext, display);
        this.sessionView = sessionView;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        FrameLayout container = new FrameLayout(getContext());
        container.setLayoutParams(new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 
                ViewGroup.LayoutParams.MATCH_PARENT));

        // If sessionView already has a parent, remove it first
        ViewGroup parent = (ViewGroup) sessionView.getParent();
        if (parent != null) {
            parent.removeView(sessionView);
        }

        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, 
                ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.gravity = android.view.Gravity.CENTER;
        
        container.addView(sessionView, layoutParams);
        container.setBackgroundColor(android.graphics.Color.BLACK);

        setContentView(container);
    }
}
