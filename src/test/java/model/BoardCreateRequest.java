package model;
public class BoardCreateRequest {


    private String name;

    private String desc;
    private boolean defaultLists;
    private String prefs_permissionLevel;

    public BoardCreateRequest(String name) {
        this.name = name;
        this.defaultLists = true;
        this.prefs_permissionLevel = "private";
    }

    public String getName() {
        return name;
    }

    public String getDesc() {
        return desc;
    }

    public boolean isDefaultLists() {
        return defaultLists;
    }

    public String getPrefs_permissionLevel() {
        return prefs_permissionLevel;
    }

    public BoardCreateRequest setDesc(String desc) {
        this.desc = desc;
        return this;
    }

    public BoardCreateRequest setDefaultLists(boolean defaultLists) {
        this.defaultLists = defaultLists;
        return this;
    }

    public BoardCreateRequest setPrefs_permissionLevel(String level) {
        this.prefs_permissionLevel = level;
        return this;
    }
}
