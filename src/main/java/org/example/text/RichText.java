package org.example.text;

import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.Region;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;

import java.util.ArrayList;
import java.util.List;

/**
 * A tiny utility to assemble rich text pieces with simple styles into a JavaFX TextFlow.
 *
 * Usage:
 * RichText rt = new RichText()
 *      .append("Hello ")
 *      .append("Bold", SpanStyle.create().bold())
 *      .append(" World", SpanStyle.create().italic().color(Color.DARKGREEN))
 *      .append(" !", SpanStyle.create().highlight(Color.YELLOW));
 * TextFlow flow = rt.build();
 */
public class RichText {

    private static class Span {
        final String text;
        final SpanStyle style;
        Span(String text, SpanStyle style) {
            this.text = text;
            this.style = style;
        }
    }

    private final List<Span> spans = new ArrayList<>();

    public RichText append(String text) {
        spans.add(new Span(text, null));
        return this;
    }

    public RichText append(String text, SpanStyle style) {
        spans.add(new Span(text, style));
        return this;
    }

    public TextFlow build() {
        TextFlow flow = new TextFlow();
        flow.setPrefWidth(Region.USE_COMPUTED_SIZE);
        for (Span s : spans) {
            Node node = createNodeForSpan(s);
            flow.getChildren().add(node);
        }
        return flow;
    }

    private Node createNodeForSpan(Span span) {
        SpanStyle style = span.style;
        if (style == null || style.getHighlight() == null) {
            Text t = new Text(span.text);
            applyTextStyle(t, style);
            return t;
        } else {
            // Highlighted span rendered as a Label to allow background paint
            Label label = new Label(span.text);
            applyLabelStyle(label, style);
            // Ensure label behaves like inline text and force CSS background painting
            String highlightCss = toCssColor(style.getHighlight());
            label.setStyle("-fx-background-color: " + highlightCss + "; -fx-background-insets: 0; -fx-background-radius: 3; -fx-padding: 0 2 0 2;");
            label.setPickOnBounds(false);
            return label;
        }
    }

    private void applyTextStyle(Text t, SpanStyle style) {
        if (style == null) return;
        // Font handling
        Font base = t.getFont() != null ? t.getFont() : Font.getDefault();
        String family = base.getFamily();
        double size = style.getSize() != null ? style.getSize() : base.getSize();
        FontWeight weight = style.isBold() ? FontWeight.BOLD : FontWeight.NORMAL;
        FontPosture posture = style.isItalic() ? FontPosture.ITALIC : FontPosture.REGULAR;
        t.setFont(Font.font(family, weight, posture, size));
        // Color
        if (style.getColor() != null) {
            t.setFill(style.getColor());
        }
        // Underline
        t.setUnderline(style.isUnderline());
    }

    private void applyLabelStyle(Label label, SpanStyle style) {
        // Font handling
        Font base = label.getFont() != null ? label.getFont() : Font.getDefault();
        String family = base.getFamily();
        double size = style.getSize() != null ? style.getSize() : base.getSize();
        FontWeight weight = style.isBold() ? FontWeight.BOLD : FontWeight.NORMAL;
        FontPosture posture = style.isItalic() ? FontPosture.ITALIC : FontPosture.REGULAR;
        label.setFont(Font.font(family, weight, posture, size));
        // Foreground color
        if (style.getColor() != null) {
            label.setTextFill(style.getColor());
        }
        // Underline
        label.setUnderline(style.isUnderline());
    }

    // Convert JavaFX Color to CSS rgba() string to avoid precision issues
    private static String toCssColor(Color c) {
        if (c == null) return "transparent";
        int r = (int) Math.round(c.getRed() * 255);
        int g = (int) Math.round(c.getGreen() * 255);
        int b = (int) Math.round(c.getBlue() * 255);
        // Keep alpha as decimal between 0 and 1
        double a = c.getOpacity();
        return String.format("rgba(%d, %d, %d, %.3f)", r, g, b, a);
    }
}
