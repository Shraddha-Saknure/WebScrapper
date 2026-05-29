package com.WebScrapping.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.springframework.stereotype.Service;
import com.WebScrapping.model.ScrapeResponse;

@Service 
public class ScrapeService {
	
	public ScrapeResponse webScrape(String url) throws IOException {
		Document doc = Jsoup.connect(url)
		        .userAgent("Mozilla/5.0")
		        .timeout(5000)
		        .get();
		
		List<String> images = new ArrayList<>();
		List<String> videos=new ArrayList<>();
		List<String> links=new ArrayList<>();
		
		// collect image sources
		for (Element img : doc.select("img")) {
			String src = img.absUrl("src");
			if (!src.isEmpty()) {
				images.add(src);
			}
		}
		// collect video sources (video tag or source children)
		for (Element video : doc.select("video")) {
			String src = video.absUrl("src");
			if (!src.isEmpty()) {
				videos.add(src);
			}
			// check for <source> inside <video>
			for (Element source : video.select("source")) {
				String s = source.absUrl("src");
				if (!s.isEmpty()) videos.add(s);
			}
		}

		// collect links
		for (Element link : doc.select("a[href]")) {
			String href = link.absUrl("href");
			if (!href.isEmpty()) {
				links.add(href);
			}
		}
		ScrapeResponse response=new ScrapeResponse();
		
		response.setImages(images);
		response.setVideos(videos);
		response.setLinks(links);
		
		return response;
	}
	
}