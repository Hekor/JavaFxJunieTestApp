package org.example.text;

import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.paint.Color;
import javafx.geometry.Insets;

/**
 * SpanStyle represents visual attributes for a piece of text.
 *
 * Supported attributes:
 * - bold
 * - italic
 * - underline
 * - text color
 * - font size
 * - highlight (background) color
 */
public class SpanStyle {
    private final boolean bold;
    private final boolean italic;
    private final boolean underline;
    private final Color color;
    private final Double size;
    private final Color highlight;

    private SpanStyle(boolean bold, boolean italic, boolean underline, Color color, Double size, Color highlight) {
        this.bold = bold;
        this.italic = italic;
        this.underline = underline;
        this.color = color;
        this.size = size;
        this.highlight = highlight;
    }

    public static SpanStyle create() {
        return new SpanStyle(false, false, false, null, null, null);
    }

    public SpanStyle bold() {
        return new SpanStyle(true, this.italic, this.underline, this.color, this.size, this.highlight);
    }

    public SpanStyle italic() {
        return new SpanStyle(this.bold, true, this.underline, this.color, this.size, this.highlight);
    }

    public SpanStyle underline() {
        return new SpanStyle(this.bold, this.italic, true, this.color, this.size, this.highlight);
    }

    public SpanStyle color(Color color) {
        return new SpanStyle(this.bold, this.italic, this.underline, color, this.size, this.highlight);
    }

    public SpanStyle size(double size) {
        return new SpanStyle(this.bold, this.italic, this.underline, this.color, size, this.highlight);
    }

    public SpanStyle highlight(Color highlightColor) {
        return new SpanStyle(this.bold, this.italic, this.underline, this.color, this.size, highlightColor);
    }

    // Convenience factories
    public static SpanStyle BOLD() { return create().bold(); }
    public static SpanStyle ITALIC() { return create().italic(); }
    public static SpanStyle UNDERLINE() { return create().underline(); }
    public static SpanStyle COLOR(Color c) { return create().color(c); }
    public static SpanStyle SIZE(double s) { return create().size(s); }
    public static SpanStyle HIGHLIGHT(Color c) { return create().highlight(c); }

    // Getters
    public boolean isBold() { return bold; }
    public boolean isItalic() { return italic; }
    public boolean isUnderline() { return underline; }
    public Color getColor() { return color; }
    public Double getSize() { return size; }
    public Color getHighlight() { return highlight; }

    // Utility to create Background with padding for highlight usage
    Background toBackground() {
        if (highlight == null) return null;
        return new Background(new BackgroundFill(highlight, new CornerRadii(2), Insets.EMPTY));
    }
}
