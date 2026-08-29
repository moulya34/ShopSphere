package com.ecommerce.controller;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class ProductImageController {

    @GetMapping(value = "/product-images/{slug}/{view}.svg", produces = "image/svg+xml")
    @ResponseBody
    public ResponseEntity<String> productImage(@PathVariable String slug, @PathVariable String view) {
        String title = toTitle(slug);
        String label = toTitle(view);
        int hue = Math.abs(slug.hashCode()) % 360;
        String svg = buildSvg(title, label, hue, view);
        return ResponseEntity.ok()
                .contentType(MediaType.valueOf("image/svg+xml;charset=UTF-8"))
                .body(svg);
    }

    private String buildSvg(String title, String label, int hue, String view) {
        String base = "hsl(" + hue + ", 62%, 46%)";
        String light = "hsl(" + hue + ", 66%, 88%)";
        String dark = "hsl(" + hue + ", 58%, 26%)";
        String shape = productShape(view, base, light, dark);

        return "<svg xmlns=\"http://www.w3.org/2000/svg\" width=\"900\" height=\"700\" viewBox=\"0 0 900 700\" role=\"img\" aria-label=\"" + escape(title + " " + label) + "\">"
                + "<defs>"
                + "<linearGradient id=\"bg\" x1=\"0\" x2=\"1\" y1=\"0\" y2=\"1\"><stop offset=\"0\" stop-color=\"#f8fafc\"/><stop offset=\"1\" stop-color=\"" + light + "\"/></linearGradient>"
                + "<filter id=\"shadow\" x=\"-20%\" y=\"-20%\" width=\"140%\" height=\"140%\"><feDropShadow dx=\"0\" dy=\"18\" stdDeviation=\"18\" flood-color=\"#0f172a\" flood-opacity=\".18\"/></filter>"
                + "</defs>"
                + "<rect width=\"900\" height=\"700\" fill=\"url(#bg)\"/>"
                + "<rect x=\"54\" y=\"48\" width=\"792\" height=\"604\" rx=\"34\" fill=\"#ffffff\" stroke=\"#e2e8f0\" stroke-width=\"4\"/>"
                + shape
                + "<text x=\"450\" y=\"560\" text-anchor=\"middle\" font-family=\"Arial, sans-serif\" font-size=\"34\" font-weight=\"700\" fill=\"#111827\">" + escape(title) + "</text>"
                + "<text x=\"450\" y=\"606\" text-anchor=\"middle\" font-family=\"Arial, sans-serif\" font-size=\"24\" fill=\"#64748b\">" + escape(label) + " View</text>"
                + "</svg>";
    }

    private String productShape(String view, String base, String light, String dark) {
        if ("back".equalsIgnoreCase(view)) {
            return "<g filter=\"url(#shadow)\"><rect x=\"285\" y=\"145\" width=\"330\" height=\"360\" rx=\"30\" fill=\"" + dark + "\"/>"
                    + "<rect x=\"322\" y=\"185\" width=\"256\" height=\"245\" rx=\"18\" fill=\"" + light + "\"/>"
                    + "<circle cx=\"450\" cy=\"468\" r=\"16\" fill=\"#ffffff\"/></g>";
        }
        if ("side".equalsIgnoreCase(view)) {
            return "<g filter=\"url(#shadow)\"><path d=\"M330 170h170l80 56v244l-80 42H330z\" fill=\"" + base + "\"/>"
                    + "<path d=\"M500 170l80 56v244l-80 42z\" fill=\"" + dark + "\"/>"
                    + "<rect x=\"362\" y=\"215\" width=\"118\" height=\"222\" rx=\"20\" fill=\"" + light + "\"/></g>";
        }
        return "<g filter=\"url(#shadow)\"><rect x=\"280\" y=\"132\" width=\"340\" height=\"380\" rx=\"36\" fill=\"" + base + "\"/>"
                + "<rect x=\"318\" y=\"178\" width=\"264\" height=\"240\" rx=\"22\" fill=\"" + light + "\"/>"
                + "<circle cx=\"450\" cy=\"466\" r=\"18\" fill=\"#ffffff\"/>"
                + "<rect x=\"382\" y=\"105\" width=\"136\" height=\"32\" rx=\"16\" fill=\"" + dark + "\"/></g>";
    }

    private String toTitle(String value) {
        String[] parts = value.replace('-', ' ').split(" ");
        StringBuilder title = new StringBuilder();
        for (String part : parts) {
            if (part.isEmpty()) {
                continue;
            }
            title.append(Character.toUpperCase(part.charAt(0)));
            if (part.length() > 1) {
                title.append(part.substring(1));
            }
            title.append(' ');
        }
        return title.toString().trim();
    }

    private String escape(String value) {
        return value.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;");
    }
}
