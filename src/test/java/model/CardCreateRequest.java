package model;

public class CardCreateRequest {

    private String idList;
    private String name;
    private String desc;

    public CardCreateRequest(String idList, String name) {
        this.idList = idList;
        this.name = name;
    }

    public String getIdList() {
        return idList;
    }

    public String getName() {
        return name;
    }

    public String getDesc() {
        return desc;
    }

    public CardCreateRequest setDesc(String desc) {
        this.desc = desc;
        return this;
    }
}
