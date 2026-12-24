package com.example.streamflix.model;
public record Movie(long id, String title, String category, String year, String rating,
                    String description, String poster, String backdrop, String youtubeId, boolean featured) {}
