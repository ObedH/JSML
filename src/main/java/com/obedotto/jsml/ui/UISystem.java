package com.obedotto.jsml.ui;

import com.obedotto.jsml.file.FileSystem;
import com.obedotto.jsml.ui.element.JSMLElement;
import com.obedotto.jsml.ui.state.UICreationState;

/**
 * Top level object for a Java swing application.
 * @since 1.0-SNAPSHOT
 * @author obedh
 * @version 1.0-SNAPSHOT
 */
public class UISystem {
    private final UILoader uiLoader;
    private final FileSystem fileSystem;
    private JSMLElement uiRoot;
    private UICreationState creationState;

    public UISystem() {
        uiLoader = new UILoader();
        creationState = UICreationState.EMPTY;
        fileSystem = new FileSystem();
    }

    public static UISystem create(){
        return new UISystem();
    }

    public UISystem load(String uiXMLIdentifier){
        return this;
    }

    public UISystem show(){
        return this;
    }

    public void run(String uiXMLIdentifier){

    }

}
