package org.unibl.etf.ip.internship.service;



import java.io.StringWriter;
import java.util.Date;
import java.util.List;
import java.time.ZoneId;

import org.springframework.stereotype.Service;
import org.unibl.etf.ip.internship.model.Internship;
import org.unibl.etf.ip.internship.repository.InternshipRepository;

import com.rometools.rome.feed.rss.Channel;
import com.rometools.rome.feed.rss.Description;
import com.rometools.rome.feed.rss.Item;
import com.rometools.rome.io.WireFeedOutput;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RSSService {
	
	private final InternshipRepository internshipRepository;

	public String generateRSSFeed() {
		try {

            Channel channel = new Channel();
            channel.setFeedType("rss_2.0");
            channel.setTitle("Dostupne Prakse");
            channel.setLink("http://localhost:8081/api/internships");
            channel.setDescription("Lista dostupnih praksi");
            channel.setLanguage("sr");
            

            List<Internship> internships = internshipRepository.findByActive(true);
            

            for (Internship internship : internships) {
                Item item = new Item();
                item.setTitle(internship.getName());
                item.setLink("http://localhost:8081/api/internships/" + internship.getId());
                
                
                String description = String.format(
                    "Kompanija: %s\n" +
                    "Tehnologije: %s\n" +
                    "Period: %s do %s\n" +
                    "Slobodnih mijesta: %d\n" +
                    "Uslovi: %s\n" +
                    "Opis: %s",
                    internship.getCompany().getName(),
                    internship.getTehnology(),
                    internship.getPeriodFrom(),
                    internship.getPeriodTo(),
                    internship.getPlaces(),
                    internship.getConditions(),
                    internship.getDescription()
                );
                Description rssDescription = new Description();
                rssDescription.setValue(description);
                item.setDescription(rssDescription);
                item.setPubDate(internship.getCreatedAt() != null 
                    ? new Date(internship.getCreatedAt().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli())
                    : new Date()
                );
                
                channel.getItems().add(item);
            }
            

            WireFeedOutput output = new WireFeedOutput();
            StringWriter sw = new StringWriter();
            output.output(channel, sw);
            return sw.toString();
		} catch(Exception e) {
			throw new RuntimeException("Greska pri generisanju RSS feed-a: " + e.getMessage());
		}
	}

}
