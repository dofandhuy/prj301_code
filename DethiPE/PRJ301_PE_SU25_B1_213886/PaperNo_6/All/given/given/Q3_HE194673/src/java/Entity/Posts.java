/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entity;

import java.util.Date;

/**
 *
 * @author Admin
 */
public class Posts {
    private int PostID;
    private String content;
    private Date PostDate;
    private User account;

    public Posts() {
    }

    public Posts(int PostID, String content, Date PostDate, User account) {
        this.PostID = PostID;
        this.content = content;
        this.PostDate = PostDate;
        this.account = account;
    }

    public int getPostID() {
        return PostID;
    }

    public void setPostID(int PostID) {
        this.PostID = PostID;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Date getPostDate() {
        return PostDate;
    }

    public void setPostDate(Date PostDate) {
        this.PostDate = PostDate;
    }

    public User getAccount() {
        return account;
    }

    public void setAccount(User account) {
        this.account = account;
    }

    @Override
    public String toString() {
        return "Posts{" + "PostID=" + PostID + ", content=" + content + ", PostDate=" + PostDate + ", account=" + account + '}';
    }
    
}
