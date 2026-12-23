package com.store.exercisesb7.Controller;

import com.store.exercisesb7.Api.ApiResponse;
import com.store.exercisesb7.Model.NewsArticle;
import com.store.exercisesb7.Service.NewsArticleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/v1/news-article")
@RequiredArgsConstructor
public class NewsArticleController {
    private final NewsArticleService newsArticleService ;

    @GetMapping("/get")
    public ResponseEntity<?> getAllNewsArticles(){
        return ResponseEntity.status(200).body(newsArticleService.getAllNewsArticles());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addNewsArticle(@RequestBody @Valid NewsArticle article, Errors erros){
        if(erros.hasErrors()){
            String message = erros.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        newsArticleService.addNewsArticle(article);
        return ResponseEntity.status(200).body(new ApiResponse("newsArticle added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateNewsArticle(@PathVariable String id, @RequestBody @Valid NewsArticle article,
                                               Errors errors){

        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        if(newsArticleService.updateNewsArticle(id,article)){
            return ResponseEntity.status(200).body(new ApiResponse("newsArticle updated successfully"));
        }else{
            return ResponseEntity.status(400).body(new ApiResponse("newsArticle not found"));
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteNewsArticle(@PathVariable String id){
        if(newsArticleService.deleteNewsArticle(id)){
            return ResponseEntity.status(200).body(new ApiResponse("newsArticle deleted successfully"));
        }else{
            return ResponseEntity.status(400).body(new ApiResponse("newsArticle not found"));
        }
    }

    //publish
    @PutMapping("/publish-news-article/{id}/{publishDate}")
    public ResponseEntity<?> publishNewsArticle(@PathVariable String id, @PathVariable LocalDate publishDate){
        if(newsArticleService.publishNewsArticle(id,publishDate)){
            return ResponseEntity.status(200).body(new ApiResponse("newsArticle published successfully"));
        }else{
            return ResponseEntity.status(400).body(new ApiResponse("newsArticle not found"));

        }
    }

    @GetMapping("/get-all-published")
    public ResponseEntity<?> getAllPublishNewsArticles(){
        if(newsArticleService.getAllPublishedNewsArticles() == null){
            return ResponseEntity.status(400).body(new ApiResponse("there are no newsArticle are published yet"));
        }else{
            return ResponseEntity.status(200).body(newsArticleService.getAllPublishedNewsArticles());
        }
    }

    @GetMapping("/get-news-category/{category}")
    public ResponseEntity<?> getNewsArticleByCategory(@PathVariable String category){
        if(category.equalsIgnoreCase("politics") || category.equalsIgnoreCase("sports")
                || category.equalsIgnoreCase("technology")){
            if(newsArticleService.getNewsArticlesByCategory(category) == null){
                return ResponseEntity.status(400).body(new ApiResponse("there are no newsArticles in this Category"));
            }else{
                return ResponseEntity.status(200).body(newsArticleService.getNewsArticlesByCategory(category));
            }

        }else{
                return ResponseEntity.status(400).body(new ApiResponse("Category should be politics, sports , or technology"));
            }
    }
}


