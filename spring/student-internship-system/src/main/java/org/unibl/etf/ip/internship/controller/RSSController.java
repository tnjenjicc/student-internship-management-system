package org.unibl.etf.ip.internship.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.unibl.etf.ip.internship.service.RSSService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/rss")
@RequiredArgsConstructor
public class RSSController {

	private final RSSService rssService;
	
	@GetMapping(value = "/internships", produces = "application/rss+xml;charset=UTF-8")
	public ResponseEntity<String> getRSSFeed() throws Exception {
		return ResponseEntity.ok(rssService.generateRSSFeed());
	}

}
