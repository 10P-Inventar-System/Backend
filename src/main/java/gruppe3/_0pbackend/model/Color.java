//package gruppe3._0pbackend.model;
//
//import jakarta.persistence.*;
//
//@Entity
//@Table(name = "color")
//public class Color {
//
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//
//    private Long id;
//
//    private String green;
//    private String yellow;
//    private String red;
//
//    @ManyToOne
//    @JoinColumn
//    private Product product;
//
//    public Color(String green, String yellow, String red) {
//        this.green = green;
//        this.yellow = yellow;
//        this.red = red;
//    }
//
//    public Color() {
//
//    }
//
//    public String getGreen() {
//        return green;
//    }
//
//    public void setGreen(String green) {
//        this.green = green;
//    }
//
//    public String getYellow() {
//        return yellow;
//    }
//
//    public void setYellow(String yellow) {
//        this.yellow = yellow;
//    }
//
//    public String getRed() {
//        return red;
//    }
//
//    public void setRed(String red) {
//        this.red = red;
//    }
//
//    public Long getId() {
//        return id;
//    }
//}
