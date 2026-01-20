package com.YouTubeTools.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.util.UriBuilder;

import com.YouTubeTools.Model.SearchVideo;
import com.YouTubeTools.Model.Video;

import lombok.Data;

@Service

public class YouTubeService {

    private final WebClient.Builder webClientBuilder;

    public YouTubeService(WebClient.Builder webClientBuilder) {
        this.webClientBuilder = webClientBuilder;
    }

    @Value("${youtube.api.key}")
    private String apiKey;

    @Value("${youtube.api.base.url}")
    private String baseUrl;

    @Value("${youtube.api.max.related.video}")
    private int maxRelatedVideo;

    public SearchVideo searchVideos(String videoTitle) {
        List<String> videoIds = searchForVideoIds(videoTitle);
        // TODO: map videoIds to SearchVideo
        return null;
        
        if(videoIds.isEmpty()) {
        	searchVideo.builder()
        	.primaryVideo(null)
        	.relatedVideo(Collections.emptyList())
        	build();
        }
        
        String primaryVideoId=videoIds.get(0);
        List<String> relatedVideoIds=videoIds.subList(1,Math.min(videoIds.size(),maxRelatedVideos));
        
        Video primaryVideo=getVideoById(primaryVideoId);
        List<Video> relatedVideos=new ArrayList<>();
        
        for(String id:relatedVideoIds) {
        	Video video=getVideoByIds(id);
        	
        	
        	if(video!=null) {
        		relatedVideos.add(video);
        	}
        }
        return SearchVideo.builder().
        		primaryVideo(primaryVideo)
        	    .relatedVideos(relatedVideos)
    	        .build());
        
        		
    	primaryVideo(primaryVideo);
    	relatedVideos(relatedVideos)
    	.build());
        
    }
    

    private List<String> searchForVideoIds(String videoTitle) {

        SearchApiResponse response = webClientBuilder
                .baseUrl(baseUrl)
                .build()
                .get()
                .uri((UriBuilder uriBuilder) -> uriBuilder
                        .path("/search")
                        .queryParam("part", "snippet")
                        .queryParam("q", videoTitle)
                        .queryParam("type", "video")
                        .queryParam("maxResults", maxRelatedVideo)
                        .queryParam("key", apiKey)
                        .build())
                .retrieve()
                .bodyToMono(SearchApiResponse.class)
                .block();

        if (response == null || response.items == null) {
            return Collections.emptyList();
        }

        List<String> videoIds = new ArrayList<>();
        for (SearchItem item : response.items) {
            if (item.id != null && item.id.videoId != null) {
                videoIds.add(item.id.videoId);
            }
        }
        

        return videoIds;
    }
    
    private Video getVideoDetails() {
    	VideoApiResponse response=webClientBuilder.baseUrl(baseUrl).build()
    			.get()
    			.uri(uriBuilder->uriBuilder
    					.path("/videos")
    					.queryparam("part","snippet")
    					.queryparam("id",videoId)
    					.queryparam("key",apipKey)
    					.build))
				.retrieve()
				.bodyToMono(VideoApiResponse.class)
				.build();
				
		if(response==null || response.item==null) {
			return null;
			
		}
		Snippet snippet=response.items.isEmpty();
		String thumbnalUrl=snippet.thumbnails.getBestThumbnailUrl();
		
		return VideoDetails.builder()
				.id(videoId)
				.titile(snippet.title)
				.description(snippet.description)
				.tags(snippet.tags==null ? Collections.emptyList() :snippet.tags)
				.thumbnailUrl(thumnailUrl)
				.channelTitle(snppet.channelTitle)
				.publishedAt(snippet.publishedAt)
				.build();
    	
    }

    
    private Video getVideoByIds() {
    	VideoApiResponse response=webClientBuilder.baseUrl(baseUrl).build()
    			.get()
    			.uri(uriBuilder->uriBuilder
    					.path("/videos")
    					.queryparam("part","snippet")
    					.queryparam("id",videoId)
    					.queryparam("key",apipKey)
    					.build))
				.retrieve()
				.bodyToMono(VideoApiResponse.class)
				.build();
				
		if(response==null || response.item==null) {
			return null;
		}
		
    	
    }

    @Data
    static class SearchApiResponse {
        private List<SearchItem> items;
    }

    @Data
    static class SearchItem {
        private Id id;
    }

    @Data
    static class Id {
        private String videoId;
    }
    @Data
	static class VideoApiResponse {
		List<VideoItem> items;
	}
    @Data
    static class VideoItem{
    	Snippet snippet;
    	
    }
    @Data
    static class Snippet{
    	String title;
    	String description;
    	String channelTitle;
    	String publishedAt;
    	List<String> tags;
    	Thumbnails thumbnails;
    	 
    	
    }
    @Data
    static class Thumbnails{
    	Thumbnail maxres;
    	Thumbnail high;
    	Thumbnail mediun;
    	Thumbnail _default;
    	
    	String getBestThumbnilUrl() {
    		if(maxres!=null) return maxres.url;
    		if(high!=null) return high.url;
    		if(medium!=null) return medium.url;
    		return _default !=null ? _default.url : "";
    		
    		
    	}
    	
    	
    }
    
}




//package com.YouTubeTools.Service;
//
//import java.util.Collections;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Value;
//
//import org.springframework.stereotype.Service;
//
//import org.springframework.web.reactive.function.client.WebClient;
//
//import com.YouTubeTools.Model.SearchVideo;
//
//import lombok.Data;
//
//
//@Service
//public class YouTubeService {
//	
//	public final WebClient.Builder webClientBuilder;
//	
//	@Value("${youtube.api.key}")
//	
//	private String apiKey;
//	
//	@Value("${youtube.api.base.url}")
//	
//    private String baseurl;
//	
//	@Value("${youtube.api.max.related.video}")
//	
//	private int maxRelatedVideo;
//    
//	public SearchVideo serachVideos(String videotitle) {
//		List<String> videoID=searchForVideoIds(videotitle);
//		return null;
//	}
//	
//	//String primaryVideo=getVideoIds.get(0);
//	
//		
//	
//	
//	private List<String> searchForVideoIds(String videoTitle){
//		SearchApiResponse response=webClientBuilder.baseUrl(baseurl).build()
//				.get().uri(UriBuiler uriBuilder -> uriBuilder.path("/search")
//						.queryParam("part","snippet")
//						.queryparam("q",videoTitle)
//						.queryParam("type","video")
//						.queryParam("maxResult",maxRelatedVideo)
//						.queryParam("key",apiKey)
//						.build()) 
//						.retrieve()
//						.bodyToMono(searchApiResponse.class)
//						.block();
//		if(response==null || response.item==null) {
//			return Collections.emptyList();
//		}
//		List<String> list=videoID.subList(1,Math.min(videoID.size(),maxRelatedVideo));
//		
//		list<String> videoIds=new ArrayList<>();
//		
//		List<String> videoIds= new ArrayList<>();	
//		
//		
//		for(SearchItem item:response.items) {
//			videoIds.add(item.id.videoId);
//				
//			
//		}
//				
//		return videoIds;
//	}
//	@Data
//	static class SearchApiResponse{
//		List<SearchItem> items;
//	}
//	@Data
//	static class SearchItem{
//		Id id;
//	}
//	@Data
//	static class Id{
//		String videoId;
//	}
//	@Data
//	static class VideoItem{
//		Snippet snippet;
//	}
//	@Data
//	static class VideoApiResponse {
//		List<VideoItem> items;
//	}
//}





   