package model;

public enum TypeEducation {
    FP("fp"),
    BACHILLERATO("bachiller"),
    ESO("eso");


    String name;
    private TypeEducation(String name) {
        this.name = name();
    }

}
