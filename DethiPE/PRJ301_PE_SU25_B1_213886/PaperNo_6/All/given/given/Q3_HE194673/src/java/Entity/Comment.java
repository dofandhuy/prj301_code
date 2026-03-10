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
public class Comment {
   private int CommentID;
   private String content;
   private Date CommentDate;
   private User account;

    public Comment() {
    }

    public Comment(int CommentID, String content, Date CommentDate, User account) {
        this.CommentID = CommentID;
        this.content = content;
        this.CommentDate = CommentDate;
        this.account = account;
    }

    public int getCommentID() {
        return CommentID;
    }

    public void setCommentID(int CommentID) {
        this.CommentID = CommentID;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Date getCommentDate() {
        return CommentDate;
    }

    public void setCommentDate(Date CommentDate) {
        this.CommentDate = CommentDate;
    }

    public User getAccount() {
        return account;
    }

    public void setAccount(User account) {
        this.account = account;
    }

    @Override
    public String toString() {
        return "Comment{" + "CommentID=" + CommentID + ", content=" + content + ", CommentDate=" + CommentDate + ", account=" + account + '}';
    }
   
}
