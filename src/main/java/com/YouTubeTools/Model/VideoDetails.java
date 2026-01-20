package com.YouTubeTools.Model;

import java.util.List;

import jakarta.persistence.Entity;


@Entity
public class VideoDetails {
	private String id;
	private String title;
	private String description;
	private List<String> tags;
	private String thumbnailUrl;
	private String channelTitle;
	private String publishedAt;
	
	

}
