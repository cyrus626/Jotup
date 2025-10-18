package JotUp;

import java.util.LinkedList;

public class Jotup {
    private String  Title, Content, DateSaved;
    public static LinkedList<Jotup> Jottings = new LinkedList<>();
    public static String UserName;
    public static String UserPassword;
    // Getters

    public String getTitle(){
        return this.Title;
    }
    public String getContent(){
        return this.Content;
    }

    //setter(s)
    public void setContent(String content){
        Content = content;
    }
    public String getDateSaved(){
        return this.DateSaved;
    }

    // Constructor without need for setters

    //public Jotup(){}
    public Jotup(String title, String content, String dateSaved){
        this.Title = title;
        this.Content = content;
        this.DateSaved = dateSaved;
    }

    public String GetInfo(){
        return Title.concat(" ") + DateSaved;
    }

    public static Jotup GetOne(String searchKey){
        for(Jotup item: Jottings){
            if(item.Title.contains(searchKey)){
              return item;
            }
        }
        return null ;
    }
    @Override
    public boolean equals(Object o){
        if(this == o){
            return true;
        }else if(!(o instanceof Jotup jotup)){
            return false;
        }else{
            return Title.equals(jotup.Title);
        }
    }
    @Override
    public int hashCode(){
        return Title.hashCode();
    }
}