package com.YouTubeTools.Controller;

import com.YouTubeTools.Service.YouTubeService;
import com.YouTubeTools.Model.VideoDetails;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class YoutubeVideoController {
	
    private final YouTubeService youTubeService;

    public YoutubeVideoController(YouTubeService youTubeService) {
        this.youTubeService = youTubeService;
    }

    @GetMapping("/youtube/video-details")
    public String showVideoForm() {
        return "video-details";
    }

    @PostMapping("/youtube/video-details")
    public String fetchVideoDetails(
            @RequestParam("videoUrlOrId") String videoUrlOrId,
            Model model) {

        String videoId = extractVideoId(videoUrlOrId);

        if (videoId == null) {
            model.addAttribute("error", "Invalid YouTube video URL or ID");
            model.addAttribute("videoUrlOrId", videoUrlOrId);
            return "video-details";
        }

        VideoDetails details = youTubeService.getVideoDetails(videoId);

        if (details == null) {
            model.addAttribute("error", "Video not found");
        } else {
            model.addAttribute("videoDetails", details);
        }

        model.addAttribute("videoUrlOrId", videoUrlOrId);
        return "video-details";
    }

    /**
     * Extracts YouTube video ID from URL or raw ID
     */
    private String extractVideoId(String input) {
        if (input == null || input.isBlank()) {
            return null;
        }

        // Direct video ID
        if (input.matches("^[a-zA-Z0-9_-]{11}$")) {
            return input;
        }

        // URL formats
        String regex = ".*(?:youtu.be/|v=|/embed/)([a-zA-Z0-9_-]{11}).*";
        return input.matches(regex)
                ? input.replaceAll(regex, "$1")
                : null;
    }
}


//package com.YouTubeTools.Service;
//
//import org.springframework.stereotype.Controller;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//
//import ch.qos.logback.core.model.Model;
//
//@Controller
//public class YoutubeVideoController {
//	
//	private final YoutubeService youtubeservice;
//	@GetMapping("/youtube/video-details")
//	public String showVideoForm() {
//		return "video-details";
//	}
//	
//	public String fetchVideoDetails(@RequestParam String videoUrlOrId,Model model) {
//		String videoId=extractVideoId(videoUrlOrId);
//		
//		if(videoId==null) {
//			model.addAttribute("error","invalid youtube video or id");
//			return "video-details";
//		}
//		VideoDetails details = youtubeservice.getVideoDetails(videoId);
//		
//		if(details==null) {
//			model.addAttribute("error","video not found");
//		}
//		else {
//			model.addAttribute("videoDetails",details);
//		}
//		model.addAttribute("videoUrlOrId",videoUrlOrId);
//		
//		return "video-details";
//	}
//	
//	
//	
//
//}
