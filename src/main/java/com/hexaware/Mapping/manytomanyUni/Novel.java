
package com.hexaware.Mapping.manytomanyUni;


import javax.persistence.*;

@Entity
public class Novel {

    @Id
    private int novelId;
    private String title;

    public Novel() {}

    public Novel(int novelId, String title) {
        this.novelId = novelId;
        this.title = title;
    }

    // Getters and Setters

    public int getNovelId() {
        return novelId;
    }

    public void setNovelId(int novelId) {
        this.novelId = novelId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}

