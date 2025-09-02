package com.obedotto.demo;

import com.obedotto.jsml.ui.UISystem;

public class JSMLDemo {

    private final UISystem uiSystem;

    public JSMLDemo(){
        this.uiSystem = UISystem.create()
                .load("demo:ui.main")
                .show();
    }

    public void start() {

    }
}
