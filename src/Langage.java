public enum Langage {
    ANGLAIS("EN","La langue anglaise"),
    FRANCAIS("FR","La langue francaise"),
    ASPAGNOL("ES","La langue espagnole");

    private final String code;
    private final String Description;
    Langage(String code,String description){
        this.code = code;
        this.Description = description;
    }

    public String getCode() {
        return code;
    }
    public String getDescription(){
        return Description;
    }
    public static Langage findLangage(String cod){
        for(Langage v : values()){
            if(v.name().equalsIgnoreCase(cod) || v.code.equalsIgnoreCase(cod) || v.Description.equalsIgnoreCase(cod))
                return v;
        }
        return null;
    }
}
