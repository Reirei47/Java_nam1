package main;

public abstract class MenuBase {
    protected Menuchinh main;

    public MenuBase(Menuchinh main){
        this.main = main;
    }

    public abstract void Menu();

}
