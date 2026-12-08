package org.jsoup.lab;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LabTest {

    @Test
    public void testHeadingLevels(){
        Document doc = Jsoup.parse("<h1>Ett</h1><H2>Två</H2><h6>Sex</h6><h7>Sju</h7><header>Topp</header><p>Text</p>");

        assertEquals(1, doc.selectFirst("h1").headingLevel());
        assertEquals(2, doc.selectFirst("h2").headingLevel());
        assertEquals(6, doc.selectFirst("h6").headingLevel());
        assertEquals(0, doc.selectFirst("h7").headingLevel());
        assertEquals(0, doc.selectFirst("header").headingLevel());
        assertEquals(0, doc.selectFirst("p").headingLevel());
    }
    @Test
    public void testOutline() {
        Document doc = Jsoup.parse("<h1>Kurs</h1><h2>Vecka   <b>43</b></h2><h3>Tisdag</h3>");
        assertEquals("Kurs\n  Vecka 43\n    Tisdag", doc.outline());

        Document emptyDoc = Jsoup.parse("<p>Bara brödtext</p>");
        assertEquals("", emptyDoc.outline());
    }
}
