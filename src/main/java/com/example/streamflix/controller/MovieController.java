package com.example.streamflix.controller;
import com.example.streamflix.model.Movie;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.stream.Collectors;
@RestController
@RequestMapping("/api/movies")
public class MovieController {
  private static final List<Movie> MOVIES = List.of(
    new Movie(1,"The Last Horizon","Sci-Fi","2025","U/A 13+","A stranded pilot discovers a signal that could change humanity's future.","https://images.unsplash.com/photo-1446776811953-b23d57bd21aa?w=500","https://images.unsplash.com/photo-1462331940025-496dfbfc7564?w=1600","aqz-KE-bpKQ",true),
    new Movie(2,"Shadow Protocol","Action","2024","U/A 16+","An intelligence analyst races to stop a cyber operation before sunrise.","https://images.unsplash.com/photo-1519608487953-e999c86e7455?w=500","https://images.unsplash.com/photo-1519608487953-e999c86e7455?w=1600","ScMzIvxBSi4",false),
    new Movie(3,"Beyond the Blue","Drama","2023","U/A 13+","Two friends take one unforgettable journey along the coast.","https://images.unsplash.com/photo-1500530855697-b586d89ba3ee?w=500","https://images.unsplash.com/photo-1500530855697-b586d89ba3ee?w=1600","ysz5S6PUM-U",false),
    new Movie(4,"Neon City","Sci-Fi","2025","U/A 16+","In a city run by algorithms, one engineer finds a human flaw.","https://images.unsplash.com/photo-1519608487953-e999c86e7455?w=500","https://images.unsplash.com/photo-1519608487953-e999c86e7455?w=1600","2Vv-BfVoq4g",false),
    new Movie(5,"Wild Trails","Adventure","2022","U","A wildlife photographer follows a mysterious migration.","https://images.unsplash.com/photo-1472396961693-142e6e269027?w=500","https://images.unsplash.com/photo-1472396961693-142e6e269027?w=1600","ScMzIvxBSi4",false),
    new Movie(6,"The Deep","Thriller","2024","U/A 16+","A research crew receives an impossible transmission from below.","https://images.unsplash.com/photo-1518837695005-2083093ee35b?w=500","https://images.unsplash.com/photo-1518837695005-2083093ee35b?w=1600","aqz-KE-bpKQ",false),
    new Movie(7,"Midnight Run","Action","2023","U/A 13+","A courier has one night to deliver a package across the city.","https://images.unsplash.com/photo-1480714378408-67cf0d13bc1b?w=500","https://images.unsplash.com/photo-1480714378408-67cf0d13bc1b?w=1600","ysz5S6PUM-U",false),
    new Movie(8,"Little Wonders","Comedy","2024","U","A small-town inventor turns everyday problems into big adventures.","https://images.unsplash.com/photo-1470225620780-dba8ba36b745?w=500","https://images.unsplash.com/photo-1470225620780-dba8ba36b745?w=1600","ScMzIvxBSi4",false)
  );
  @GetMapping public List<Movie> all(@RequestParam(required=false) String q, @RequestParam(required=false) String category) {
    return MOVIES.stream().filter(m -> q == null || q.isBlank() || m.title().toLowerCase().contains(q.toLowerCase()) || m.description().toLowerCase().contains(q.toLowerCase()))
      .filter(m -> category == null || category.isBlank() || category.equalsIgnoreCase("All") || m.category().equalsIgnoreCase(category)).collect(Collectors.toList());
  }
  @GetMapping("/{id}") public Movie one(@PathVariable long id) { return MOVIES.stream().filter(m -> m.id()==id).findFirst().orElseThrow(); }
}
