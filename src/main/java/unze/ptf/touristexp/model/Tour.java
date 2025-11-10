package unze.ptf.touristexp.model;

import jakarta.persistence.*;

@Entity
public class Tour {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private double price;
    private String duration;

    @ManyToOne
    private Guide guide;

    @ManyToOne
    private Destination destination;

    public Tour() {}

    public Tour(String name, double price, String duration, Guide guide) {
        this.name = name;
        this.price = price;
        this.duration = duration;
        this.guide = guide;
    }

    // Setters
    public void setDestination(Destination destination) { this.destination = destination; }

    // Getteri i setteri
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getDuration() { return duration; }
    public void setDuration(String duration) { this.duration = duration; }

    public Guide getGuide() { return guide; }
    public void setGuide(Guide guide) { this.guide = guide; }

    public Destination getDestination() { return destination; }
}
