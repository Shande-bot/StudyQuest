package model;

public class Module {
    private Long id;
    private String name;
    private Topic topic;
    
    public Module() {
    }

    public Module(Long id, String name, Topic topic) {
        this.id = id;
        this.name = name;
        this.topic = topic;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Topic getTopic() {
        return topic;
    }

    public void setTopic(Topic topic) {
        this.topic = topic;
    }

}