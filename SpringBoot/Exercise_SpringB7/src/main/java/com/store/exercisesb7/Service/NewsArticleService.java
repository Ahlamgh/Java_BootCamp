package com.store.exercisesb7.Service;

import com.store.exercisesb7.Model.NewsArticle;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;

@Service
public class NewsArticleService {

    ArrayList<NewsArticle> newsArticles = new ArrayList<>();

    //get all
    public ArrayList<NewsArticle> getAllNewsArticles(){
        return newsArticles;
    }

    //add one
    public void addNewsArticle(NewsArticle article){
        article.setPublished(false);
        newsArticles.add(article);
    }
    //update by id

    public boolean updateNewsArticle(String id, NewsArticle article){
        for(int i=0; i< newsArticles.size();i++){
            if(newsArticles.get(i).getId().equalsIgnoreCase(id)){
                newsArticles.set(i,article);
                return true;
            }
        }
        return false;
    }
    //delete:
    public boolean deleteNewsArticle(String id){
        for(NewsArticle news : newsArticles){
            if(news.getId().equalsIgnoreCase(id)){
                newsArticles.remove(news);
                return true;
            }
        }
        return false;
    }

    //publish
    public boolean publishNewsArticle(String id, LocalDate publishDate){
        for(NewsArticle article : newsArticles){
            if(article.getId().equalsIgnoreCase(id)){
                article.setPublished(true);
                article.setPublishDate(publishDate);
                return true;
            }
        }
        return false;
    }

    //all published News
    public ArrayList<NewsArticle> getAllPublishedNewsArticles(){
        ArrayList<NewsArticle> publishedNews = new ArrayList<>();
        for (NewsArticle a : newsArticles){
            if (a.isPublished()){
                publishedNews.add(a);
            }
        }
        if (publishedNews.isEmpty()){
            return null;
        }else{
            return publishedNews;
        }
    }

    //byCat
    public ArrayList<NewsArticle> getNewsArticlesByCategory(String category){
        ArrayList<NewsArticle> result = new ArrayList<>();
        for(NewsArticle n : newsArticles){
            if(n.getCategory().equalsIgnoreCase(category)){
                result.add(n);
            }
        }
        if(result.isEmpty()){
            return null;
        }else{
            return result;
        }
    }
}
